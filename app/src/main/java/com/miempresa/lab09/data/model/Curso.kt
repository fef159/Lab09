package com.miempresa.lab09.data.model

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.PrimaryKey

@Entity(
    tableName = "curso",
    foreignKeys = [
        ForeignKey(
            entity = Instructor::class,
            parentColumns = ["codigo"],
            childColumns = ["idInstructor"],
            onDelete = ForeignKey.CASCADE
        )
    ]
)
data class Curso(
    @PrimaryKey(autoGenerate = true)
    val idCurso: Int = 0,
    val nombreCurso: String,
    val creditos: Int,
    val idInstructor: Int
)