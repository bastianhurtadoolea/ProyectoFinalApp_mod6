package com.example.proyectofinalapp

import com.example.proyectofinalapp.model.UserEntity
import org.junit.Assert.assertEquals
import org.junit.Test

class UserEntityTest {

    @Test
    fun comprobarCreacionDeUsuario() {
        val idPrueba = 999
        val nombrePrueba = "Profesor Evaluador"
        val correoPrueba = "profe@universidad.cl"
        val telefonoPrueba = "+56911223344"

        val usuario = UserEntity(
            id = idPrueba,
            name = nombrePrueba,
            email = correoPrueba,
            phone = telefonoPrueba
        )

        assertEquals("Profesor Evaluador", usuario.name)
        assertEquals("profe@universidad.cl", usuario.email)
        assertEquals(999, usuario.id)
    }
}