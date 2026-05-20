package com.example.notesapp.viewmodel

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.notesapp.model.Note
import com.example.notesapp.repository.NotesRepository
import kotlinx.coroutines.launch

class NotesViewModel : ViewModel() {

    private val repo = NotesRepository()

    var notes = mutableStateOf(listOf<Note>())
        private set

    private var token: String = ""

    fun setToken(t: String) {
        token = t
        loadNotes()
    }

    fun loadNotes() {
        viewModelScope.launch {
            val res = repo.getNotes(token)
            if (res.isSuccessful) {
                notes.value = res.body() ?: emptyList()
            }
        }
    }

    fun addNote(text: String) {
        viewModelScope.launch {
            repo.addNote(token, text)
            loadNotes()
        }
    }

    fun deleteNote(id: String) {
        viewModelScope.launch {
            repo.deleteNote(token, id)
            loadNotes()
        }
    }
}