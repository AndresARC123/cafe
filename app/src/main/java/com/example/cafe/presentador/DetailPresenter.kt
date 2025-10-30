package com.tuempresa.cafemvpapp.presentador

import com.tuempresa.cafemvpapp.contrato.DetailContrato
import com.tuempresa.cafemvpapp.modelo.CafeRepositorio

class DetailPresenter(private val vista: DetailContrato.Vista) : DetailContrato.Presentador {

    private val repositorio = CafeRepositorio()
    private var cafe: com.tuempresa.cafemvpapp.modelo.VariedadCafe? = null

    override fun cargarDetalles(idCafe: Int) {
        cafe = repositorio.obtenerCafePorId(idCafe)
        cafe?.let {
            vista.mostrarDetalles(it)
        }
    }

    override fun actualizarCantidad(cantidad: Int) {
        cafe?.let {
            if (cantidad > it.stock) {
                vista.mostrarError("Stock insuficiente. Máximo: ${it.stock}")
                vista.mostrarTotal("$0.00")
            } else {
                vista.ocultarError()
                val total = cantidad * it.precio
                vista.mostrarTotal("$${"%.2f".format(total)}")
            }
        }
    }
}
