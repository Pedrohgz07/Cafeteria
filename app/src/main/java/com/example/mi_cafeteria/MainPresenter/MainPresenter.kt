package com.example.mi_cafeteria.MainPresenter

import com.example.mi_cafeteria.Contrato.MainContract
import com.example.mi_cafeteria.Modelo.CafeRepositorio
import com.example.mi_cafeteria.Modelo.VariedadCafe

class MainPresenter (
    private val view: MainContract.View,
    private val repositorio: CafeRepositorio
):MainContract.Presenter {
    private var listaCafes: List<VariedadCafe> = emptyList()
    private var cafeSeleccionadoId: Int? = null

    override fun onViewCreated() {
        listaCafes = repositorio.obtenerVariedadesDeCafe()
        val nombresCafes = listaCafes.map { it.nombre }
        view.cargarNombresCafes(nombresCafes)

        if (listaCafes.isNotEmpty()) {
            cafeSeleccionadoId = listaCafes[0].id
        }
    }

    override fun onCafeSeleccionado(posicion: Int) {
        if (posicion in listaCafes.indices) {
            cafeSeleccionadoId = listaCafes[posicion].id
        }
    }
    override fun onVerDetallesClick() {
        cafeSeleccionadoId?.let { id ->
            view.navegarADetalles(id)
        }
    }
}
