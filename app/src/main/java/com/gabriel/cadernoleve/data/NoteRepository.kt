package com.gabriel.cadernoleve.data

import android.content.Context
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import org.json.JSONArray
import java.io.File

class NoteRepository(context: Context) {
    private val storageFile = File(context.filesDir, "notes.json")

    suspend fun loadNotes(): List<Note> = withContext(Dispatchers.IO) {
        if (!storageFile.exists()) {
            return@withContext emptyList()
        }

        runCatching {
            val rawText = storageFile.readText()
            if (rawText.isBlank()) {
                emptyList()
            } else {
                val array = JSONArray(rawText)
                buildList {
                    for (index in 0 until array.length()) {
                        add(array.getJSONObject(index).toNote())
                    }
                }
            }
        }.getOrElse {
            emptyList()
        }
    }.sortedByDescending(Note::updatedAt)

    suspend fun saveNotes(notes: List<Note>) = withContext(Dispatchers.IO) {
        storageFile.parentFile?.mkdirs()

        val array = JSONArray()
        notes.sortedByDescending(Note::updatedAt).forEach { note ->
            array.put(note.toJsonObject())
        }

        storageFile.writeText(array.toString())
    }
}

