package com.miempresa.lab09.presentation.repository

import com.miempresa.lab09.data.dao.InstructorDao
import com.miempresa.lab09.data.model.Instructor
import kotlinx.coroutines.flow.Flow

class InstructorRepository(private val dao: InstructorDao) {

    suspend fun insert(instructor: Instructor): Long {
        return dao.insert(instructor)
    }

    suspend fun update(instructor: Instructor) {
        dao.update(instructor)
    }

    suspend fun delete(instructor: Instructor) {
        dao.delete(instructor)
    }

    fun getAll(): Flow<List<Instructor>> = dao.getAllInstructors()

    suspend fun getById(id: Int): Instructor? = dao.getInstructorById(id)
}