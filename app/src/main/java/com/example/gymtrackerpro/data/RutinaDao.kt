package com.example.gymtrackerpro.data

import androidx.room.*

@Dao
interface RutinaDao {
    @Insert
    suspend fun insertar(rutina: Rutina)

    @Update
    suspend fun actualizar(rutina: Rutina)

    @Delete
    suspend fun eliminar(rutina: Rutina)

    @Query("SELECT * FROM Rutina WHERE usuarioId = :id")
    suspend fun listarPorUsuario(id: Int): List<Rutina>

    @Query("SELECT * FROM Rutina WHERE id = :id")
    suspend fun buscarPorId(id: Int): Rutina?

    @Query("SELECT COUNT(*) FROM Rutina WHERE usuarioId = :id")
    suspend fun contarRutinas(id: Int): Int

    @Query("SELECT SUM(pesoKg * series * repeticiones) FROM Rutina WHERE usuarioId = :id")
    suspend fun calcularVolumenTotal(id: Int): Double?
}