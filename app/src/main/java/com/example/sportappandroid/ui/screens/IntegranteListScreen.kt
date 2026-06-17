package com.example.sportappandroid.ui.screens
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.TextButton
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.sportappandroid.viewmodel.IntegranteViewModel


@Composable
fun IntegranteListScreen(
    viewModel: IntegranteViewModel = viewModel()
) {

    val integrantes by viewModel.integrantes.collectAsState()
    val loading by viewModel.loading.collectAsState()
    var selectedIntegrante by remember {
        mutableStateOf<com.example.sportappandroid.data.model.Integrante?>(null)
    }
    var showCreateDialog by remember {
        mutableStateOf(false)
    }
    LaunchedEffect(Unit) {
        viewModel.loadIntegrantes()
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        Text(
            text = "Integrantes NBA",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = {
                showCreateDialog = true
            }
        ) {
            Text("Crear Jugador")
        }

        Spacer(modifier = Modifier.height(16.dp))

        if (loading) {

            CircularProgressIndicator()

        } else {

            LazyColumn(
                modifier = Modifier.weight(1f)
            ) {

                items(integrantes) { integrante ->

                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 4.dp)
                    ) {

                        Column(
                            modifier = Modifier.padding(16.dp)
                        ) {

                            Text(
                                text = integrante.NombreCompleto
                            )

                            Text(
                                text = "ID: ${integrante.ID}"
                            )

                            Spacer(
                                modifier = Modifier.height(8.dp)
                            )

                            Button(
                                onClick = {
                                    selectedIntegrante = integrante
                                }
                            ) {
                                Text("Ver detalle")
                            }
                        }
                    }

                    }
                }
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {

                Button(
                    onClick = {
                        viewModel.previousPage()
                    }
                ) {
                    Text("Anterior")
                }

                Button(
                    onClick = {
                        viewModel.nextPage()
                    }
                ) {
                    Text("Siguiente")
                }
            }
        }
    selectedIntegrante?.let { integrante ->

        AlertDialog(
            onDismissRequest = {
                selectedIntegrante = null
            },

            title = {
                Text("Detalle del Integrante")
            },

            text = {

                Column {

                    Text("Nombre: ${integrante.NombreCompleto}")

                    Text("ID: ${integrante.ID}")

                    Text("Activo: ${integrante.Activo}")

                    Text("Fecha: ${integrante.FechaNacimiento}")

                    Text(
                        "Roles: ${
                            integrante.roles?.joinToString(", ")
                                ?: "Sin roles"
                        }"
                    )
                }
            },

            confirmButton = {

                TextButton(
                    onClick = {
                        selectedIntegrante = null
                    }
                ) {
                    Text("Cerrar")
                }
            }
        )
    }
    if (showCreateDialog) {

        CreateIntegranteScreen(
            viewModel = viewModel,
            onClose = {
                showCreateDialog = false
            }
        )
    }
    }
