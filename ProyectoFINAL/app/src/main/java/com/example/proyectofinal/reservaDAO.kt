package com.example.proyectofinal

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.example.proyectofinal.reservados
import kotlinx.coroutines.flow.Flow

@Dao
interface reservaDAO {


    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertarReserva(reserva: reservados)

    @Query("SELECT * FROM reserva_tablas ORDER BY id ASC")
    fun obtenerReservas(): List<reservados>


    @Query("DELETE FROM reserva_tablas")
    suspend fun eliminarTodo()


    @Delete
    suspend fun eliminarReserva(reserva: reservados)


    @Update
    suspend fun actualizarReserva(reserva: reservados)
}