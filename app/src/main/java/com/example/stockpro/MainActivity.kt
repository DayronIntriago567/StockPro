package com.example.stockpro

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    StockProApp()
                }
            }
        }
    }
}

@Composable
fun StockProApp() {
    val navController = rememberNavController()
    val viewModel: StockViewModel = viewModel()

    NavHost(navController = navController, startDestination = "ingreso") {

        composable("ingreso") {
            PantallaIngreso(navController = navController)
        }

        composable(
            route = "inventario/{nombreOperario}",
            arguments = listOf(navArgument("nombreOperario") { type = NavType.StringType })
        ) { backStackEntry ->
            val nombre = backStackEntry.arguments?.getString("nombreOperario") ?: ""
            PantallaInventario(navController = navController, viewModel = viewModel, nombreOperario = nombre)
        }

        composable(
            route = "edicion/{productoId}",
            arguments = listOf(navArgument("productoId") { type = NavType.IntType })
        ) { backStackEntry ->
            val id = backStackEntry.arguments?.getInt("productoId") ?: 0
            PantallaEdicion(navController = navController, viewModel = viewModel, productoId = id)
        }

        composable("reporte") {
            PantallaReporte(navController = navController, viewModel = viewModel)
        }
    }
}