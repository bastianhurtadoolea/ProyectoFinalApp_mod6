package com.example.proyectofinalapp.data

import androidx.lifecycle.LiveData
import com.example.proyectofinalapp.model.UserEntity
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class UserRepository(private val userDao: UserDao, private val apiService: ApiService) {

    val allUsers: LiveData<List<UserEntity>> = userDao.getAllUsers()

    // Función para descargar de internet y meter a la BD
    suspend fun refreshUsersFromApi() {
        withContext(Dispatchers.IO) {
            try {
                val response = apiService.getUsers()
                if (response.isSuccessful) {
                    response.body()?.let { usersFromApi ->
                        userDao.insertAll(usersFromApi) // Guarda los de internet
                    }
                }
            } catch (e: Exception) {
                // Si falla el internet, no pasa nada, se muestran los que ya están guardados
            }
        }
    }

    // Función para guardar tu contacto nuevo
    suspend fun insertUser(user: UserEntity) {
        userDao.insertUser(user)
    }
}