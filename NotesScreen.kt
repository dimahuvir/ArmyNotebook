package com.armydev.notebook.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.armydev.notebook.data.Note

@Composable
fun NotesScreen() {

    var title by remember {
        mutableStateOf("")
    }

    var text by remember {
        mutableStateOf("")
    }

    val notes = remember {
        mutableStateListOf<Note>()
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        Text(
            text = "ARMY DEV NOTEBOOK"
        )

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = title,
            onValueChange = {
                title = it
            },
            label = { Text("Заголовок") }
        )

        Spacer(modifier = Modifier.height(8.dp))

        OutlinedTextField(
            value = text,
            onValueChange = {
                text = it
            },
            label = { Text("Заметка") }
        )

        Spacer(modifier = Modifier.height(8.dp))

        Button(
            onClick = {

                notes.add(
                    Note(
                        title,
                        text
                    )
                )

                title = ""
                text = ""
            }
        ) {
            Text("Сохранить")
        }

        Spacer(modifier = Modifier.height(16.dp))

        LazyColumn {

            items(notes) { note ->

                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(4.dp)
                ) {

                    Column(
                        modifier = Modifier.padding(8.dp)
                    ) {
                        Text(note.title)
                        Text(note.text)
                    }
                }
            }
        }
    }
}
