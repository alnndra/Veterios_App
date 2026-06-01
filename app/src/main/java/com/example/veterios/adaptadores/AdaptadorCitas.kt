package com.example.veterios.adaptadores

import android.graphics.Color
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.appcompat.app.AlertDialog
import androidx.recyclerview.widget.RecyclerView
import com.example.veterios.R
import com.example.veterios.modelos.Cita
import com.example.veterios.modelos.DatosPrueba
import com.google.android.material.button.MaterialButton

class AdaptadorCitas(
    private val citas: List<Cita>,
    private val onCitaCancelada: () -> Unit = {}
) : RecyclerView.Adapter<AdaptadorCitas.ViewHolder>() {

    inner class ViewHolder(vista: View) : RecyclerView.ViewHolder(vista) {
        val tvMascota: TextView = vista.findViewById(R.id.tvCitaMascota)
        val tvServicio: TextView = vista.findViewById(R.id.tvCitaServicio)
        val tvFecha: TextView = vista.findViewById(R.id.tvCitaFecha)
        val tvHorario: TextView = vista.findViewById(R.id.tvCitaHorario)
        val tvVeterinario: TextView = vista.findViewById(R.id.tvCitaVeterinario)
        val tvEstado: TextView = vista.findViewById(R.id.tvCitaEstado)
        val btnCancelar: MaterialButton = vista.findViewById(R.id.btnCancelarCita)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val vista = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_cita, parent, false)
        return ViewHolder(vista)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val cita = citas[position]
        holder.tvMascota.text = "${cita.mascotaNombre} · ${cita.mascotaEspecie}"
        holder.tvServicio.text = cita.servicio
        holder.tvFecha.text = cita.fecha
        holder.tvHorario.text = cita.horario
        holder.tvVeterinario.text = cita.veterinario
        holder.tvEstado.text = cita.estado

        // Configurar color según estado
        when (cita.estado) {
            "Pendiente" -> {
                holder.tvEstado.setBackgroundColor(Color.parseColor("#FAEEDA"))
                holder.tvEstado.setTextColor(Color.parseColor("#633806"))
                // Mostrar botón cancelar solo para citas pendientes
                holder.btnCancelar.visibility = View.VISIBLE
                holder.btnCancelar.setOnClickListener {
                    mostrarDialogoCancelar(holder, cita)
                }
            }
            "Confirmada" -> {
                holder.tvEstado.setBackgroundColor(Color.parseColor("#D6F0BC"))
                holder.tvEstado.setTextColor(Color.parseColor("#2A5A0A"))
                holder.btnCancelar.visibility = View.GONE
            }
            "Completada" -> {
                holder.tvEstado.setBackgroundColor(Color.parseColor("#D0F0EC"))
                holder.tvEstado.setTextColor(Color.parseColor("#0A5E54"))
                holder.btnCancelar.visibility = View.GONE
            }
            "Cancelada" -> {
                holder.tvEstado.setBackgroundColor(Color.parseColor("#FCE0E0"))
                holder.tvEstado.setTextColor(Color.parseColor("#8A1F1F"))
                holder.btnCancelar.visibility = View.GONE
            }
        }
    }

    private fun mostrarDialogoCancelar(holder: ViewHolder, cita: Cita) {
        val context = holder.itemView.context
        AlertDialog.Builder(context)
            .setTitle("Cancelar cita")
            .setMessage("¿Estás seguro de que deseas cancelar la cita de ${cita.mascotaNombre} el día ${cita.fecha} a las ${cita.horario}?")
            .setPositiveButton("Sí, cancelar") { _, _ ->
                cancelarCita(cita, holder)
            }
            .setNegativeButton("No", null)
            .show()
    }

    private fun cancelarCita(cita: Cita, holder: ViewHolder) {
        // Cambiar estado de la cita a "Cancelada"
        val citaOriginal = DatosPrueba.citas.find { it.id == cita.id }
        if (citaOriginal != null) {
            val index = DatosPrueba.citas.indexOf(citaOriginal)
            DatosPrueba.citas[index] = citaOriginal.copy(estado = "Cancelada")

            // Actualizar UI del item
            holder.tvEstado.text = "Cancelada"
            holder.tvEstado.setBackgroundColor(Color.parseColor("#FCE0E0"))
            holder.tvEstado.setTextColor(Color.parseColor("#8A1F1F"))
            holder.btnCancelar.visibility = View.GONE

            // Mostrar mensaje
            android.widget.Toast.makeText(
                holder.itemView.context,
                "✅ Cita de ${cita.mascotaNombre} cancelada",
                android.widget.Toast.LENGTH_LONG
            ).show()

            // Notificar cambio
            onCitaCancelada()
        }
    }

    override fun getItemCount() = citas.size
}