package com.jianwang.vocab9000.domain

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class CatalogKeyRemapTest {
    @Test
    fun idUsesKeyPosSoRestoredPosDoesNotChangeTheKey() {
        val entry = CatalogEntry(
            word = "Set",
            pos = "verb",
            keyPos = "",
            sense = "1",
        )
        assertEquals("set|1|", entry.id)
    }

    @Test
    fun idFallsBackToPosWhenKeyPosIsAbsent() {
        val entry = CatalogEntry(
            word = "run",
            pos = "verb",
            sense = "1",
        )
        assertEquals("run|1|verb", entry.id)
    }

    @Test
    fun resolveKeepsAKeyThatStillExists() {
        val known = setOf("set|1|", "run|1|verb")
        assertEquals("set|1|", CatalogKeyRemap.resolve("set|1|", known))
    }

    @Test
    fun resolveRewritesAMissingKeyFromTheRemapTable() {
        val known = setOf("set|1|verb")
        val remap = mapOf("set|1|" to "set|1|verb")
        assertEquals("set|1|verb", CatalogKeyRemap.resolve("set|1|", known, remap))
    }

    @Test
    fun resolveLeavesAnUnknownKeyUnchangedWhenRemapMisses() {
        val known = setOf("run|1|verb")
        assertEquals("set|1|", CatalogKeyRemap.resolve("set|1|", known, emptyMap()))
    }

    @Test
    fun adjectiveFilterMatchesFullPosToken() {
        val adjective = CatalogEntry(word = "good", pos = "adjective", keyPos = "")
        val noun = CatalogEntry(word = "set", pos = "noun", keyPos = "")
        val empty = CatalogEntry(word = "a", pos = null, keyPos = "article,determiner")
        assertTrue(adjective.matchesPos("adjective"))
        assertFalse(adjective.matchesPos("noun"))
        assertTrue(noun.matchesPos("noun"))
        assertFalse(empty.matchesPos("noun"))
        assertTrue(empty.matchesPos(""))
    }
}
