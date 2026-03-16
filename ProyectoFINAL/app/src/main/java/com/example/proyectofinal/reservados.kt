package com.example.proyectofinal
import androidx.room.Entity
import androidx.room.PrimaryKey
import java.util.Date


@Entity(tableName = "reserva_tablas")
data class reservados(
    @PrimaryKey(autoGenerate = false)
    val id: Int=0,
    val nombre: String,
    val apellido: String,
    val fechaR: Long
)