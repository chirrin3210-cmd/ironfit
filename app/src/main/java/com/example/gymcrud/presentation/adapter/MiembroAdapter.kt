package com.example.gymcrud.presentation.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.gymcrud.data.model.Miembro
import com.example.gymcrud.databinding.ItemMiembroBinding

class MiembroAdapter(
    private var lista: List<Miembro>,
    private val listener: Listener,
    private val showAsistenciaButton: Boolean = true
) : RecyclerView.Adapter<MiembroAdapter.VH>() {

    interface Listener {
        fun onEditar(miembro: Miembro)
        fun onEliminar(miembro: Miembro)
        fun onRegistrarAsistencia(miembro: Miembro)
    }

    inner class VH(private val b: ItemMiembroBinding) : RecyclerView.ViewHolder(b.root) {
        fun bind(m: Miembro) {
            b.tvNombre.text = m.nombre
            b.tvTelefono.text = m.telefono ?: "-"
            b.tvMembresia.text = m.membresia ?: "-"
            b.btnEditar.setOnClickListener { listener.onEditar(m) }
            b.btnEliminar.setOnClickListener { listener.onEliminar(m) }
            b.btnAsistencia.setOnClickListener { listener.onRegistrarAsistencia(m) }
            b.btnAsistencia.visibility = if (showAsistenciaButton) View.VISIBLE else View.GONE
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH {
        val inflater = LayoutInflater.from(parent.context)
        val b = ItemMiembroBinding.inflate(inflater, parent, false)
        return VH(b)
    }

    override fun getItemCount(): Int = lista.size

    override fun onBindViewHolder(holder: VH, position: Int) = holder.bind(lista[position])

    fun setData(newList: List<Miembro>) {
        lista = newList
        notifyDataSetChanged()
    }
}
