package com.miempresa.lab09.presentation.screens


import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Divider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.miempresa.lab09.viewmodel.CursoViewModel
import com.miempresa.lab09.viewmodel.InstructorViewModel
import com.miempresa.lab09.data.model.Curso

@Composable
fun CursoListScreen(
    cursoViewModel: CursoViewModel,
    instructorViewModel: InstructorViewModel
) {
    val cursosState = cursoViewModel.cursos.collectAsState()
    val instructorsState = instructorViewModel.instructors.collectAsState()

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = "Lista de Cursos",
                style = MaterialTheme.typography.headlineSmall
            )

            Spacer(modifier = Modifier.height(8.dp))

            if (cursosState.value.isEmpty()) {
                Text(
                    text = "No hay cursos registrados",
                    style = MaterialTheme.typography.bodyMedium,
                    modifier = Modifier.padding(16.dp)
                )
            } else {
                LazyColumn {
                    items(cursosState.value) { curso ->
                        val instructor = instructorsState.value.find { it.codigo == curso.idInstructor }
                        CursoRow(curso, instructor?.let { "${it.apellido}, ${it.nombre}" } ?: "Sin instructor")
                        Divider(modifier = Modifier.padding(vertical = 4.dp))
                    }
                }
            }
        }
    }
}

@Composable
fun CursoRow(curso: Curso, instructorNombre: String) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp)
    ) {
        Text(
            text = curso.nombreCurso,
            style = MaterialTheme.typography.titleMedium
        )

        Spacer(modifier = Modifier.height(4.dp))

        Text(
            text = "ID: ${curso.idCurso}",
            style = MaterialTheme.typography.bodySmall
        )

        Text(
            text = "Créditos: ${curso.creditos}",
            style = MaterialTheme.typography.bodyMedium
        )

        Text(
            text = "Instructor: $instructorNombre",
            style = MaterialTheme.typography.bodyMedium
        )
    }
}