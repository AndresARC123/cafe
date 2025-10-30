package com.tuempresa.cafemvpapp.vista

import android.content.Intent
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.Spinner
import androidx.appcompat.app.AppCompatActivity
import com.tuempresa.cafemvpapp.R
import com.tuempresa.cafemvpapp.contrato.MainContrato
import com.tuempresa.cafemvpapp.presentador.MainPresenter

class MainActivity : AppCompatActivity(), MainContrato.Vista {

    private lateinit var spinner: Spinner
    private lateinit var btnDetalles: Button
    private lateinit var presentador: MainPresenter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        spinner = findViewById(R.id.spinnerCafes)
        btnDetalles = findViewById(R.id.btnVerDetalles)
        presentador = MainPresenter(this)

        presentador.cargarVariedades()

        spinner.setOnItemSelectedListener { _, _, position, _ ->
            presentador.onCafeSeleccionado(position)
        }

        btnDetalles.setOnClickListener {
            presentador.onVerDetalles()
        }
    }

    override fun mostrarVariedades(nombres: List<String>) {
        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, nombres)
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spinner.adapter = adapter
    }

    override fun navegarADetalle(idCafe: Int) {
        val intent = Intent(this, DetailActivity::class.java)
        intent.putExtra("idCafe", idCafe)
        startActivity(intent)
    }
}
