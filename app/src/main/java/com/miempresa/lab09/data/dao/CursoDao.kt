package com.miempresa.lab09.data.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import com.miempresa.lab09.data.model.Curso
import kotlinx.coroutines.flow.Flow

@Dao
interface CursoDao {

    @Insert
    suspend fun insert(curso: Curso): Long

    @Update
    suspend fun update(curso: Curso)

    @Delete
    suspend fun delete(curso: Curso)

    @Query("SELECT * FROM curso ORDER BY nombreCurso ASC")
    fun getAllCursos(): Flow<List<Curso>>

    @Query("SELECT * FROM curso WHERE idCurso = :id")
    suspend fun getCursoById(id: Int): Curso?

    @Query("SELECT * FROM curso WHERE idInstructor = :instructorId")
    fun getCursosByInstructor(instructorId: Int): Flow<List<Curso>>
}