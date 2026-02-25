package com.jhoiner.jhoinerinventory.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.jhoiner.jhoinerinventory.data.model.Asistente
import com.jhoiner.jhoinerinventory.ui.viewmodel.InventoryViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AsistenteScreen(eventoId: Int, viewModel: InventoryViewModel, onBack: () -> Unit) {
    val asistentes by viewModel.obtenerAsistentes(eventoId).collectAsState(initial = emptyList())
    var showDialog by remember { mutableStateOf(false) }
    var asistenteAEditar by remember { mutableStateOf<Asistente?>(null) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Asistentes") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Volver")
                    }
                }
            )
        },
        floatingActionButton = {
            FloatingActionButton(onClick = { 
                asistenteAEditar = null
                showDialog = true 
            }) {
                Icon(Icons.Default.Add, contentDescription = "Agregar Asistente")
            }
        }
    ) { padding ->
        if (asistentes.isEmpty()) {
            Box(modifier = Modifier.fillMaxSize().padding(padding), contentAlignment = Alignment.Center) {
                Text("No hay asistentes registrados.")
            }
        }

        LazyColumn(contentPadding = padding, modifier = Modifier.fillMaxSize()) {
            items(asistentes) { asistente ->
                Card(modifier = Modifier.fillMaxWidth().padding(8.dp)) {
                    Row(
                        modifier = Modifier.padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(asistente.nombre, style = MaterialTheme.typography.titleLarge)
                            Text(asistente.correo, style = MaterialTheme.typography.bodyMedium)
                        }
                        IconButton(onClick = { 
                            asistenteAEditar = asistente
                            showDialog = true 
                        }) {
                            Icon(Icons.Default.Edit, contentDescription = "Editar", tint = MaterialTheme.colorScheme.primary)
                        }
                        IconButton(onClick = { viewModel.eliminarAsistente(asistente) }) {
                            Icon(Icons.Default.Delete, contentDescription = "Eliminar", tint = MaterialTheme.colorScheme.error)
                        }
                    }
                }
            }
        }

        if (showDialog) {
            AsistenteDialog(
                asistente = asistenteAEditar,
                eventoId = eventoId,
                onDismiss = { showDialog = false },
                onConfirm = { nuevoAsistente ->
                    viewModel.agregarOEditarAsistente(nuevoAsistente)
                    showDialog = false
                }
            )
        }
    }
}

@Composable
fun AsistenteDialog(
    asistente: Asistente?,
    eventoId: Int,
    onDismiss: () -> Unit,
    onConfirm: (Asistente) -> Unit
) {
    var nombre by remember { mutableStateOf(asistente?.nombre ?: "") }
    var correo by remember { mutableStateOf(asistente?.correo ?: "") }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(if (asistente == null) "Nuevo Asistente" else "Editar Asistente") },
        text = {
            Column {
                TextField(value = nombre, onValueChange = { nombre = it }, label = { Text("Nombre Completo") })
                Spacer(modifier = Modifier.height(8.dp))
                TextField(value = correo, onValueChange = { correo = it }, label = { Text("Correo Electrónico") })
            }
        },
        confirmButton = {
            Button(onClick = { 
                onConfirm(Asistente(id = asistente?.id ?: 0, nombre = nombre, correo = correo, eventoId = eventoId))
            }) {
                Text("Guardar")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) { Text("Cancelar") }
        }
    )
}
