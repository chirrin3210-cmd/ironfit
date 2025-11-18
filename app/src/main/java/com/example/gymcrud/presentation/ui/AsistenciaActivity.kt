package com.example.gymcrud.presentation.ui

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.gymcrud.data.model.Asistencia
import com.example.gymcrud.data.model.AsistenciaDetalle
import com.example.gymcrud.data.repository.GymRepository
import com.example.gymcrud.databinding.ActivityAsistenciaBinding
import java.text.SimpleDateFormat
import java.util.*

class AsistenciaActivity : AppCompatActivity() {

    private lateinit var binding: ActivityAsistenciaBinding
    private lateinit var repo: GymRepository
    private var idMiembro: Long = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityAsistenciaBinding.inflate(layoutInflater)
        setContentView(binding.root)

        repo = GymRepository(this)
        idMiembro = intent.getLongExtra("idMiembro", 0)
        val nombre = intent.getStringExtra("nombre") ?: ""
        binding.tvMiembroNombre.text = nombre

        binding.recyclerAsistencias.layoutManager = LinearLayoutManager(this)

        binding.btnVolver.setOnClickListener {
            finish()  // Cierra esta activity y vuelve al MainActivity
        }


        binding.btnRegistrarAsistencia.setOnClickListener {
            val fecha = SimpleDateFormat("yyyy-MM-dd HH:mm", Locale.getDefault()).format(Date())
            val a = Asistencia(idMiembro = idMiembro, fecha = fecha)
            repo.registrarAsistencia(a)
            loadAsistencias()
        }

        loadAsistencias()
    }

    private fun loadAsistencias() {
        val lista = repo.obtenerAsistenciasPorMiembro(idMiembro)
        binding.recyclerAsistencias.adapter = object : androidx.recyclerview.widget.RecyclerView.Adapter<AsistenciaVH>() {
            override fun onCreateViewHolder(parent: android.view.ViewGroup, viewType: Int): AsistenciaVH {
                val v = android.view.LayoutInflater.from(parent.context).inflate(android.R.layout.simple_list_item_2, parent, false)
                return AsistenciaVH(v)
            }
            override fun onBindViewHolder(holder: AsistenciaVH, position: Int) {
                holder.bind(lista[position])
            }
            override fun getItemCount(): Int = lista.size
        }
    }

    class AsistenciaVH(itemView: android.view.View) : androidx.recyclerview.widget.RecyclerView.ViewHolder(itemView) {
        private val t1: android.widget.TextView = itemView.findViewById(android.R.id.text1)
        private val t2: android.widget.TextView = itemView.findViewById(android.R.id.text2)
        fun bind(a: Asistencia) {
            t1.text = a.fecha
            t2.text = "ID asistencia: ${a.id}"
        }
    }
}
