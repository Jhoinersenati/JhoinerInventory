package com.jhoiner.jhoinerinventory.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import com.jhoiner.jhoinerinventory.data.model.Asistente
import com.jhoiner.jhoinerinventory.data.model.Evento

@Database(entities = [Evento::class, Asistente::class], version = 1, exportSchema = false)
abstract class AppDatabase : RoomDatabase() {
    abstract fun inventoryDao(): InventoryDao
}