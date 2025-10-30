package com.tuempresa.cafemvpapp.contrato

interface MainContrato {
    interface Vista {
        fun mostrarVariedades(nombres: List<String>)
        fun navegarADetalle(idCafe: Int)
    }

    interface Presentador {
        fun cargarVariedades()
        fun onCafeSeleccionado(posicion: Int)
        fun onVerDetalles()
    }
}
