package com.example.gymcrud.presentation.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.gymcrud.data.model.Miembro
import com.example.gymcrud.databinding.ItemAsistenciaMiembroBinding

class AsistenciaMiembroAdapter(
    private var miembros: List<Miembro>,
    private val listener: Listener
) : RecyclerView.Adapter<AsistenciaMiembroAdapter.ViewHolder>() {

    interface Listener {
        fun onRegistrarAsistencia(miembro: Miembro)
    }

    fun setData(newMiembros: List<Miembro>) {
        miembros = newMiembros
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemAsistenciaMiembroBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.bind(miembros[position])
    }

    override fun getItemCount(): Int = miembros.size

    inner class ViewHolder(private val binding: ItemAsistenciaMiembroBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(miembro: Miembro) {
            binding.tvNombre.text = miembro.nombre
            binding.btnRegistrar.setOnClickListener {
                listener.onRegistrarAsistencia(miembro)
            }
        }
    }
}