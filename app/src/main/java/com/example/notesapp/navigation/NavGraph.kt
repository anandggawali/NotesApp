package com.example.notesapp.navigation


import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.*
import com.example.notesapp.ui.screens.*
import com.example.notesapp.viewmodel.*

@Composable
fun NavGraph() {

    val navController = rememberNavController()

    val authViewModel: AuthViewModel = viewModel()
    val notesViewModel: NotesViewModel = viewModel()

    NavHost(navController, startDestination = "login") {

        composable("login") {
            LoginScreen(
                authViewModel,
                onLoginSuccess = {
                    notesViewModel.setToken(it)
                    navController.navigate("notes")
                },
                onSignupClick = {
                    navController.navigate("signup")
                }
            )
        }

        composable("signup") {
            SignupScreen(authViewModel) {
                navController.popBackStack()
            }
        }

        composable("notes") {
            NotesScreen(notesViewModel)
        }
    }
}