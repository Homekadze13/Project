package com.example.project.veiwModel

import androidx.lifecycle.ViewModel
import com.example.project.model.Film
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class filmsveiwModel : ViewModel() {
    private val _Films = MutableStateFlow<List<Film>>(emptyList())
    val Films: StateFlow<List<Film>> = _Films.asStateFlow()

    fun addFilm(Film: Film) {
        _Films.value = Films.value + Film
    }

    fun removeFilm(Film: Film) {
        _Films.value = Films.value - Film
    }
}