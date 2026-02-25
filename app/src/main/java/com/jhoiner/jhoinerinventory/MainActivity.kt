package com.jhoiner.jhoinerinventory

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import androidx.room.Room
import com.jhoiner.jhoinerinventory.data.local.AppDatabase
import com.jhoiner.jhoinerinventory.ui.navigation.AppNavigation
import com.jhoiner.jhoinerinventory.ui.theme.JhoinerInventoryTheme
import com.jhoiner.jhoinerinventory.ui.viewmodel.InventoryViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Inicializamos la base de datos de Room
        val db = Room.databaseBuilder(
            applicationContext,
            AppDatabase::class.java,
            "jhoiner_inventory_db"
        ).fallbackToDestructiveMigration()
            .build()

        val dao = db.inventoryDao()

        // Usamos el delegado viewModels con la Factory para la gestión correcta del ViewModel
        val viewModel: InventoryViewModel by viewModels { InventoryViewModel.Factory(dao) }

        enableEdgeToEdge()

        setContent {
            JhoinerInventoryTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    AppNavigation(viewModel = viewModel)
                }
            }
        }
    }
}
