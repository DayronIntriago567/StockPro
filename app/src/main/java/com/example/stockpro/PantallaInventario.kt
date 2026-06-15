package com.example.stockpro

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController

@Composable
fun PantallaInventario(navController: NavController, viewModel: StockViewModel, nombreOperario: String) {
    var mostrarRiesgo by remember { mutableStateOf(false) }

    val listaMostrar = if (mostrarRiesgo) {
        viewModel.obtenerProductosEnRiesgo()
    } else {
        viewModel.productos
    }

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {

        Text(text = "Operario: $nombreOperario", fontSize = 18.sp)

        Spacer(modifier = Modifier.height(8.dp))

        Row {
            Button(onClick = { mostrarRiesgo = false }) {
                Text("Ver Todo")
            }
            Spacer(modifier = Modifier.width(8.dp))
            Button(onClick = { mostrarRiesgo = true }) {
                Text("Stock Critico")
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        LazyColumn(modifier = Modifier.weight(1f)) {
            items(listaMostrar) { producto ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 4.dp)
                        .clickable {
                            navController.navigate("edicion/${producto.id}")
                        }
                ) {
                    Column(modifier = Modifier.padding(12.dp)) {
                        Text(text = producto.nombre, fontSize = 16.sp)
                        Text(text = "Precio: $${producto.precio}")
                        Text(
                            text = "Stock: ${producto.stockActual}",
                            color = if (producto.stockActual < 5) Color.Red else Color.Black
                        )
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        Button(
            onClick = { navController.navigate("reporte") },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Ver Reporte Financiero")
        }
    }
}