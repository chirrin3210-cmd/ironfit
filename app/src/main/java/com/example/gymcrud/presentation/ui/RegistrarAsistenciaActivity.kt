package com.example.gymcrud.presentation.ui

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.gymcrud.data.model.Miembro
import com.example.gymcrud.data.repository.GymRepository
import com.example.gymcrud.databinding.ActivityRegistrarAsistenciaBinding
import com.example.gymcrud.presentation.adapter.AsistenciaMiembroAdapter

class RegistrarAsistenciaActivity : AppCompatActivity(), AsistenciaMiembroAdapter.Listener {

    private lateinit var binding: ActivityRegistrarAsistenciaBinding
    private lateinit var repo: GymRepository
    private lateinit var adapter: AsistenciaMiembroAdapter
    private var allMiembros: List<Miembro> = emptyList()
    private var isAscending = true // true = A-Z, false = Z-A

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityRegistrarAsistenciaBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Activar la ActionBar / Toolbar
        setSupportActionBar(binding.toolbarRegistrarAsistencia)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        repo = GymRepository(this)
        adapter = AsistenciaMiembroAdapter(emptyList(), this)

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

        // Botones de ordenamiento
        binding.btnOrdenarAZ.setOnClickListener {
            isAscending = true
            updateButtonStates()
            sortAndDisplay()
        }

        binding.btnOrdenarZA.setOnClickListener {
            isAscending = false
            updateButtonStates()
            sortAndDisplay()
        }

        loadData()
    }

    private fun loadData() {
        allMiembros = repo.obtenerMiembros().sortedBy { it.nombre }
        sortAndDisplay()
    }

    private fun sortAndDisplay() {
        val sorted = if (isAscending) {
            allMiembros.sortedBy { it.nombre }
        } else {
            allMiembros.sortedByDescending { it.nombre }
        }
        adapter.setData(sorted)
        updateEmptyView(sorted)
    }

    private fun filterMiembros(query: String) {
        val filtered = if (query.isEmpty()) {
            allMiembros
        } else {
            allMiembros.filter { it.nombre.contains(query, ignoreCase = true) }
        }
        
        val sorted = if (isAscending) {
            filtered.sortedBy { it.nombre }
        } else {
            filtered.sortedByDescending { it.nombre }
        }
        
        adapter.setData(sorted)
        updateEmptyView(sorted)
    }

    private fun updateButtonStates() {
        if (isAscending) {
            binding.btnOrdenarAZ.setBackgroundColor(resources.getColor(com.example.gymcrud.R.color.red_primary, null))
            binding.btnOrdenarZA.setBackgroundColor(resources.getColor(com.example.gymcrud.R.color.gray, null))
        } else {
            binding.btnOrdenarAZ.setBackgroundColor(resources.getColor(com.example.gymcrud.R.color.gray, null))
            binding.btnOrdenarZA.setBackgroundColor(resources.getColor(com.example.gymcrud.R.color.red_primary, null))
        }
    }

    private fun updateEmptyView(list: List<Miembro>) {
        binding.tvEmpty.visibility = if (list.isEmpty()) android.view.View.VISIBLE else android.view.View.GONE
    }

    override fun onRegistrarAsistencia(miembro: Miembro) {
        val intent = Intent(this, AsistenciaActivity::class.java)
        intent.putExtra("idMiembro", miembro.id)
        intent.putExtra("nombre", miembro.nombre)
        startActivity(intent)
    }

    override fun onSupportNavigateUp(): Boolean {
        onBackPressed()
        return true
    }
}