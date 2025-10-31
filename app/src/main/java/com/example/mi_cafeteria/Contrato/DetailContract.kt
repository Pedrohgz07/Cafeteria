package com.example.mi_cafeteria.Contrato

import com.example.mi_cafeteria.Modelo.VariedadCafe

interface DetailContract {
    interface View {
        fun mostrarDetallesCafe(cafe: VariedadCafe)
        fun mostrarTotal(total: String)
        fun mostrarError(mensaje: String)
        fun ocultarError()
        fun mostrarTotalEnRojo()
        fun mostrarTotalNormal()
    }

    interface Presenter {
        fun onViewCreated(cafeId: Int)
        fun onCantidadCambiada(cantidadTexto: String)
    }
}