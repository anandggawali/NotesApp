package com.example.notesapp.repository

import com.example.notesapp.api.RetrofitInstance
import com.example.notesapp.model.*

class NotesRepository {

    private val api = RetrofitInstance.api

    suspend fun signup(user: User) = api.signup(user)

    suspend fun login(user: User) = api.login(user)

    suspend fun getNotes(token: String) =
        api.getNotes("Bearer $token")

    suspend fun addNote(token: String, note: String) =
        api.addNote("Bearer $token", NoteRequest(note))

    suspend fun deleteNote(token: String, id: String) =
        api.deleteNote("Bearer $token", id)
}