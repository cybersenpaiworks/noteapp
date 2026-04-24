package com.gabriel.cadernoleve.data

import org.json.JSONObject

data class Note(
    val id: Long,
    val title: String,
    val content: String,
    val updatedAt: Long,
)

fun Note.toJsonObject(): JSONObject = JSONObject().apply {
    put("id", id)
    put("title", title)
    put("content", content)
    put("updatedAt", updatedAt)
}

fun JSONObject.toNote(): Note = Note(
    id = optLong("id"),
    title = optString("title"),
    content = optString("content"),
    updatedAt = optLong("updatedAt"),
)

