package com.example.notesapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import com.example.notesapp.navigation.NavGraph
import com.example.notesapp.ui.theme.NotesAppTheme

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            NotesAppTheme {

                Surface(
                    color = MaterialTheme.colorScheme.background
                ) {
                    NavGraph()
                }

            }
        }
    }
}