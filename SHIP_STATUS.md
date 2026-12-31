# Vocab9000 Android — ship status

**Date:** 2026-12-31 Asia/Hong_Kong  
**Target:** Play Store 1.0  
**In-repo 1.0 blockers:** packages 1–5 are implemented on the stacked release branches. Package 6 (device smoke test, screenshots, upload keystore, Play Console) is still developer-side.

## What 1.0 now includes

- Play toolchain: AGP 8.13.2, Gradle 8.13, compileSdk / targetSdk 36, CI, 16 KB native-lib check
- Cleaned iOS catalog import: POS, bundled IPA, band, frequency markers; catalog IDs stay on `keyPos` so existing progress keys survive
- English definitions fetch only after **Show English definition**; cached definitions reopen offline
- Room schema exported at `app/schemas/`; destructive migration removed; a no-op `Migration(1, 2)` is ready for the next version bump
- Study hub and Deck list due counts reload after progress changes
- Starter deck title follows the UI language; built-in Longman deck titles stay in English
- Custom-deck delete asks for confirmation; grade buttons stay disabled while a grade is writing
- Catalog load retries after a failed assets read
- Privacy policy, listing copy, and Data safety notes describe tap-to-fetch

iOS extras stay in 1.1: undo, heatmap, onboarding, translation search, frequency decks, progress reset, cloud sync.

## Verified this run (2026-12-31)

- `./gradlew :app:testDebugUnitTest` — 24 tests, 0 failures
- `./gradlew :app:assembleDebug` — BUILD SUCCESSFUL
- `./gradlew :app:bundleRelease` — BUILD SUCCESSFUL  
  `app/build/outputs/bundle/release/app-release.aab` (~5.1 MB)
- `./gradlew :app:assembleRelease` — BUILD SUCCESSFUL  
  `app/build/outputs/apk/release/app-release-unsigned.apk` (~2.7 MB)
- Packaged `targetSdkVersion` 36, `minSdkVersion` 26
- 16 KB native library alignment check passed for the AAB and unsigned release APK

No production keystore is present on this box, so the release APK is unsigned. Do **not** upload these binaries to Play. Generate and back up a production upload key on a machine you control (see [SIGNING.md](./SIGNING.md)).

This box has no emulator / KVM, so runtime confirmation still has to happen on a developer machine or physical device.

## How to build a signed release

JDK 17, Android SDK (API 36), `local.properties` (`sdk.dir`), plus `keystore.properties` pointing at **your** upload keystore (see [SIGNING.md](./SIGNING.md)):

```bash
./gradlew :app:bundleRelease    # Play: app/build/outputs/bundle/release/app-release.aab
./gradlew :app:assembleRelease  # Sideload: app/build/outputs/apk/release/app-release.apk
./gradlew :app:testDebugUnitTest
```

## Remaining work (developer-side only)

1. **Real Play upload keystore** — generate and back up a production upload key (not a box throwaway), keep it off git, and point `keystore.properties` at it before a Play upload. See [SIGNING.md](./SIGNING.md).
2. **Play Console listing** — create the app, paste copy from `STORE_LISTING.md`, upload `play-assets/` graphics, capture **real phone screenshots** on a device or emulator (do not invent UI images), complete content rating and Data safety using [PLAY_CONSOLE.md](./PLAY_CONSOLE.md), add a contact email in Console, and upload a signed AAB.
3. **Device / emulator smoke test** — follow the checklist in PLAY_CONSOLE.md, including tap-to-fetch definitions, bundled IPA, remapped catalog progress, due-count refresh, and an API 36 install.
4. **Privacy URL** — after the privacy rewrite is on `main`, confirm https://wjdartmouth.github.io/Vocab9000-Android/privacy.html shows the 31 December 2026 text.

Hosted privacy policy: https://wjdartmouth.github.io/Vocab9000-Android/privacy.html
