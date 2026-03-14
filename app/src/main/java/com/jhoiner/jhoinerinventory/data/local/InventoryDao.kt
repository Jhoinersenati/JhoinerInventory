package com.jhoiner.jhoinerinventory.data.local

import androidx.room.*
import com.jhoiner.jhoinerinventory.data.model.Asistente
import com.jhoiner.jhoinerinventory.data.model.Evento
import kotlinx.coroutines.flow.Flow

@Dao
interface InventoryDao {
    // --- CRUD EVENTOS ---
    @Query("SELECT * FROM eventos ORDER BY fecha DESC")
    fun getAllEventos(): Flow<List<Evento>>

    @Query("SELECT * FROM eventos WHERE nombre LIKE '%' || :searchQuery || '%' ORDER BY fecha DESC")
    fun searchEventos(searchQuery: String): Flow<List<Evento>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertEvento(evento: Evento)

    @Update
    suspend fun updateEvento(evento: Evento)

    @Delete
    suspend fun deleteEvento(evento: Evento)

    // --- CRUD ASISTENTES ---
    @Query("SELECT * FROM asistentes WHERE eventoId = :idEvento")
    fun getAsistentesByEvento(idEvento: Int): Flow<List<Asistente>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAsistente(asistente: Asistente)

    @Update
    suspend fun updateAsistente(asistente: Asistente)

    @Delete
    suspend fun deleteAsistente(asistente: Asistente)
}