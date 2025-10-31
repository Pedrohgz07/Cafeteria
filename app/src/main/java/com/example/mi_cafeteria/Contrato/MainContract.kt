package com.example.mi_cafeteria.Contrato

interface MainContract {
    interface View {
        fun cargarNombresCafes(nombres: List<String>)
        fun navegarADetalles(cafeId: Int)
    }

    interface Presenter {
        fun onViewCreated()
        fun onCafeSeleccionado(posicion: Int)
        fun onVerDetallesClick()
    }
}