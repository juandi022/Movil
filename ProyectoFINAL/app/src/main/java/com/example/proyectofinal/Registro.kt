
package com.example.proyectofinal

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.CalendarView
import android.widget.EditText
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import kotlinx.coroutines.launch
import java.util.*

class Registro : Fragment(R.layout.fragment_registro) {

    private lateinit var db: DBRoom
    private lateinit var dao: reservaDAO
    private var fechaSeleccionada: Long = System.currentTimeMillis()

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        db = DBRoom.getDataBase(requireContext())
        dao = db.reservaDao()

        val campoId = view.findViewById<EditText>(R.id.txtIdentidad)
        val campoNombre = view.findViewById<EditText>(R.id.txtNombre)
        val campoApellido = view.findViewById<EditText>(R.id.txtApellido)
        val botonGuardar = view.findViewById<Button>(R.id.btnAgregar)
        val calendarView = view.findViewById<CalendarView>(R.id.clfecha)

        calendarView.setOnDateChangeListener { _, year, month, dayOfMonth ->
            val calendar = Calendar.getInstance()
            calendar.set(year, month, dayOfMonth)
            fechaSeleccionada = calendar.timeInMillis
        }

        botonGuardar.setOnClickListener {
            val idTexto = campoId.text.toString()
            val nombre = campoNombre.text.toString()
            val apellido = campoApellido.text.toString()
            val id = idTexto.toIntOrNull() ?: 0

            val reserva = reservados(
                id = id,
                nombre = nombre,
                apellido = apellido,
                fechaR = fechaSeleccionada
            )

            lifecycleScope.launch {
                dao.insertarReserva(reserva)
                Toast.makeText(requireContext(), "Reserva guardada con ID $id", Toast.LENGTH_SHORT).show()
            }
        }
    }
}

