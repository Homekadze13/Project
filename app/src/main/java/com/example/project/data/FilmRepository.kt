package com.example.project.data

import com.example.project.model.Film
import kotlinx.coroutines.flow.Flow

class   FilmRepository(private val dao: FilmDAO) {
    fun observeAll(): Flow<List<Film>> = dao.observeAll()

    fun observeById(id: Long): Flow<Film?> = dao.observeById(id)

    suspend fun add(Film: Film) = dao.insert(Film)
    suspend fun update(Film: Film) = dao.update(Film)
    suspend fun delete(Film: Film) = dao.delete(Film)
}