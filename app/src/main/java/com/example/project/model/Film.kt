package com.example.project.model

import androidx.room.Entity
import androidx.room.PrimaryKey


@Entity(tableName = "Films")
data class Film(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val name: String, val date: String, val grade: String, val description: String, val colorIndex: Int)