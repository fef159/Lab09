package com.miempresa.lab09.presentation.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.miempresa.lab09.data.model.Instructor

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CursoFormScreen(
    instructores: List<Instructor>,
    onSave: (nombreCurso: String, creditos: Int, idInstructor: Int) -> Unit
) {
    var nombreCurso by remember { mutableStateOf("") }
    var creditos by remember { mutableStateOf("") }
    var selectedInstructor by remember { mutableStateOf<Instructor?>(null) }
    var expanded by remember { mutableStateOf(false) }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Text(
                text = "Registrar Curso",
                style = MaterialTheme.typography.headlineSmall,
                modifier = Modifier.padding(bottom = 16.dp)
            )

            OutlinedTextField(
                value = nombreCurso,
                onValueChange = { nombreCurso = it },
                label = { Text("Nombre del Curso") },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(8.dp))

            OutlinedTextField(
                value = creditos,
                onValueChange = { creditos = it.filter { ch -> ch.isDigit() } },
                label = { Text("Créditos") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(8.dp))

            // Dropdown para seleccionar instructor
            ExposedDropdownMenuBox(
                expanded = expanded,
                onExpandedChange = { expanded = !expanded }
            ) {
                OutlinedTextField(
                    value = selectedInstructor?.let { "${it.apellido}, ${it.nombre}" } ?: "",
                    onValueChange = {},
                    readOnly = true,
                    label = { Text("Instructor") },
                    trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded) },
                    modifier = Modifier
                        .fillMaxWidth()
                        .menuAnchor()
                )

                ExposedDropdownMenu(
                    expanded = expanded,
                    onDismissRequest = { expanded = false }
                ) {
                    if (instructores.isEmpty()) {
                        DropdownMenuItem(
                            text = { Text("No hay instructores") },
                            onClick = { }
                        )
                    } else {
                        instructores.forEach { instructor ->
                            DropdownMenuItem(
                                text = { Text("${instructor.apellido}, ${instructor.nombre}") },
                                onClick = {
                                    selectedInstructor = instructor
                                    expanded = false
                                }
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            Button(
                onClick = {
                    val creditosInt = creditos.toIntOrNull() ?: 0

                    if (nombreCurso.isNotBlank() && creditosInt > 0 && selectedInstructor != null) {
                        onSave(nombreCurso.trim(), creditosInt, selectedInstructor!!.codigo)

                        // Limpiar campos
                        nombreCurso = ""
                        creditos = ""
                        selectedInstructor = null
                    }
                },
                modifier = Modifier.fillMaxWidth(),
                enabled = selectedInstructor != null && nombreCurso.isNotBlank() && creditos.isNotBlank()
            ) {
                Text("Guardar Curso")
            }
        }
    }
}