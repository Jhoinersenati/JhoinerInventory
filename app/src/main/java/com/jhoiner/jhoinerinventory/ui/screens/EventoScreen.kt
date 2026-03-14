package com.jhoiner.jhoinerinventory.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.jhoiner.jhoinerinventory.data.model.Evento
import com.jhoiner.jhoinerinventory.ui.viewmodel.InventoryViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EventoScreen(viewModel: InventoryViewModel, onNavigateToAsistentes: (Int) -> Unit) {
    var searchQuery by remember { mutableStateOf("") }
    val eventos by if (searchQuery.isBlank()) {
        viewModel.eventos.collectAsState()
    } else {
        viewModel.buscarEventos(searchQuery).collectAsState(initial = emptyList())
    }
    
    var showDialog by remember { mutableStateOf(false) }
    var eventoAEditar by remember { mutableStateOf<Evento?>(null) }

    Scaffold(
        topBar = { TopAppBar(title = { Text("Gestión de Eventos") }) },
        floatingActionButton = {
            FloatingActionButton(onClick = { 
                eventoAEditar = null
                showDialog = true 
            }) {
                Icon(Icons.Default.Add, contentDescription = "Agregar Evento")
            }
        }
    ) { padding ->
        Column(modifier = Modifier.padding(padding).fillMaxSize()) {
            // Barra de búsqueda de Jhoiner
            TextField(
                value = searchQuery,
                onValueChange = { searchQuery = it },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(8.dp),
                placeholder = { Text("Buscar evento...") },
                leadingIcon = { Icon(Icons.Default.Search, contentDescription = null) },
                singleLine = true,
                colors = TextFieldDefaults.colors(
                    focusedContainerColor = MaterialTheme.colorScheme.surfaceVariant,
                    unfocusedContainerColor = MaterialTheme.colorScheme.surfaceVariant
                )
            )

            if (eventos.isEmpty()) {
                Box(modifier = Modifier.fillMaxSize().weight(1f), contentAlignment = Alignment.Center) {
                    Text(if (searchQuery.isBlank()) "No hay eventos. ¡Crea el primero!" else "No se encontraron eventos")
                }
            } else {
                LazyColumn(modifier = Modifier.fillMaxSize().weight(1f)) {
                    items(eventos) { evento ->
                        Card(
                            modifier = Modifier.fillMaxWidth().padding(horizontal = 8.dp, vertical = 4.dp),
                            onClick = { onNavigateToAsistentes(evento.id) }
                        ) {
                            Row(
                                modifier = Modifier.padding(16.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(evento.nombre, style = MaterialTheme.typography.titleLarge)
                                    Text("Fecha: ${evento.fecha}", style = MaterialTheme.typography.bodyMedium)
                                    Text("Lugar: ${evento.ubicacion}", style = MaterialTheme.typography.bodySmall)
                                }
                                IconButton(onClick = { 
                                    eventoAEditar = evento
                                    showDialog = true 
                                }) {
                                    Icon(Icons.Default.Edit, contentDescription = "Editar", tint = MaterialTheme.colorScheme.primary)
                                }
                                IconButton(onClick = { viewModel.eliminarEvento(evento) }) {
                                    Icon(Icons.Default.Delete, contentDescription = "Eliminar", tint = MaterialTheme.colorScheme.error)
                                }
                            }
                        }
                    }
                }
            }
        }

        if (showDialog) {
            EventoDialog(
                evento = eventoAEditar,
                onDismiss = { showDialog = false },
                onConfirm = { nuevoEvento ->
                    viewModel.agregarOEditarEvento(nuevoEvento)
                    showDialog = false
                }
            )
        }
    }
}

@Composable
fun EventoDialog(
    evento: Evento?,
    onDismiss: () -> Unit,
    onConfirm: (Evento) -> Unit
) {
    var nombre by remember { mutableStateOf(evento?.nombre ?: "") }
    var fecha by remember { mutableStateOf(evento?.fecha ?: "") }
    var ubicacion by remember { mutableStateOf(evento?.ubicacion ?: "") }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(if (evento == null) "Nuevo Evento" else "Editar Evento") },
        text = {
            Column {
                TextField(value = nombre, onValueChange = { nombre = it }, label = { Text("Nombre") })
                Spacer(modifier = Modifier.height(8.dp))
                TextField(value = fecha, onValueChange = { fecha = it }, label = { Text("Fecha (DD/MM/AAAA)") })
                Spacer(modifier = Modifier.height(8.dp))
                TextField(value = ubicacion, onValueChange = { ubicacion = it }, label = { Text("Ubicación") })
            }
        },
        confirmButton = {
            Button(onClick = { 
                onConfirm(Evento(id = evento?.id ?: 0, nombre = nombre, fecha = fecha, ubicacion = ubicacion))
            }) {
                Text("Guardar")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) { Text("Cancelar") }
        }
    )
}
