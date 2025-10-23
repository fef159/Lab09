package com.miempresa.lab09.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.miempresa.lab09.data.db.AppDatabase
import com.miempresa.lab09.data.model.Instructor
import com.miempresa.lab09.presentation.repository.InstructorRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class InstructorViewModel(application: Application) : AndroidViewModel(application) {

    private val repository: InstructorRepository

    // Estado observable con lista de instructores
    val instructors: StateFlow<List<Instructor>>

    init {
        val dao = AppDatabase.getInstance(application).instructorDao()
        repository = InstructorRepository(dao)

        instructors = repository.getAll()
            .map { it }
            .stateIn(viewModelScope, SharingStarted.Lazily, emptyList())
    }

    fun insertInstructor(apellido: String, nombre: String, horas: Int, pagoHora: Double) {
        val inst = Instructor(
            apellido = apellido,
            nombre = nombre,
            horasDictadas = horas,
            pagoPorHora = pagoHora
        )

        viewModelScope.launch {
            repository.insert(inst)
        }
    }

    fun updateInstructor(instructor: Instructor) {
        viewModelScope.launch {
            repository.update(instructor)
        }
    }

    fun deleteInstructor(instructor: Instructor) {
        viewModelScope.launch {
            repository.delete(instructor)
        }
    }
}