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
fun PantallaReporte(navController: NavController, viewModel: StockViewModel) {
    val valorTotal = viewModel.calcularValorTotalInventario()
    val productosEnCero = viewModel.contarProductosEnCero()

    Column(
        modifier = Modifier.fillMaxSize().padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(text = "Capital Invertido Total", fontSize = 22.sp)

        Spacer(modifier = Modifier.height(8.dp))

        Text(text = "$%.2f".format(valorTotal), fontSize = 36.sp)

        Spacer(modifier = Modifier.height(24.dp))

        Text(text = "Productos con stock en cero: $productosEnCero", fontSize = 18.sp)

        Spacer(modifier = Modifier.height(32.dp))

        Button(onClick = { navController.popBackStack() }) {
            Text("Volver al Catalogo")
        }
    }
}