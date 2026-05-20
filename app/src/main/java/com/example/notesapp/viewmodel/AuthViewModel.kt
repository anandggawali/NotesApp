package com.example.notesapp.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.notesapp.model.User
import com.example.notesapp.repository.NotesRepository
import kotlinx.coroutines.launch

class AuthViewModel : ViewModel() {

    private val repo = NotesRepository()

    fun login(user: User, onResult: (String?) -> Unit) {
        viewModelScope.launch {
            val res = repo.login(user)
            if (res.isSuccessful) {
                onResult(res.body()?.access_token)
            } else {
                onResult(null)
            }
        }
    }

    fun signup(user: User, onResult: (Boolean) -> Unit) {
        viewModelScope.launch {
            val res = repo.signup(user)
            onResult(res.isSuccessful)
        }
    }
}