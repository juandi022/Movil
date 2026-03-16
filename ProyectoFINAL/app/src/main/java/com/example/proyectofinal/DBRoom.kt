package com.example.proyectofinal

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.example.proyectofinal.reservados

@Database(entities = [reservados::class], version = 1, exportSchema = false)

abstract class DBRoom : RoomDatabase() {


 abstract fun reservaDao(): reservaDAO

 companion object {
  @Volatile
  private var INSTANCE: DBRoom? = null

  fun getDataBase(context: Context): DBRoom {
   return INSTANCE ?: synchronized(this) {
    val instance = Room.databaseBuilder(
     context.applicationContext,
     DBRoom::class.java,
     "datos_db" // nombre del archivo de base de datos
    ).build()
    INSTANCE = instance
    instance
   }
  }
 }
}