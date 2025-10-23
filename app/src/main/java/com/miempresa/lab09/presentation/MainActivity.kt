package com.miempresa.lab09.presentation

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.miempresa.lab09.presentation.screens.*
import com.miempresa.lab09.viewmodel.InstructorViewModel
import com.miempresa.lab09.viewmodel.CursoViewModel

class MainActivity : ComponentActivity() {

    private val instructorViewModel: InstructorViewModel by viewModels()
    private val cursoViewModel: CursoViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    MainScreen(instructorViewModel, cursoViewModel)
                }
            }
        }
    }
}

@Composable
fun MainScreen(
    instructorViewModel: InstructorViewModel,
    cursoViewModel: CursoViewModel
) {
    var selectedTab by remember { mutableStateOf(0) }
    val instructorsState = instructorViewModel.instructors.collectAsState()

    Column(modifier = Modifier.fillMaxSize()) {
        // TabRow para cambiar entre Instructores y Cursos
        TabRow(selectedTabIndex = selectedTab) {
            Tab(
                selected = selectedTab == 0,
                onClick = { selectedTab = 0 },
                text = { Text("Instructores") }
            )
            Tab(
                selected = selectedTab == 1,
                onClick = { selectedTab = 1 },
                text = { Text("Cursos") }
            )
        }

        // Contenido según la pestaña seleccionada
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(8.dp)
        ) {
            when (selectedTab) {
                0 -> {
                    // Pantalla de Instructores
                    InstructorFormScreen(
                        onSave = { apellido, nombre, horas, pago ->
                            instructorViewModel.insertInstructor(apellido, nombre, horas, pago)
                        }
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                    InstructorListScreen(viewModel = instructorViewModel)
                }
                1 -> {
                    // Pantalla de Cursos
                    CursoFormScreen(
                        instructores = instructorsState.value,
                        onSave = { nombreCurso, creditos, idInstructor ->
                            cursoViewModel.insertCurso(nombreCurso, creditos, idInstructor)
                        }
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                    CursoListScreen(
                        cursoViewModel = cursoViewModel,
                        instructorViewModel = instructorViewModel
                    )
                }
            }
        }
    }
}