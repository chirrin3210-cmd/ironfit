package com.example.gymcrud.presentation.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.gymcrud.databinding.ItemUsuarioAsistenciaSimpleBinding

data class UsuarioAsistenciaSimple(
    val nombre: String,
    val totalAsistencias: Int
)

class UsuarioAsistenciaSimpleAdapter(
    private var usuarios: List<UsuarioAsistenciaSimple>,
    private val listener: Listener
) : RecyclerView.Adapter<UsuarioAsistenciaSimpleAdapter.ViewHolder>() {

    interface Listener {
        fun onUsuarioClick(nombre: String)
    }

    fun setData(newUsuarios: List<UsuarioAsistenciaSimple>) {
        usuarios = newUsuarios
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemUsuarioAsistenciaSimpleBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.bind(usuarios[position])
    }

    override fun getItemCount(): Int = usuarios.size

    inner class ViewHolder(private val binding: ItemUsuarioAsistenciaSimpleBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(usuario: UsuarioAsistenciaSimple) {
            binding.tvNombre.text = usuario.nombre
            binding.tvAsistenciasResumen.text = "${usuario.totalAsistencias} asistencias este mes"
            
            binding.root.setOnClickListener {
                listener.onUsuarioClick(usuario.nombre)
            }
        }
    }
}