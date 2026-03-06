package com.example.proyectofinalapp.ui

import android.os.Bundle
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.proyectofinalapp.adapter.UserAdapter
import com.example.proyectofinalapp.databinding.ActivityMainBinding
import com.example.proyectofinalapp.viewmodel.UserViewModel

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private val viewModel: UserViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // 1. Configurar la lista verde
        binding.rvUsers.layoutManager = LinearLayoutManager(this)

        // 2. Observar los datos de la API
        viewModel.allUsers.observe(this) { listaDeUsuarios ->
            val adapter = UserAdapter(listaDeUsuarios)
            binding.rvUsers.adapter = adapter
        }

        // 3. Botón para el formulario
        binding.fabAdd.setOnClickListener {
            val intent = android.content.Intent(this, AddUserActivity::class.java)
            startActivity(intent)
        }
    }
}