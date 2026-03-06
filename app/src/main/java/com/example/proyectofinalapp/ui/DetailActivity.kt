package com.example.proyectofinalapp.ui

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.proyectofinalapp.databinding.ActivityDetailBinding

class DetailActivity : AppCompatActivity() {

    private lateinit var binding: ActivityDetailBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Configuramos la vista (ViewBinding)
        binding = ActivityDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val nombre = intent.getStringExtra("EXTRA_NAME") ?: "Nombre no disponible"
        val correo = intent.getStringExtra("EXTRA_EMAIL") ?: "Correo no disponible"
        val telefono = intent.getStringExtra("EXTRA_PHONE") ?: "Teléfono no disponible"

        binding.tvDetailName.text = nombre
        binding.tvDetailEmail.text = correo
        binding.tvDetailPhone.text = telefono
    }
}