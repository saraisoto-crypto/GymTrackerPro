package com.example.gymtrackerpro.data

import androidx.room.*

@Dao
interface UsuarioDao {    @Insert
    suspend fun insertar(usuario: Usuario)

    @Query("SELECT * FROM Usuario WHERE email = :email AND contrasena = :pass LIMIT 1")
    suspend fun buscarPorCredenciales(email: String, pass: String): Usuario?

    @Query("SELECT * FROM Usuario WHERE id = :id")
    suspend fun buscarPorId(id: Int): Usuario?
}