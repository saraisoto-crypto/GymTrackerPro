package com.example.gymtrackerpro.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "Rutina")
data class Rutina(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val usuarioId: Int,
    val nombre: String,
    val series: Int,
    val repeticiones: Int,
    val pesoKg: Double,
    val fecha: String,
    val notas: String
)