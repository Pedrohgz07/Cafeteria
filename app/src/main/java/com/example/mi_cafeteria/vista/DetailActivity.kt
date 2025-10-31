package com.example.mi_cafeteria.vista

import android.graphics.Color
import android.os.Bundle
import android.text.Editable
import android.view.View
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.example.mi_cafeteria.Contrato.DetailContract
import com.example.mi_cafeteria.MainPresenter.DetailPresenter
import com.example.mi_cafeteria.R
import com.example.mi_cafeteria.Modelo.CafeRepositorio
import com.example.mi_cafeteria.Modelo.VariedadCafe
import android.text.TextWatcher

class DetailActivity: AppCompatActivity(), DetailContract.View {
    companion object {
        const val EXTRA_CAFE_ID = "extra_cafe_id"
    }
    private lateinit var presenter: DetailContract.Presenter
    private lateinit var tvNombre: TextView
    private lateinit var tvDescripcion: TextView
    private lateinit var tvPrecio: TextView
    private lateinit var tvStock: TextView
    private lateinit var etCantidad: EditText
    private lateinit var tvTotal: TextView
    private lateinit var tvError: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detail)

        tvNombre = findViewById(R.id.tvNombre)
        tvDescripcion = findViewById(R.id.tvDescripcion)
        tvPrecio = findViewById(R.id.tvPrecio)
        tvStock = findViewById(R.id.tvStock)
        etCantidad = findViewById(R.id.etCantidad)
        tvTotal = findViewById(R.id.tvTotal)
        tvError = findViewById(R.id.tvError)

        val repositorio = CafeRepositorio()
        presenter = DetailPresenter(this, repositorio)

        etCantidad.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}

            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                presenter.onCantidadCambiada(s.toString())
            }

            override fun afterTextChanged(s: Editable?) {}
        })

        val cafeId = intent.getIntExtra(EXTRA_CAFE_ID, -1)
        if (cafeId != -1) {
            presenter.onViewCreated(cafeId)
        }
    }

        override fun mostrarDetallesCafe(cafe: VariedadCafe) {
            tvNombre.text = cafe.nombre
            tvDescripcion.text = cafe.descripcion
            tvPrecio.text = "Precio: $${String.format("%.2f", cafe.precio)}"
            tvStock.text = "Stock disponible: ${cafe.stock} unidades"
        }

        override fun mostrarTotal(total: String) {
            tvTotal.text = "Total a Pagar: $total"
        }

        override fun mostrarError(mensaje: String) {
            tvError.text = mensaje
            tvError.visibility = View.VISIBLE
        }

        override fun ocultarError() {
            tvError.visibility = View.GONE
        }

        override fun mostrarTotalEnRojo() {
            tvTotal.setTextColor(Color.RED)
        }

        override fun mostrarTotalNormal() {
            tvTotal.setTextColor(Color.BLACK)
        }
}
