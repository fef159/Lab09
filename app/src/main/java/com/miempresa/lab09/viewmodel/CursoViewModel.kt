package com.miempresa.lab09.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.miempresa.lab09.data.db.AppDatabase
import com.miempresa.lab09.data.model.Curso
import com.miempresa.lab09.presentation.repository.CursoRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class CursoViewModel(application: Application) : AndroidViewModel(application) {

    private val repository: CursoRepository

    // Estado observable con lista de cursos
    val cursos: StateFlow<List<Curso>>

    init {
        val dao = AppDatabase.getInstance(application).cursoDao()
        repository = CursoRepository(dao)

        cursos = repository.getAll()
            .map { it }
            .stateIn(viewModelScope, SharingStarted.Lazily, emptyList())
    }

    fun insertCurso(nombreCurso: String, creditos: Int, idInstructor: Int) {
        val curso = Curso(
            nombreCurso = nombreCurso,
            creditos = creditos,
            idInstructor = idInstructor
        )

        viewModelScope.launch {
            repository.insert(curso)
        }
    }

    fun updateCurso(curso: Curso) {
        viewModelScope.launch {
            repository.update(curso)
        }
    }

    fun deleteCurso(curso: Curso) {
        viewModelScope.launch {
            repository.delete(curso)
        }
    }
}