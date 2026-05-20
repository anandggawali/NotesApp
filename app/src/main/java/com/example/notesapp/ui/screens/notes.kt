package com.example.notesapp.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.notesapp.viewmodel.NotesViewModel

@Composable
fun NotesScreen(viewModel: NotesViewModel) {

    var text by remember { mutableStateOf("") }

    Column(modifier = Modifier.padding(16.dp)) {

        Row {

            TextField(
                value = text,
                onValueChange = { text = it },
                modifier = Modifier.weight(1f)
            )

            Button(onClick = {
                viewModel.addNote(text)
                text = ""
            }) {
                Text("Add")
            }
        }

        LazyColumn {
            items(viewModel.notes.value) { note ->
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {

                    Text(note.note)

                    Button(onClick = {
                        viewModel.deleteNote(note.id)
                    }) {
                        Text("Delete")
                    }
                }
            }
        }
    }
}
