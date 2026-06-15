package com.example.stockpro

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController

@Composable
fun PantallaEdicion(navController: NavController, viewModel: StockViewModel, productoId: Int) {
    val producto = viewModel.obtenerProducto(productoId)

    if (producto == null) {
        Text("Producto no encontrado")
        return
    }

    Column(
        modifier = Modifier.fillMaxSize().padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(text = producto.nombre, fontSize = 28.sp)
        Spacer(modifier = Modifier.height(8.dp))
        Text(text = producto.descripcion, fontSize = 16.sp)

        Spacer(modifier = Modifier.height(24.dp))

        Text(text = "Stock actual: ${producto.stockActual}", fontSize = 32.sp)

        Spacer(modifier = Modifier.height(24.dp))

        Row {
            Button(
                onClick = {
                    viewModel.actualizarStock(producto.id, producto.stockActual - 1)
                },
                enabled = producto.stockActual > 0
            ) {
                Text("Restar (-1)")
            }

            Spacer(modifier = Modifier.width(16.dp))

            Button(
                onClick = {
                    viewModel.actualizarStock(producto.id, producto.stockActual + 1)
                }
            ) {
                Text("Sumar (+1)")
            }
        }

        Spacer(modifier = Modifier.height(32.dp))

        Button(onClick = { navController.popBackStack() }) {
            Text("Guardar y Volver")
        }
    }
}