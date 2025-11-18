package com.example.gymcrud.presentation.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.gymcrud.databinding.ItemAsistenciaBinding
import com.example.gymcrud.data.model.AsistenciaDetalle

class AsistenciaAdapter: RecyclerView.Adapter<AsistenciaAdapter.VH>() {

    private var lista = emptyList<AsistenciaDetalle>()

    class VH(val binding: ItemAsistenciaBinding): RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH {
        val binding = ItemAsistenciaBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return VH(binding)
    }

    override fun getItemCount() = lista.size

    override fun onBindViewHolder(holder: VH, position: Int) {
        val item = lista[position]
        holder.binding.tvNombre.text = item.nombre
        holder.binding.tvFecha.text = item.fecha
        holder.binding.tvHora.text = item.hora
    }

    fun actualizar(nueva: List<AsistenciaDetalle>) {
        lista = nueva
        notifyDataSetChanged()
    }
}
