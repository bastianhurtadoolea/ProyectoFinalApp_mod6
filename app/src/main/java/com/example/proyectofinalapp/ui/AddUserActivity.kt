package com.example.proyectofinalapp.ui

import android.os.Bundle
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import com.example.proyectofinalapp.databinding.ActivityAddUserBinding
import com.example.proyectofinalapp.model.UserEntity
import com.example.proyectofinalapp.viewmodel.UserViewModel

class AddUserActivity : AppCompatActivity() {

    private lateinit var binding: ActivityAddUserBinding
    // Traemos el ViewModel
    private val viewModel: UserViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityAddUserBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnSave.setOnClickListener {
            val name = binding.etNewName.text.toString()
            val email = binding.etNewEmail.text.toString()
            val phone = binding.etNewPhone.text.toString()

            if (name.isNotEmpty() && email.isNotEmpty() && phone.isNotEmpty()) {

                // Creamos el contacto con un ID aleatorio (para no chocar con los de internet)
                val newUser = UserEntity(
                    id = (100..1000).random(),
                    name = name,
                    email = email,
                    phone = phone
                )

                viewModel.insertUser(newUser)

                Toast.makeText(this, "¡Contacto $name guardado!", Toast.LENGTH_SHORT).show()
                finish() // Volvemos a la lista

            } else {
                Toast.makeText(this, "Por favor, llena todos los campos", Toast.LENGTH_SHORT).show()
            }
        }
    }
}