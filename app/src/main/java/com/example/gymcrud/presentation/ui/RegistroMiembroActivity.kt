package com.example.gymcrud.presentation.ui

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.gymcrud.data.model.Miembro
import com.example.gymcrud.data.repository.GymRepository
import com.example.gymcrud.databinding.ActivityRegistroMiembroBinding
import java.text.SimpleDateFormat
import java.util.*

class RegistroMiembroActivity : AppCompatActivity() {

    private lateinit var binding: ActivityRegistroMiembroBinding
    private lateinit var repo: GymRepository
    private var editingId: Long = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityRegistroMiembroBinding.inflate(layoutInflater)
        setContentView(binding.root)

        repo = GymRepository(this)

        // Si se envía para editar
        editingId = intent.getLongExtra("id", 0)
        if (editingId != 0L) {
            binding.etNombre.setText(intent.getStringExtra("nombre"))
            binding.etTelefono.setText(intent.getStringExtra("telefono"))
            binding.etMembresia.setText(intent.getStringExtra("membresia"))
            binding.btnGuardar.text = "Actualizar"
        }

        binding.btnGuardar.setOnClickListener {
            val nombre = binding.etNombre.text.toString().trim()
            if (nombre.isEmpty()) {
                binding.etNombre.error = "Nombre requerido"
                return@setOnClickListener
            }
            val telefono = binding.etTelefono.text.toString().trim()
            val membresia = binding.etMembresia.text.toString().trim()
            val fecha = SimpleDateFormat("yyyy-MM-dd HH:mm", Locale.getDefault()).format(Date())

            if (editingId == 0L) {
                val m = Miembro(nombre = nombre, telefono = telefono, membresia = membresia, fechaRegistro = fecha)
                repo.insertarMiembro(m)
            } else {
                val m = Miembro(id = editingId, nombre = nombre, telefono = telefono, membresia = membresia, fechaRegistro = fecha)
                repo.actualizarMiembro(m)
            }
            finish()
        }

        binding.btnCancelar.setOnClickListener { finish() }
    }
}
