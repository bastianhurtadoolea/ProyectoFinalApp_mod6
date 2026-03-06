package com.example.proyectofinalapp.data

import android.content.Context
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import com.example.proyectofinalapp.model.UserEntity
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

object RetrofitClient {
    private const val BASE_URL = "https://jsonplaceholder.typicode.com/"

    val apiService: ApiService by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(ApiService::class.java)
    }

    fun getUsers(context: Context): LiveData<List<UserEntity>> {
        val usersLiveData = MutableLiveData<List<UserEntity>>()
        CoroutineScope(Dispatchers.IO).launch {
            try {
                val response = apiService.getUsers()
                if (response.isSuccessful) {
                    response.body()?.let { lista ->
                        usersLiveData.postValue(lista)
                    }
                } else {
                    usersLiveData.postValue(emptyList())
                }
            } catch (e: Exception) {
                usersLiveData.postValue(emptyList())
            }
        }
        return usersLiveData
    }
}