package com.example.project.ui.theme

import android.annotation.SuppressLint
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.DatePicker
import androidx.compose.material3.DatePickerDialog
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TimePicker
import androidx.compose.material3.rememberDatePickerState
import androidx.compose.material3.rememberTimePickerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.project.ui.theme.theme.FilmPalette
import com.example.project.veiwModel.filmviewModel
import java.time.Instant
import java.time.ZoneOffset

@SuppressLint("NewApi")
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EditorScreen(
    FilmId: Long,
    navController: NavController,
    viewModel: filmviewModel
) {
    val existingFilm by remember(key1 = FilmId) { viewModel.observeFilm(FilmId) }
        .collectAsState(initial = null)
    var name by remember(existingFilm) { mutableStateOf(existingFilm?.name ?: "") }
    var date by remember(existingFilm) { mutableStateOf(existingFilm?.date ?: "") }
    var grade by remember(existingFilm) { mutableStateOf(existingFilm?.grade ?: "") }
    var description by remember(existingFilm) { mutableStateOf(existingFilm?.description ?: "") }
    var colorIndex by remember(existingFilm) { mutableStateOf(existingFilm?.colorIndex ?: 0) }

    var showDatePicker by remember { mutableStateOf(false) }
    var showTimePicker by remember { mutableStateOf(false) }
    var showDeleteConfirm by remember { mutableStateOf(false) }


    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        OutlinedTextField(
            value = name,
            onValueChange = { name = it },
            label = { Text("Название фильма") })

        OutlinedButton(onClick = {showDatePicker = true}) {
            Text(if (date.isEmpty()) "Выбрать дату промотра" else date)
        }
        OutlinedButton(onClick = {showTimePicker = true}) {
            Text(if (grade.isEmpty()) "Оценить" else grade)
        }

        OutlinedTextField(
            value = description,
            onValueChange = { description = it },
            label = { Text("Описание") })

        Spacer(modifier = Modifier.height(12.dp))

        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            FilmPalette.forEachIndexed { index, color ->
                Box(
                    modifier = Modifier
                        .size(48.dp)
                        .clip(CircleShape)
                        .background(color)
                        .border(
                            width = if (index == colorIndex) 3.dp else 0.dp,
                            color = MaterialTheme.colorScheme.primary,
                            shape = CircleShape
                        )
                        .clickable {colorIndex = index}
                )
            }
        }
        Spacer(modifier = Modifier.height(12.dp))

        Button(onClick = {
            if (existingFilm != null) {
                viewModel.updateFilm(FilmId, name, date, grade, description, colorIndex)
            } else {
                viewModel.addFilm(name, date, grade, description, colorIndex)
            }
            navController.popBackStack()
        }) {
            Text(if (existingFilm != null) "Сохранить изменения" else "Добавить фильм")
        }

        if (existingFilm != null) {
            TextButton(onClick = {showDeleteConfirm = true}) {
                Text("Удалить фильм", color = MaterialTheme.colorScheme.error)
            }
        }
    }

    if (showDatePicker) {
        val datePickerState = rememberDatePickerState()
        DatePickerDialog(
            onDismissRequest = {showDatePicker = false},
            confirmButton = {
                TextButton(onClick ={
                    datePickerState.selectedDateMillis?.let {millis ->
                        date = Instant.ofEpochMilli(millis).atZone(ZoneOffset.UTC).toLocalDate().toString()
                    }
                    showDatePicker = false
                }
                ) { Text("OK") }
            },
            dismissButton = {
                TextButton(onClick = {showDatePicker = false}
                ) {
                    Text("Отмена")
                }
            }
        ) { DatePicker(state = datePickerState) }
    }

    if (showTimePicker) {
        val timePickerState = rememberTimePickerState(is24Hour = true)
        AlertDialog(
            onDismissRequest = {showTimePicker = false},
            text = { TimePicker(state = timePickerState) },
            confirmButton = {
                TextButton(onClick = {
                    grade = "%02d:%02d".format(timePickerState.hour, timePickerState.minute)
                    showTimePicker = false
                }
                ) {
                    Text("OK")
                }
            },
            dismissButton = {
                TextButton(onClick = {showTimePicker = false}
                ) {
                    Text("Отмена")
                }
            }
        )

    }

    if (showDeleteConfirm) {
        AlertDialog(
            onDismissRequest = { showDeleteConfirm = false },
            title = { Text("Удалить фильм?") },
            text = { Text("Это действие нельзя отменить.") },
            confirmButton = {
                TextButton(onClick = {
                    existingFilm?.let { viewModel.removeFilm(it) }
                    showDeleteConfirm = false
                    navController.popBackStack()
                }) { Text("Удалить") }
            },
            dismissButton = {
                TextButton(onClick = { showDeleteConfirm = false }) { Text("Отмена") }
            }
        )
    }

}