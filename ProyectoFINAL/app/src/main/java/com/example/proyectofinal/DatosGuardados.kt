package com.example.proyectofinal

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.*
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.*


class DatosGuardados : Fragment() {

    private var reservaSeleccionada: reservados? = null
    private lateinit var dao: reservaDAO
    private lateinit var adapter: reservaAdapter

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_datos_guardados, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val txtId = view.findViewById<TextView>(R.id.txtIdentidadSel)
        val editNombre = view.findViewById<EditText>(R.id.txtNombreSel)
        val editApellido = view.findViewById<EditText>(R.id.txtApellidoSel)
        val editFecha = view.findViewById<EditText>(R.id.txtFechaSel)
        val btnEditar = view.findViewById<Button>(R.id.btnEditarSel)
        val btnEliminar = view.findViewById<Button>(R.id.btnEliminarSel)
        val recyclerView = view.findViewById<RecyclerView>(R.id.datos)

        dao = DBRoom.getDataBase(requireContext()).reservaDao()

        adapter = reservaAdapter(
            reservas = emptyList(),
            eliminarR = {},
            editarR = {},
            onItemClick = { index, reserva ->
                reservaSeleccionada = reserva
                txtId.text = "ID: ${reserva.id}"
                editNombre.setText(reserva.nombre)
                editApellido.setText(reserva.apellido)
                editFecha.setText(
                    SimpleDateFormat("dd/MM/yyyy", Locale.getDefault())
                        .format(Date(reserva.fechaR))
                )
                Toast.makeText(requireContext(), "Seleccionado índice $index", Toast.LENGTH_SHORT).show()
            }
        )

        recyclerView.adapter = adapter
        recyclerView.layoutManager = LinearLayoutManager(requireContext())

        btnEditar.setOnClickListener {
            reservaSeleccionada?.let {
                val nuevoNombre = editNombre.text.toString()
                val nuevoApellido = editApellido.text.toString()
                val nuevaFechaTexto = editFecha.text.toString()
                val nuevaFechaLong = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault())
                    .parse(nuevaFechaTexto)?.time ?: it.fechaR

                val actualizado = it.copy(
                    nombre = nuevoNombre,
                    apellido = nuevoApellido,
                    fechaR = nuevaFechaLong
                )

                lifecycleScope.launch {
                    dao.actualizarReserva(actualizado)
                    cargarReservas()
                    Toast.makeText(requireContext(), "Reserva actualizada", Toast.LENGTH_SHORT).show()
                }
            }
        }

        btnEliminar.setOnClickListener {
            reservaSeleccionada?.let {
                lifecycleScope.launch {
                    dao.eliminarReserva(it)
                    cargarReservas()
                    Toast.makeText(requireContext(), "Reserva eliminada", Toast.LENGTH_SHORT).show()
                }
            }
        }

        cargarReservas()
    }

    private fun cargarReservas() {
        lifecycleScope.launch(Dispatchers.IO) {
            val lista = dao.obtenerReservas()
            launch(Dispatchers.Main) {
                adapter.cargarD(lista)
            }
        }
    }
}