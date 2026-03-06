package com.example.proyectofinalapp.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.viewModelScope
import com.example.proyectofinalapp.data.AppDatabase
import com.example.proyectofinalapp.data.RetrofitClient
import com.example.proyectofinalapp.data.UserRepository
import com.example.proyectofinalapp.model.UserEntity
import kotlinx.coroutines.launch

class UserViewModel(application: Application) : AndroidViewModel(application) {

    private val repository: UserRepository
    val allUsers: LiveData<List<UserEntity>>

    init {
        // Conectamos las piezas
        val userDao = AppDatabase.getDatabase(application).userDao()
        val apiService = RetrofitClient.apiService
        repository = UserRepository(userDao, apiService)

        // 1. Apuntamos a la base de datos local
        allUsers = repository.allUsers

        // 2. Pedimos a internet que actualice la base de datos en segundo plano
        viewModelScope.launch {
            repository.refreshUsersFromApi()
        }
    }

    fun insertUser(user: UserEntity) {
        viewModelScope.launch {
            repository.insertUser(user)
        }
    }
}