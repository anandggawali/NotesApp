package com.example.notesapp.ui.screens


import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.notesapp.model.User
import com.example.notesapp.viewmodel.AuthViewModel

@Composable
fun LoginScreen(
    viewModel: AuthViewModel,
    onLoginSuccess: (String) -> Unit,
    onSignupClick: () -> Unit
) {

    var username by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }

    Column(modifier = Modifier.padding(16.dp)) {

        Text("Login")

        TextField(username, { username = it }, label = { Text("Username") })
        TextField(password, { password = it }, label = { Text("Password") })

        Button(onClick = {
            viewModel.login(User(username, password)) {
                if (it != null) onLoginSuccess(it)
            }
        }) {
            Text("Login")
        }

        TextButton(onClick = onSignupClick) {
            Text("Create Account")
        }
    }
}