package com.tuempresa.cafemvpapp.vista

import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.tuempresa.cafemvpapp.R
import com.tuempresa.cafemvpapp.contrato.DetailContrato
import com.tuempresa.cafemvpapp.modelo.VariedadCafe
import com.tuempresa.cafemvpapp.presentador.DetailPresenter

class DetailActivity : AppCompatActivity(), DetailContrato.Vista {

    private lateinit var tvNombre: TextView
    private lateinit var tvDescripcion: TextView
    private lateinit var tvPrecio: TextView
    private lateinit var tvStock: TextView
    private lateinit var tvTotal: TextView
    private lateinit var tvError: TextView
    private lateinit var etCantidad: EditText
    private lateinit var presentador: DetailPresenter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detail)

        tvNombre = findViewById(R.id.tvNombre)
        tvDescripcion = findViewById(R.id.tvDescripcion)
        tvPrecio = findViewById(R.id.tvPrecio)
        tvStock = findViewById(R.id.tvStock)
        tvTotal = findViewById(R.id.tvTotal)
        tvError = findViewById(R.id.tvError)
        etCantidad = findViewById(R.id.etCantidad)
        presentador = DetailPresenter(this)

        val idCafe = intent.getIntExtra("idCafe", -1)
        if (idCafe != -1) {
            presentador.cargarDetalles(idCafe)
        }

        etCantidad.addTextChangedListener(object : TextWatcher {
            override fun afterTextChanged(s: Editable?) {
                val cantidad = s.toString().toIntOrNull() ?: 0
                presentador.actualizarCantidad(cantidad)
            }
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
        })
    }

    override fun mostrarDetalles(cafe: VariedadCafe) {
        tvNombre.text = cafe.nombre
        tvDescripcion.text = cafe.descripcion
        tvPrecio.text = "Precio: $${cafe.precio}"
        tvStock.text = "Stock: ${cafe.stock}"
    }

    override fun mostrarError(mensaje: String) {
        tvError.text = mensaje
        tvError.visibility = TextView.VISIBLE
    }

    override fun ocultarError() {
        tvError.visibility = TextView.GONE
    }

    override fun mostrarTotal(total: String) {
        tvTotal.text = "Total a pagar: $total"
    }
}
