package com.example.mi_cafeteria.vista

import android.content.Intent
import android.os.Bundle
import android.widget.AdapterView
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.Spinner
import androidx.appcompat.app.AppCompatActivity
import com.example.mi_cafeteria.Contrato.MainContract
import com.example.mi_cafeteria.MainPresenter.MainPresenter
import com.example.mi_cafeteria.R
import com.example.mi_cafeteria.Modelo.CafeRepositorio


class MainActivity: AppCompatActivity(), MainContract.View {

    private lateinit var presenter: MainContract.Presenter
    private lateinit var spinnerCafes: Spinner
    private lateinit var btnVerDetalles: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val repositorio = CafeRepositorio()
        presenter = MainPresenter(this, repositorio)

        spinnerCafes.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(
                parent: AdapterView<*>?,
                view: MainContract.View?,  // <- Cambio aquí: View? en lugar de MainContract.View?
                position: Int,
                id: Long
            ) {
                presenter.onCafeSeleccionado(position)
            }

            override fun onNothingSelected(parent: AdapterView<*>?) {}
        }
        btnVerDetalles.setOnClickListener {
            presenter.onVerDetallesClick()
        }

        presenter.onViewCreated()

    }

    override fun cargarNombresCafes(nombres: List<String>) {
        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, nombres)
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spinnerCafes.adapter = adapter
    }

    override fun navegarADetalles(cafeId: Int) {
        val intent = Intent(this, DetailActivity::class.java)
        intent.putExtra(DetailActivity.EXTRA_CAFE_ID, cafeId)
        startActivity(intent)
    }
}
