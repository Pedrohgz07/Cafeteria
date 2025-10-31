package com.example.mi_cafeteria.Presentador

import android.icu.text.DecimalFormat
import com.example.mi_cafeteria.Contrato.DetailContract
import com.example.mi_cafeteria.Modelo.CafeRepositorio
import com.example.mi_cafeteria.Modelo.VariedadCafe

class DetailPresenter (
    private val view: DetailContract.View,
    private val repositorio: CafeRepositorio

): DetailContract.Presenter {
    private var cafeActual: VariedadCafe? = null
    private val formatoDecimal = DecimalFormat("0.00")

    override fun onViewCreated(cafeId: Int) {
        cafeActual = repositorio.obtenerCafePorId(cafeId)
        cafeActual?.let { cafe ->
            view.mostrarDetallesCafe(cafe)
            view.mostrarTotal("$0.00")
            view.ocultarError()
        }
    }
    override fun onCantidadCambiada(cantidadTexto: String) {
        val cafe = cafeActual ?: return

        if (cantidadTexto.isEmpty()) {
            view.mostrarTotal("$0.00")
            view.ocultarError()
            view.mostrarTotalNormal()
            return
        }
        val cantidad = cantidadTexto.toIntOrNull()

        if (cantidad == null || cantidad < 0) {
            view.mostrarTotal("$0.00")
            view.ocultarError()
            view.mostrarTotalNormal()
            return
        }
        if (cantidad > cafe.stock) {
            view.mostrarError("Stock insuficiente. Máximo: ${cafe.stock}")
            view.mostrarTotal("$0.00")
            view.mostrarTotalEnRojo()
        } else {
            view.ocultarError()
            val total = cantidad * cafe.precio
            view.mostrarTotal("$${formatoDecimal.format(total)}")
            view.mostrarTotalNormal()
        }
    }
}

