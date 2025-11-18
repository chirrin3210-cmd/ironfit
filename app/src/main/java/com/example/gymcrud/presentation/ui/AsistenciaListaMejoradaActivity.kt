package com.example.gymcrud.presentation.ui

import android.app.DatePickerDialog
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.widget.Button
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.RadioGroup
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.gymcrud.R
import com.example.gymcrud.data.db.DatabaseHelper
import com.example.gymcrud.presentation.adapter.AsistenciaMejoradoAdapter
import com.example.gymcrud.presentation.adapter.AsistenciaUsuario
import com.google.android.material.appbar.MaterialToolbar
import java.util.Calendar

class AsistenciaListaMejoradaActivity : AppCompatActivity() {

    private lateinit var db: DatabaseHelper
    private lateinit var adapter: AsistenciaMejoradoAdapter
    private lateinit var etBuscar: EditText
    private lateinit var rgFiltros: RadioGroup
    private lateinit var layoutRango: LinearLayout
    private lateinit var btnDesde: Button
    private lateinit var btnHasta: Button
    private lateinit var tvEmpty: TextView

    private var filtro = "mes"
    private var fechaDesde: String? = null
    private var fechaHasta: String? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_asistencia_lista_mejorada)

        // TOOLBAR
        val toolbar = findViewById<MaterialToolbar>(R.id.toolbarAsistenciaLista)
        setSupportActionBar(toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        toolbar.setNavigationOnClickListener { finish() }

        db = DatabaseHelper(this)
        adapter = AsistenciaMejoradoAdapter(emptyList())

        val recycler = findViewById<RecyclerView>(R.id.recyclerAsistencias)
        recycler.layoutManager = LinearLayoutManager(this)
        recycler.adapter = adapter

        etBuscar = findViewById(R.id.etBuscar)
        rgFiltros = findViewById(R.id.rgFiltros)
        layoutRango = findViewById(R.id.layoutRango)
        btnDesde = findViewById(R.id.btnDesde)
        btnHasta = findViewById(R.id.btnHasta)
        tvEmpty = findViewById(R.id.tvEmpty)

        // CAMBIO DE FILTRO
        rgFiltros.setOnCheckedChangeListener { _, id ->
            layoutRango.visibility = if (id == R.id.rbRango) LinearLayout.VISIBLE else LinearLayout.GONE

            filtro = when (id) {
                R.id.rbHoy -> "hoy"
                R.id.rbSemana -> "semana"
                R.id.rbMes -> "mes"
                R.id.rbRango -> "rango"
                else -> "mes"
            }

            cargar()
        }

        // BUSCAR
        etBuscar.addTextChangedListener(object : TextWatcher {
            override fun afterTextChanged(s: Editable?) { cargar() }
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
        })

        // FECHAS
        btnDesde.setOnClickListener { elegirFecha(true) }
        btnHasta.setOnClickListener { elegirFecha(false) }

        // Cargar con filtro "Mes" por defecto
        cargar()
    }

    private fun elegirFecha(esDesde: Boolean) {
        val c = Calendar.getInstance()
        DatePickerDialog(this, { _, y, m, d ->
            val f = String.format("%04d-%02d-%02d", y, m + 1, d)
            if (esDesde) fechaDesde = f else fechaHasta = f
            cargar()
        }, c.get(Calendar.YEAR), c.get(Calendar.MONTH), c.get(Calendar.DAY_OF_MONTH)).show()
    }

    private fun cargar() {
        val buscar = etBuscar.text.toString()
        val asistencias = db.obtenerAsistencias(filtro, buscar, fechaDesde, fechaHasta)

        // Agrupar por usuario
        val usuariosMap = asistencias.groupBy { it.nombre }
        val usuariosList = usuariosMap.map { (nombre, asistencias) ->
            AsistenciaUsuario(nombre, asistencias)
        }.sortedBy { it.nombre }

        adapter.setData(usuariosList)
        tvEmpty.visibility = if (usuariosList.isEmpty()) android.view.View.VISIBLE else android.view.View.GONE
    }
}