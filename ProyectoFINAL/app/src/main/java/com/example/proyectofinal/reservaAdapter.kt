package com.example.proyectofinal

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class reservaAdapter(
    private var reservas: List<reservados>,
    private val eliminarR: (reservados) -> Unit,
    private val editarR: (reservados) -> Unit,
    private val onItemClick: (Int, reservados) -> Unit
) : RecyclerView.Adapter<reservaAdapter.ReservaViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ReservaViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_reserva, parent, false)
        return ReservaViewHolder(view)
    }

    override fun onBindViewHolder(holder: ReservaViewHolder, position: Int) {
        val reserva = reservas[position]

        holder.identidad.text = "ID: ${reserva.id}"
        holder.nombre.text = reserva.nombre
        holder.apellido.text = reserva.apellido
        holder.fecha.text = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault())
            .format(Date(reserva.fechaR))

        holder.itemView.setOnClickListener { onItemClick(position, reserva) }
        onItemClick(position, reserva)

    }

    override fun getItemCount() = reservas.size

    fun cargarD(listaR: List<reservados>) {
        reservas = listaR
        notifyDataSetChanged()
    }

    class ReservaViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val identidad: TextView = itemView.findViewById(R.id.identidadP)
        val nombre: TextView = itemView.findViewById(R.id.nombreP)
        val apellido: TextView = itemView.findViewById(R.id.apellidoP)
        val fecha: TextView = itemView.findViewById(R.id.fechaP) // <-- TextView

    }
}