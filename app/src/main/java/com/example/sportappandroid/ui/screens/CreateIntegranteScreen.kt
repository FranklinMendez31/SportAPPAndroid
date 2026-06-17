package com.example.sportappandroid.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.sportappandroid.viewmodel.IntegranteViewModel

@Composable
fun CreateIntegranteScreen(
    viewModel: IntegranteViewModel,
    onClose: () -> Unit
) {

    var idLiga by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var nombre by remember { mutableStateOf("") }
    var fechaNacimiento by remember { mutableStateOf("2000-01-01T00:00:00Z") }

    AlertDialog(

        onDismissRequest = onClose,

        title = {
            Text("Crear Integrante")
        },

        text = {

            Column {

                OutlinedTextField(
                    value = idLiga,
                    onValueChange = { idLiga = it },
                    label = { Text("ID Liga") }
                )

                OutlinedTextField(
                    value = password,
                    onValueChange = { password = it },
                    label = { Text("Password") }
                )

                OutlinedTextField(
                    value = nombre,
                    onValueChange = { nombre = it },
                    label = { Text("Nombre") }
                )
            }
        },

        confirmButton = {

            Button(
                onClick = {

                    viewModel.createIntegrante(
                        idLiga = idLiga,
                        secretPass = password,
                        nombre = nombre,
                        fechaNacimiento = fechaNacimiento,
                        activo = true,
                        roles = emptyList()
                    )

                    onClose()
                }
            ) {
                Text("Guardar")
            }
        },

        dismissButton = {

            Button(
                onClick = onClose
            ) {
                Text("Cancelar")
            }
        }
    )
}