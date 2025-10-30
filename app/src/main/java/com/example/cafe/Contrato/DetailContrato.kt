package com.tuempresa.cafemvpapp.contrato

import com.tuempresa.cafemvpapp.modelo.VariedadCafe

interface DetailContrato {
    interface Vista {
        fun mostrarDetalles(cafe: VariedadCafe)
        fun mostrarError(mensaje: String)
        fun ocultarError()
        fun mostrarTotal(total: String)
    }

    interface Presentador {
        fun cargarDetalles(idCafe: Int)
        fun actualizarCantidad(cantidad: Int)
    }
}
