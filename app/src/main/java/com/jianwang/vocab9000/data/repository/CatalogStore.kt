package com.jianwang.vocab9000.data.repository

import android.content.Context
import com.google.gson.JsonArray
import com.google.gson.JsonObject
import com.google.gson.JsonParser
import com.jianwang.vocab9000.domain.CatalogEntry
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import kotlinx.coroutines.withContext

class CatalogStore private constructor(private val appContext: Context) {
    private val _entries = MutableStateFlow<List<CatalogEntry>>(emptyList())
    val entries: StateFlow<List<CatalogEntry>> = _entries.asStateFlow()

    private val _isLoaded = MutableStateFlow(false)
    val isLoaded: StateFlow<Boolean> = _isLoaded.asStateFlow()

    private val _loadFailed = MutableStateFlow(false)
    val loadFailed: StateFlow<Boolean> = _loadFailed.asStateFlow()

    private val loadMutex = Mutex()
    private var byLetter: Map<String, List<CatalogEntry>> = emptyMap()
    private var byId: Map<String, CatalogEntry> = emptyMap()

    suspend fun loadIfNeeded() {
        if (_isLoaded.value) return
        loadMutex.withLock {
            if (_isLoaded.value) return
            withContext(Dispatchers.IO) {
                try {
                    appContext.assets.open("longman9000.json").use { stream ->
                        val json = stream.bufferedReader().readText()
                        val arr: JsonArray = JsonParser.parseString(json).asJsonArray
                        val decoded = ArrayList<CatalogEntry>(arr.size())
                        for (el in arr) {
                            val o = el.asJsonObject
                            val word = o.get("word")?.asString ?: continue
                            decoded += CatalogEntry(
                                word = word,
                                pos = optionalString(o, "pos"),
                                keyPos = optionalString(o, "keyPos"),
                                sense = optionalString(o, "sense"),
                                ja = optionalString(o, "ja"),
                                zhHans = optionalString(o, "zhHans"),
                                zhHant = optionalString(o, "zhHant"),
                                phonetic = optionalString(o, "phonetic"),
                                band = optionalString(o, "band"),
                                freq = optionalStringList(o, "freq"),
                            )
                        }
                        _entries.value = decoded
                        byLetter = decoded.groupBy { it.letter }
                        byId = decoded.associateBy { it.id }
                    }
                    _loadFailed.value = false
                    _isLoaded.value = true
                } catch (e: Exception) {
                    e.printStackTrace()
                    _loadFailed.value = true
                }
            }
        }
    }

    fun letters(): List<String> = byLetter.keys.sorted()

    fun entriesForLetter(letter: String): List<CatalogEntry> = byLetter[letter].orEmpty()

    fun entriesMatching(query: String): List<CatalogEntry> {
        val q = query.trim().lowercase()
        if (q.isEmpty()) return _entries.value
        return _entries.value.filter {
            it.word.lowercase().startsWith(q) || it.word.lowercase().contains(q)
        }
    }

    fun entriesPosContains(token: String): List<CatalogEntry> {
        return _entries.value.filter { it.matchesPos(token) }
    }

    fun entryForKey(key: String): CatalogEntry? = byId[key] ?: _entries.value.firstOrNull { it.id == key }

    fun knownIds(): Set<String> = byId.keys

    fun entriesLetterRange(start: Char, end: Char): List<CatalogEntry> {
        return _entries.value.filter { entry ->
            val c = entry.letter.firstOrNull() ?: return@filter false
            c.isLetter() && c in start..end
        }
    }

    companion object {
        @Volatile private var INSTANCE: CatalogStore? = null
        fun get(context: Context): CatalogStore =
            INSTANCE ?: synchronized(this) {
                INSTANCE ?: CatalogStore(context.applicationContext).also { INSTANCE = it }
            }

        internal fun optionalString(o: JsonObject, key: String): String? {
            val el = o.get(key) ?: return null
            if (el.isJsonNull) return null
            return el.asString
        }

        internal fun optionalStringList(o: JsonObject, key: String): List<String>? {
            val el = o.get(key) ?: return null
            if (el.isJsonNull || !el.isJsonArray) return null
            return el.asJsonArray.mapNotNull { item ->
                if (item.isJsonNull) null else item.asString.takeIf { it.isNotEmpty() }
            }
        }
    }
}
