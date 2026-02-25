package com.jhoiner.jhoinerinventory.data.model

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "asistentes",
    foreignKeys = [
        ForeignKey(
            entity = Evento::class,
            parentColumns = ["id"],
            childColumns = ["eventoId"],
            onDelete = ForeignKey.CASCADE // Si borras el evento, se borran sus asistentes
        )
    ],
    indices = [Index(value = ["eventoId"])]
)
data class Asistente(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val nombre: String,
    val correo: String,
    val eventoId: Int // Esta es la llave que lo une al evento
)