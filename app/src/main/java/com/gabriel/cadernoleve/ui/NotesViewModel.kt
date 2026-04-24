package com.gabriel.cadernoleve.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.gabriel.cadernoleve.data.Note
import com.gabriel.cadernoleve.data.NoteRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class NoteEditorState(
    val noteId: Long? = null,
    val title: String = "",
    val content: String = "",
) {
    val canSave: Boolean
        get() = title.isNotBlank() || content.isNotBlank()
}

data class NotesUiState(
    val isLoading: Boolean = true,
    val notes: List<Note> = emptyList(),
    val editor: NoteEditorState? = null,
    val notePendingDeletion: Note? = null,
)

class NotesViewModel(application: Application) : AndroidViewModel(application) {
    private val repository = NoteRepository(application)
    private val _uiState = MutableStateFlow(NotesUiState())
    val uiState = _uiState.asStateFlow()

    init {
        loadNotes()
    }

    fun showCreateNote() {
        _uiState.update { current ->
            current.copy(editor = NoteEditorState())
        }
    }

    fun showEditNote(note: Note) {
        _uiState.update { current ->
            current.copy(
                editor = NoteEditorState(
                    noteId = note.id,
                    title = note.title,
                    content = note.content,
                ),
            )
        }
    }

    fun dismissEditor() {
        _uiState.update { current ->
            current.copy(editor = null)
        }
    }

    fun updateTitle(title: String) {
        _uiState.update { current ->
            current.copy(editor = current.editor?.copy(title = title))
        }
    }

    fun updateContent(content: String) {
        _uiState.update { current ->
            current.copy(editor = current.editor?.copy(content = content))
        }
    }

    fun requestDelete(note: Note) {
        _uiState.update { current ->
            current.copy(notePendingDeletion = note)
        }
    }

    fun dismissDeleteRequest() {
        _uiState.update { current ->
            current.copy(notePendingDeletion = null)
        }
    }

    fun saveEditor() {
        val editor = _uiState.value.editor ?: return
        if (!editor.canSave) {
            return
        }

        val currentNotes = _uiState.value.notes
        val now = System.currentTimeMillis()
        val normalizedContent = editor.content.trim()
        val normalizedTitle = editor.title.trim().ifBlank {
            normalizedContent
                .lineSequence()
                .map(String::trim)
                .firstOrNull { it.isNotEmpty() }
                ?.take(40)
                .orEmpty()
                .ifBlank { "Nota sem titulo" }
        }
        val noteId = editor.noteId ?: ((currentNotes.maxOfOrNull(Note::id) ?: 0L) + 1L)
        val updatedNote = Note(
            id = noteId,
            title = normalizedTitle,
            content = normalizedContent,
            updatedAt = now,
        )

        viewModelScope.launch {
            val updatedNotes = currentNotes
                .filterNot { it.id == updatedNote.id }
                .plus(updatedNote)
                .sortedByDescending(Note::updatedAt)

            repository.saveNotes(updatedNotes)
            _uiState.update { current ->
                current.copy(
                    notes = updatedNotes,
                    editor = null,
                )
            }
        }
    }

    fun deletePendingNote() {
        val noteToDelete = _uiState.value.notePendingDeletion ?: return
        val currentNotes = _uiState.value.notes

        viewModelScope.launch {
            val updatedNotes = currentNotes.filterNot { it.id == noteToDelete.id }
            repository.saveNotes(updatedNotes)
            _uiState.update { current ->
                current.copy(
                    notes = updatedNotes,
                    notePendingDeletion = null,
                )
            }
        }
    }

    private fun loadNotes() {
        viewModelScope.launch {
            val notes = repository.loadNotes()
            _uiState.update { current ->
                current.copy(
                    isLoading = false,
                    notes = notes,
                )
            }
        }
    }
}

