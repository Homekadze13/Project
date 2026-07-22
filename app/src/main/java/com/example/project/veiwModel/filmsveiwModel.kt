package com.example.project.veiwModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.project.data.FilmRepository
import com.example.project.model.Film
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch


class filmviewModel(private val repository: FilmRepository) : ViewModel() {
    val Film: StateFlow<List<Film>> = repository.observeAll().
    stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    fun observeFilm(id: Long): Flow<Film?> = repository.observeById(id)
    fun addFilm(name: String, date: String, grade: String, description: String, colorIndex: Any) {
        viewModelScope.launch {
            repository.add(Film(name = name, date = date, grade = grade, description = description, colorIndex = colorIndex as Int))
        }
    }

    fun updateFilm(id: Long, name: String, date: String, grade: String, description: String, colorIndex: Any) {
        viewModelScope.launch {
            repository.update(Film(id = id, name = name, date = date, grade = grade, description = description, colorIndex = colorIndex as Int))
        }
    }

    fun removeFilm(Film: Film) {
        viewModelScope.launch {
            repository.delete(Film)
        }
    }

}