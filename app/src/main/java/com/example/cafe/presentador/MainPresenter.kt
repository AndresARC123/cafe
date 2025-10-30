package com.tuempresa.cafemvpapp.presentador

import com.tuempresa.cafemvpapp.contrato.MainContrato
import com.tuempresa.cafemvpapp.modelo.CafeRepositorio

class MainPresenter(private val vista: MainContrato.Vista) : MainContrato.Presentador {

    private val repositorio = CafeRepositorio()
    private var listaCafes = listOf<com.tuempresa.cafemvpapp.modelo.VariedadCafe>()
    private var cafeSeleccionadoId: Int? = null

    override fun cargarVariedades() {
        listaCafes = repositorio.obtenerVariedadesDeCafe()
        val nombres = listaCafes.map { it.nombre }
        vista.mostrarVariedades(nombres)
    }

    override fun onCafeSeleccionado(posicion: Int) {
        cafeSeleccionadoId = listaCafes[posicion].id
    }

    override fun onVerDetalles() {
        cafeSeleccionadoId?.let {
            vista.navegarADetalle(it)
        }
    }
}
