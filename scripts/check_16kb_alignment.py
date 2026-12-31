#!/usr/bin/env python3
"""Fail if a release APK/AAB ships native libraries that are not 16 KB aligned.

Play requires 16 KB ELF LOAD alignment for apps that include native .so files
and target API 35+. Uncompressed JNI libraries in the APK zip must also start
on a 16 KB boundary.
"""

from __future__ import annotations

import argparse
import struct
import sys
import zipfile
from pathlib import Path

PAGE = 16 * 1024
PT_LOAD = 1
ELF_MAGIC = b"\x7fELF"


def elf_load_alignments(data: bytes) -> list[int]:
    if data[:4] != ELF_MAGIC:
        raise ValueError("not an ELF file")
    ei_class = data[4]
    ei_data = data[5]
    endian = "<" if ei_data == 1 else ">"
    if ei_class == 1:
        e_phoff = struct.unpack_from(endian + "I", data, 28)[0]
        e_phentsize = struct.unpack_from(endian + "H", data, 42)[0]
        e_phnum = struct.unpack_from(endian + "H", data, 44)[0]
        align_off = 28
        align_fmt = endian + "I"
        type_fmt = endian + "I"
    elif ei_class == 2:
        e_phoff = struct.unpack_from(endian + "Q", data, 32)[0]
        e_phentsize = struct.unpack_from(endian + "H", data, 54)[0]
        e_phnum = struct.unpack_from(endian + "H", data, 56)[0]
        align_off = 48
        align_fmt = endian + "Q"
        type_fmt = endian + "I"
    else:
        raise ValueError(f"unsupported ELF class {ei_class}")

    aligns: list[int] = []
    for i in range(e_phnum):
        off = e_phoff + i * e_phentsize
        p_type = struct.unpack_from(type_fmt, data, off)[0]
        if p_type != PT_LOAD:
            continue
        aligns.append(struct.unpack_from(align_fmt, data, off + align_off)[0])
    return aligns


def zip_payload_offset(archive: Path, info: zipfile.ZipInfo) -> int:
    # ZipInfo.extra is the central-directory extra field. The payload offset
    # must use the local header's filename and extra lengths.
    with archive.open("rb") as fh:
        fh.seek(info.header_offset)
        header = fh.read(30)
    if len(header) < 30 or header[:4] != b"PK\x03\x04":
        raise ValueError(f"bad local header for {info.filename}")
    filename_len, extra_len = struct.unpack_from("<HH", header, 26)
    return info.header_offset + 30 + filename_len + extra_len


def inspect_archive(path: Path) -> list[str]:
    problems: list[str] = []
    so_count = 0
    with zipfile.ZipFile(path) as zf:
        for info in zf.infolist():
            name = info.filename
            if not name.endswith(".so"):
                continue
            so_count += 1
            data = zf.read(info)
            try:
                aligns = elf_load_alignments(data)
            except ValueError as exc:
                problems.append(f"{path.name}:{name}: {exc}")
                continue
            if not aligns:
                problems.append(f"{path.name}:{name}: no PT_LOAD segments")
            for align in aligns:
                if align < PAGE:
                    problems.append(
                        f"{path.name}:{name}: ELF LOAD align {align} < {PAGE}"
                    )
            if info.compress_type == zipfile.ZIP_STORED:
                try:
                    payload = zip_payload_offset(path, info)
                except ValueError as exc:
                    problems.append(f"{path.name}:{name}: {exc}")
                    continue
                if payload % PAGE != 0:
                    problems.append(
                        f"{path.name}:{name}: uncompressed zip offset {payload} "
                        f"is not {PAGE}-byte aligned"
                    )
    if so_count == 0:
        print(f"{path}: no native .so files")
    else:
        print(f"{path}: checked {so_count} native libraries")
    return problems


def main() -> int:
    parser = argparse.ArgumentParser()
    parser.add_argument("archives", nargs="+", type=Path)
    args = parser.parse_args()
    problems: list[str] = []
    for archive in args.archives:
        if not archive.is_file():
            problems.append(f"missing archive: {archive}")
            continue
        problems.extend(inspect_archive(archive))
    if problems:
        print("16 KB alignment check failed:", file=sys.stderr)
        for problem in problems:
            print(f"  {problem}", file=sys.stderr)
        return 1
    print("16 KB alignment check passed")
    return 0


if __name__ == "__main__":
    sys.exit(main())
