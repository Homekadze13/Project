package com.example.project.ui.theme

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.Lifecycle
import androidx.navigation.NavController
import com.example.Project.ui.components.FilmCard
import com.example.project.veiwModel.filmviewModel


@Composable
fun ScheduleListScreen(
    navController: NavController,
    viewModel: filmviewModel
) {
    val films by viewModel.Film.collectAsState()
    var query by remember { mutableStateOf("") }
    var sortByName by remember { mutableStateOf(false) }

    val filteredFilms = films
        .filter { it.name.contains(query, ignoreCase = true) }
    val sortedFilms = if (sortByName) {
        filteredFilms.sortedBy { it.name }
    } else {
        filteredFilms.sortedBy { "${it.date} ${it.grade}" }
    }

    Scaffold(
        floatingActionButton = {
            FloatingActionButton(onClick = { navController.navigate("editor?FilmId=-1")}) {
                Icon(Icons.Default.Add, contentDescription = "Добавить фильм")
            }
        }
    ) { innerPadding ->
        Column(modifier = Modifier.padding(innerPadding)) {
            OutlinedTextField(
                value = query,
                onValueChange = {query = it},
                label = {Text("Поиск по названию")},
                modifier = Modifier.fillMaxWidth().padding(16.dp)
            )

            Row(
                modifier = Modifier.fillMaxWidth().padding(16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text("По времени")
                Spacer(modifier = Modifier.width(12.dp))
                Switch(checked = sortByName, onCheckedChange = {sortByName = it})
                Spacer(modifier = Modifier.width(12.dp))
                Text("По названию")
            }

            LazyColumn {
                items(sortedFilms) { Film ->
                    FilmCard(
                        name = Film.name,
                        date = Film.date,
                        grade = Film.grade,
                        colorIndex = Film.colorIndex,
                        modifier = Modifier.clickable{
                            navController.navigate("editor?FilmId=${Film.id}")
                        }
                    )

                }
            }
        }
    }
}
