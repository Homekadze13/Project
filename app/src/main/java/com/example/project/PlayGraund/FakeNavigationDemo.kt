package com.example.Project.playground

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.Project.ui.components.FilmCard


@Composable
fun MultiButtonDemo() {
    var firstText by remember { mutableStateOf("Еще не нажато") }
    var secondText by remember { mutableStateOf("Еще не нажато") }

    Row(modifier = Modifier.padding(12.dp)) {
        Column(modifier = Modifier.padding(12.dp)) {
            Text(text = firstText)
            Button(onClick = { firstText = "Нажата первая кнопка"}) {
                Text(text = "Кнопка 1")
            }
        }
        Column(modifier = Modifier.padding(12.dp)) {
            Text(text = secondText)
            Button(onClick = { secondText = "Нажата вторая кнопка"}) {
                Text(text = "Кнопка 2")
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun MultiButtonDemoPreview() {
    MultiButtonDemo()
}


@Composable
fun FakeNavigationDemo() {
    var screen by remember {  mutableStateOf("list")}

    when (screen) {
        "list" -> Column(modifier = Modifier.padding(52.dp)) {
            FilmCard(
                "Пираты карибского моря", "5 апреля", grade = "10 из 10", colorIndex=2)
            Button(onClick = {screen = "details"}) {
                Text(text = "Поробнее")
            }
        }
        "details" -> Column(modifier = Modifier.padding(52.dp)) {
            Text("Здесь будет более подробная информация о фильме")
            Button(onClick = { screen = "list" }) {
                Text(text = "Назад")
            }
        }
    }
}

@Preview
@Composable
fun FakeNavigationDemoPreview() {
    FakeNavigationDemo()
}