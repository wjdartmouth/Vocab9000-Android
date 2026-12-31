package com.jianwang.vocab9000.domain

/**
 * Catalog IDs stay `word|sense|keyPos` so a POS restore does not change keys.
 * [resolve] still rewrites a stored key when it is missing from the current
 * catalog and a remap table supplies the replacement.
 */
object CatalogKeyRemap {
    fun catalogId(
        word: String,
        sense: String?,
        keyPos: String?,
        pos: String?,
    ): String {
        val token = keyPos ?: pos.orEmpty()
        return "${word.lowercase()}|${sense.orEmpty()}|$token"
    }

    fun resolve(
        storedKey: String,
        knownIds: Set<String>,
        remap: Map<String, String> = emptyMap(),
    ): String {
        if (storedKey in knownIds) return storedKey
        val mapped = remap[storedKey] ?: return storedKey
        return if (mapped in knownIds) mapped else storedKey
    }
}
