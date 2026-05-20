package com.example.notesapp.api

import com.example.notesapp.model.*
import retrofit2.Response
import retrofit2.http.*

interface ApiService {

    @POST("signup")
    suspend fun signup(
        @Body user: User
    ): Response<AuthResponse>

    @POST("login")
    suspend fun login(
        @Body user: User
    ): Response<AuthResponse>

    @GET("notes")
    suspend fun getNotes(
        @Header("Authorization") token: String
    ): Response<List<Note>>

    @POST("notes")
    suspend fun addNote(
        @Header("Authorization") token: String,
        @Body note: NoteRequest
    ): Response<Unit>

    @DELETE("notes/{id}")
    suspend fun deleteNote(
        @Header("Authorization") token: String,
        @Path("id") id: String
    ): Response<Unit>
}