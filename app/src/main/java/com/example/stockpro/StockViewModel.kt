package com.example.stockpro

import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel

class StockViewModel : ViewModel() {

    val productos = mutableStateListOf(
        Producto(1, "Tornillos 1/4", "Caja de 100 tornillos galvanizados", 0.05, 150),
        Producto(2, "Martillo", "Martillo de acero con mango de goma", 8.50, 12),
        Producto(3, "Cinta Metrica", "Cinta metrica retractil de 5 metros", 3.20, 4),
        Producto(4, "Guantes de Trabajo", "Par de guantes de cuero reforzado", 4.75, 3),
        Producto(5, "Taladro Electrico", "Taladro percutor 600W con maletin", 45.00, 8),
        Producto(6, "Casco de Seguridad", "Casco industrial color amarillo", 6.00, 2)
    )

    fun obtenerProducto(id: Int): Producto? {
        return productos.find { it.id == id }
    }

    fun actualizarStock(id: Int, nuevaCantidad: Int) {
        val index = productos.indexOfFirst { it.id == id }
        if (index != -1) {
            productos[index] = productos[index].copy(stockActual = nuevaCantidad)
        }
    }

    fun calcularValorTotalInventario(): Double {
        var total = 0.0
        for (producto in productos) {
            total += producto.precio * producto.stockActual
        }
        return total
    }

    fun obtenerProductosEnRiesgo(): List<Producto> {
        return productos.filter { it.stockActual < 5 }
    }

    fun contarProductosEnCero(): Int {
        var contador = 0
        for (producto in productos) {
            if (producto.stockActual == 0) {
                contador++
            }
        }
        return contador
    }
}