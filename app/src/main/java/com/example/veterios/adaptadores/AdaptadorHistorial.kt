package com.example.veterios.adaptadores

import android.graphics.Color
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ProgressBar
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.veterios.R
import com.example.veterios.modelos.Cita

class AdaptadorHistorial(
    private val citas: List<Cita>
) : RecyclerView.Adapter<AdaptadorHistorial.ViewHolder>() {

    inner class ViewHolder(vista: View) : RecyclerView.ViewHolder(vista) {
        val tvTitulo:  TextView    = vista.findViewById(R.id.tvHistorialTitulo)
        val tvDetalle: TextView    = vista.findViewById(R.id.tvHistorialDetalle)
        val tvEstado:  TextView    = vista.findViewById(R.id.tvHistorialEstado)
        val barra:     ProgressBar = vista.findViewById(R.id.barraHistorial)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val vista = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_historial, parent, false)
        return ViewHolder(vista)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val cita = citas[position]

        holder.tvTitulo.text  = "${cita.mascotaNombre} · ${cita.servicio}"
        holder.tvDetalle.text = "${cita.fecha} · ${cita.veterinario}"
        holder.tvEstado.text  = cita.estado

        when (cita.estado) {
            "Completada" -> {
                holder.tvEstado.setBackgroundColor(Color.parseColor("#D0F0EC"))
                holder.tvEstado.setTextColor(Color.parseColor("#0A5E54"))
                holder.barra.progressTintList =
                    android.content.res.ColorStateList.valueOf(Color.parseColor("#3A9E9A"))
                holder.barra.progress = 100
            }
            "Cancelada" -> {
                holder.tvEstado.setBackgroundColor(Color.parseColor("#FCE0E0"))
                holder.tvEstado.setTextColor(Color.parseColor("#8A1F1F"))
                holder.barra.progressTintList =
                    android.content.res.ColorStateList.valueOf(Color.parseColor("#E05555"))
                holder.barra.progress = 30
            }
        }
    }

    override fun getItemCount() = citas.size
}