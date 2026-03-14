package com.jhoiner.jhoinerinventory.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.jhoiner.jhoinerinventory.data.local.InventoryDao
import com.jhoiner.jhoinerinventory.data.model.Asistente
import com.jhoiner.jhoinerinventory.data.model.Evento
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class InventoryViewModel(private val dao: InventoryDao) : ViewModel() {

    // --- LÓGICA DE EVENTOS ---

    // Obtenemos todos los eventos de Jhoiner y los convertimos en un estado para la UI
    val eventos: StateFlow<List<Evento>> = dao.getAllEventos()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    // Función para buscar eventos por nombre
    fun buscarEventos(query: String) = dao.searchEventos(query)

    fun agregarOEditarEvento(evento: Evento) {
        viewModelScope.launch {
            if (evento.id == 0) dao.insertEvento(evento) else dao.updateEvento(evento)
        }
    }

    fun eliminarEvento(evento: Evento) {
        viewModelScope.launch { dao.deleteEvento(evento) }
    }

    // --- LÓGICA DE ASISTENTES ---

    // Función para obtener asistentes filtrados por el evento seleccionado
    fun obtenerAsistentes(eventoId: Int) = dao.getAsistentesByEvento(eventoId)

    fun agregarOEditarAsistente(asistente: Asistente) {
        viewModelScope.launch {
            if (asistente.id == 0) dao.insertAsistente(asistente) else dao.updateAsistente(asistente)
        }
    }

    fun eliminarAsistente(asistente: Asistente) {
        viewModelScope.launch { dao.deleteAsistente(asistente) }
    }

    // Factory para crear el ViewModel con el DAO
    class Factory(private val dao: InventoryDao) : ViewModelProvider.Factory {
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            if (modelClass.isAssignableFrom(InventoryViewModel::class.java)) {
                @Suppress("UNCHECKED_CAST")
                return InventoryViewModel(dao) as T
            }
            throw IllegalArgumentException("Unknown ViewModel class")
        }
    }
}
