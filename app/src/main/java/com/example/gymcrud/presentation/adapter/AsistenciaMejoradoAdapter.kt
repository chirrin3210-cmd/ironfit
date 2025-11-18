package com.example.gymcrud.presentation.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import android.widget.GridLayout
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.gymcrud.R
import com.example.gymcrud.data.model.AsistenciaDetalle
import com.example.gymcrud.databinding.ItemAsistenciaMejoradoBinding
import java.time.LocalDate
import java.time.YearMonth

data class AsistenciaUsuario(
    val nombre: String,
    val asistencias: List<AsistenciaDetalle>
)

class AsistenciaMejoradoAdapter(
    private var usuarios: List<AsistenciaUsuario>
) : RecyclerView.Adapter<AsistenciaMejoradoAdapter.ViewHolder>() {

    fun setData(newUsuarios: List<AsistenciaUsuario>) {
        usuarios = newUsuarios
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemAsistenciaMejoradoBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.bind(usuarios[position])
    }

    override fun getItemCount(): Int = usuarios.size

    inner class ViewHolder(private val binding: ItemAsistenciaMejoradoBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(usuario: AsistenciaUsuario) {
            binding.tvNombre.text = usuario.nombre
            binding.tvAsistencias.text = usuario.asistencias.size.toString()

            // Generar calendario visual
            generarCalendario(usuario.asistencias)
        }

        private fun generarCalendario(asistencias: List<AsistenciaDetalle>) {
            val grid = binding.gridCalendario
            grid.removeAllViews()

            // Obtener el mes actual o del primer registro
            val fechasAsistencia = asistencias.map { it.fecha }.toSet()
            
            // Determinar rango de fechas
            val hoy = LocalDate.now()
            val mesActual = YearMonth.of(hoy.year, hoy.monthValue)
            
            // Obtener primer y último día del mes
            val primerDia = mesActual.atDay(1)
            val ultimoDia = mesActual.atEndOfMonth()
            
            // Calcular día de la semana del primer día (0=Lunes, 6=Domingo)
            val diaInicio = primerDia.dayOfWeek.value % 7
            
            // Agregar espacios en blanco para alinear
            for (i in 0 until diaInicio) {
                agregarCelda(grid, "", false, false)
            }
            
            // Agregar días del mes
            var fecha = primerDia
            while (fecha <= ultimoDia) {
                val diaStr = fecha.dayOfMonth.toString()
                val fechaFormato = fecha.toString() // YYYY-MM-DD
                val asistio = fechasAsistencia.contains(fechaFormato)
                val esFuturo = fecha > hoy
                
                agregarCelda(grid, diaStr, asistio, esFuturo)
                fecha = fecha.plusDays(1)
            }
        }

        private fun agregarCelda(grid: GridLayout, dia: String, asistio: Boolean, esFuturo: Boolean) {
            val celda = TextView(itemView.context).apply {
                text = dia
                textSize = 12f
                gravity = android.view.Gravity.CENTER
                setPadding(8, 8, 8, 8)
                
                // Establecer color de fondo según estado
                when {
                    dia.isEmpty() -> setBackgroundColor(android.graphics.Color.TRANSPARENT)
                    esFuturo -> setBackgroundResource(R.drawable.circle_gray)
                    asistio -> setBackgroundResource(R.drawable.circle_green)
                    else -> setBackgroundResource(R.drawable.circle_red)
                }
                
                // Color del texto
                setTextColor(android.graphics.Color.WHITE)
            }
            
            val params = GridLayout.LayoutParams().apply {
                width = 0
                height = GridLayout.LayoutParams.WRAP_CONTENT
                columnSpec = GridLayout.spec(GridLayout.UNDEFINED, 1f)
                setMargins(2, 2, 2, 2)
            }
            
            grid.addView(celda, params)
        }
    }
}