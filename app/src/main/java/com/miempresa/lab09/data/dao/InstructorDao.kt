package com.miempresa.lab09.data.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import com.miempresa.lab09.data.model.Instructor
import kotlinx.coroutines.flow.Flow

@Dao
interface InstructorDao {

    @Insert
    suspend fun insert(instructor: Instructor): Long

    @Update
    suspend fun update(instructor: Instructor)

    @Delete
    suspend fun delete(instructor: Instructor)

    @Query("SELECT * FROM instructor ORDER BY apellido ASC")
    fun getAllInstructors(): Flow<List<Instructor>>

    @Query("SELECT * FROM instructor WHERE codigo = :id")
    suspend fun getInstructorById(id: Int): Instructor?
}