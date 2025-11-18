package com.example.gymcrud.presentation.ui

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.gymcrud.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Activar la ActionBar / Toolbar
        setSupportActionBar(binding.toolbarMain)

        // Configurar clicks de las tarjetas
        binding.cardAgregarUsuario.setOnClickListener {
            startActivity(Intent(this, RegistroMiembroActivity::class.java))
        }

        binding.cardVerUsuarios.setOnClickListener {
            startActivity(Intent(this, VerUsuariosActivity::class.java))
        }

        binding.cardRegistrarAsistencia.setOnClickListener {
            startActivity(Intent(this, RegistrarAsistenciaActivity::class.java))
        }

        binding.cardVerAsistencias.setOnClickListener {
            startActivity(Intent(this, AsistenciaListaActivity::class.java))
        }
    }
}
