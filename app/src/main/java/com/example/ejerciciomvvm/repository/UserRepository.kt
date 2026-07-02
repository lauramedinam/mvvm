package com.example.ejerciciomvvm.repository


import com.example.ejerciciomvvm.model.User
import kotlinx.coroutines.delay

class UserRepository {

    suspend fun getUsers(): List<User> {

        // Simula una llamada a una API
        delay(2000)

        return listOf(
            User(1, "Ana García", "ana@email.com"),
            User(2, "Luis Pérez", "luis@email.com"),
            User(3, "Marta Díaz", "marta@email.com")
        )
    }
}