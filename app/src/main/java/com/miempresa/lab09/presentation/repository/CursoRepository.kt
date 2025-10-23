package com.miempresa.lab09.presentation.repository

import com.miempresa.lab09.data.dao.CursoDao
import com.miempresa.lab09.data.model.Curso
import kotlinx.coroutines.flow.Flow

class CursoRepository(private val dao: CursoDao) {

    suspend fun insert(curso: Curso): Long {
        return dao.insert(curso)
    }

    suspend fun update(curso: Curso) {
        dao.update(curso)
    }

    suspend fun delete(curso: Curso) {
        dao.delete(curso)
    }

    fun getAll(): Flow<List<Curso>> = dao.getAllCursos()

    suspend fun getById(id: Int): Curso? = dao.getCursoById(id)

    fun getByInstructor(instructorId: Int): Flow<List<Curso>> =
        dao.getCursosByInstructor(instructorId)
}