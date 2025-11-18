package com.example.gymcrud.presentation.ui

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.gymcrud.data.model.Miembro
import com.example.gymcrud.data.repository.GymRepository
import com.example.gymcrud.databinding.ActivityVerUsuariosBinding
import com.example.gymcrud.presentation.adapter.MiembroAdapter

class VerUsuariosActivity : AppCompatActivity(), MiembroAdapter.Listener {

    private lateinit var binding: ActivityVerUsuariosBinding
    private lateinit var repo: GymRepository
    private lateinit var adapter: MiembroAdapter
    private var allMiembros: List<Miembro> = emptyList()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityVerUsuariosBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Activar la ActionBar / Toolbar
        setSupportActionBar(binding.toolbarVerUsuarios)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        repo = GymRepository(this)
        adapter = MiembroAdapter(emptyList(), this, showAsistenciaButton = false)

        binding.recyclerMiembros.layoutManager = LinearLayoutManager(this)
        binding.recyclerMiembros.adapter = adapter

        binding.searchView.setOnQueryTextListener(object : android.widget.SearchView.OnQueryTextListener {
            override fun onQueryTextSubmit(query: String?): Boolean {
                filterMiembros(query ?: "")
                return true
            }

            override fun onQueryTextChange(newText: String?): Boolean {
                filterMiembros(newText ?: "")
                return true
            }
        })

        loadData()
    }

    override fun onResume() {
        super.onResume()
        loadData()
    }

    private fun loadData() {
        allMiembros = repo.obtenerMiembros()
        adapter.setData(allMiembros)
        updateEmptyView(allMiembros)
    }

    private fun filterMiembros(query: String) {
        val filtered = if (query.isEmpty()) {
            allMiembros
        } else {
            allMiembros.filter { it.nombre.contains(query, ignoreCase = true) }
        }
        adapter.setData(filtered)
        updateEmptyView(filtered)
    }

    private fun updateEmptyView(list: List<Miembro>) {
        binding.tvEmpty.visibility = if (list.isEmpty()) android.view.View.VISIBLE else android.view.View.GONE
    }

    override fun onEditar(miembro: Miembro) {
        val intent = Intent(this, RegistroMiembroActivity::class.java)
        intent.putExtra("id", miembro.id)
        intent.putExtra("nombre", miembro.nombre)
        intent.putExtra("telefono", miembro.telefono)
        intent.putExtra("membresia", miembro.membresia)
        startActivity(intent)
    }

    override fun onEliminar(miembro: Miembro) {
        repo.eliminarMiembro(miembro.id)
        loadData()
    }

    override fun onRegistrarAsistencia(miembro: Miembro) {
        // No hacer nada aquí, ya que esta actividad es solo para ver usuarios
    }

    override fun onSupportNavigateUp(): Boolean {
        onBackPressed()
        return true
    }
}