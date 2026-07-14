package com.example.project

import android.os.Bundle
import android.os.ParcelFileDescriptor
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
//import androidx.compose.material.icons.Icons
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.project.ui.theme.ProjectTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ProjectTheme()  {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    ScheduleScreen(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

@Composable
fun FilmCard(name: String, grade: String) {
    Card(modifier = Modifier.fillMaxWidth().padding(8.dp)) {
        Column(modifier = Modifier.padding(12.dp)) {
            Text(text = name, style = MaterialTheme.typography. bodyMedium)
            Text(text = grade, style = MaterialTheme.typography.bodySmall)
        }
    }
}

data class Film(val name: String, val grade: String, val description: String)

@Composable
fun FilmListDemo() {
    val Films = remember {
        mutableStateListOf(
            Film("ПД", "11:00 - 14:00", "онлайн"),
            Film("Встреча", "14:00 - 15:00", "демострация работы"),
            Film("интенсив", "15:00 - 17:00", "онлайн")
        )
    }

    LazyColumn {
        items(Films) {
                Film -> FilmCard(name = Film.name, grade = Film.grade)
        }
    }
}

@Composable
fun ScheduleScreen(modifier: Modifier = Modifier) {
    var name by remember { mutableStateOf("") }
    var grade by remember { mutableStateOf("") }
    var description by remember { mutableStateOf("") }
    val Films = remember {
        mutableStateListOf(
            Film("Пираты Карибского моря", "10 из 10 СМЕКАЕШЬ", "онлайн"),
            Film("Звездные войны", "7.0", "демострация работы"),
            Film("Гарри Потер", "8.0", "онлайн"),
            Film("Kingsman",  "10.0", "онлайн")
        )
    }

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        OutlinedTextField(
            value = name,
            onValueChange = { name = it },
            label = {Text("Название Фильма")})
        OutlinedTextField(
            value = grade,
            onValueChange = { grade = it },
            label = {Text("Оценка")})
        OutlinedTextField(
            value = description,
            onValueChange = { description = it },
            label = {Text("Описание")})

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = {
                Films.add(Film(name, grade, description))
                name = ""
                grade = ""
                description = ""
            }
        ) {
            Text("Добавить Фильм")
        }

        Spacer(modifier = Modifier.height(16.dp))

        LazyColumn {
            items(Films) {
                    Film -> FilmCard(name = Film.name, grade = Film.grade)
            }
        }
    }

}


@Preview
@Composable
fun ScheduleScreenPreview() {
    Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
        ScheduleScreen(modifier = Modifier.padding(innerPadding))
    }
}