package com.jhoiner.jhoinerinventory.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.jhoiner.jhoinerinventory.ui.screens.EventoScreen
import com.jhoiner.jhoinerinventory.ui.screens.AsistenteScreen
import com.jhoiner.jhoinerinventory.ui.viewmodel.InventoryViewModel

@Composable
fun AppNavigation(viewModel: InventoryViewModel) {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = "eventos") {
        composable("eventos") {
            EventoScreen(
                viewModel = viewModel,
                onNavigateToAsistentes = { eventoId ->
                    navController.navigate("asistentes/$eventoId")
                }
            )
        }
        composable("asistentes/{eventoId}") { backStackEntry ->
            val eventoId = backStackEntry.arguments?.getString("eventoId")?.toIntOrNull() ?: 0
            AsistenteScreen(
                eventoId = eventoId,
                viewModel = viewModel,
                onBack = { navController.popBackStack() }
            )
        }
    }
}