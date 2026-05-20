package com.example.notesapp.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.notesapp.model.User
import com.example.notesapp.viewmodel.AuthViewModel

@Composable
fun SignupScreen(
    viewModel: AuthViewModel,
    onSignupSuccess: () -> Unit
) {

    var username by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
6
    Column(modifier = Modifier.padding(16.dp)) {

        Text("Signup")

        TextField(username, { username = it }, label = { Text("Username") })
        TextField(password, { password = it }, label = { Text("Password") })

        Button(onClick = {
            viewModel.signup(User(username, password)) {
                if (it) onSignupSuccess()
            }
        }) {
            Text("Signup")
        }
    }
}