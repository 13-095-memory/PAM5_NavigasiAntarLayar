package com.memory.pam5_NavigasiAntarLayar.viewmodel

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class NoteViewModel : ViewModel() {

    private val _notes = MutableStateFlow(
        listOf(
            Note(1, "Belajar Kotlin", "Kotlin adalah bahasa utama untuk Android"),
            Note(2, "Compose UI", "Jetpack Compose menggunakan pendekatan deklaratif"),
            Note(3, "MVVM Pattern", "ViewModel memisahkan logika dari UI")
        )
    )
    val notes: StateFlow<List<Note>> = _notes.asStateFlow()

    val favoriteNotes: StateFlow<List<Note>>
        get() = MutableStateFlow(_notes.value.filter { it.isFavorite })

    fun getNoteById(id: Int): Note? {
        return _notes.value.find { it.id == id }
    }

    fun addNote(title: String, content: String) {
        val newId = (_notes.value.maxOfOrNull { it.id } ?: 0) + 1
        _notes.value = _notes.value + Note(newId, title, content)
    }

    fun updateNote(id: Int, title: String, content: String) {
        _notes.value = _notes.value.map { note ->
            if (note.id == id) note.copy(title = title, content = content)
            else note
        }
    }

    fun deleteNote(id: Int) {
        _notes.value = _notes.value.filter { it.id != id }
    }

    fun toggleFavorite(id: Int) {
        _notes.value = _notes.value.map { note ->
            if (note.id == id) note.copy(isFavorite = !note.isFavorite)
            else note
        }
    }
}