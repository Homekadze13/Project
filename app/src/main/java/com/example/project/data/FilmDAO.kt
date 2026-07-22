package com.example.project.data

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import com.example.project.model.Film
import kotlinx.coroutines.flow.Flow

@Dao
interface FilmDAO {
    @Query("SELECT * FROM Films ORDER BY id DESC")
    fun observeAll(): Flow<List<Film>>

    @Query("SELECT * FROM Films WHERE id = :id")
    fun observeById(id: Long): Flow<Film?>

    @Insert
    suspend fun insert(Film: Film)

    @Update
    suspend fun update(Film: Film)

    @Delete
    suspend fun delete(Film: Film)
}