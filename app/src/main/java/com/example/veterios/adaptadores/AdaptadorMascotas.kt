package com.example.veterios.adaptadores

import android.graphics.Color
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.cardview.widget.CardView
import androidx.recyclerview.widget.RecyclerView
import com.example.veterios.R
import com.example.veterios.modelos.Mascota

class AdaptadorMascotas(
    private val mascotas: List<Mascota>,
    private val alClickear: (Mascota) -> Unit
) : RecyclerView.Adapter<AdaptadorMascotas.ViewHolder>() {

    inner class ViewHolder(vista: View) : RecyclerView.ViewHolder(vista) {
        val tvEmoji: TextView   = vista.findViewById(R.id.tvMascotaEmoji)
        val tvNombre: TextView  = vista.findViewById(R.id.tvMascotaNombre)
        val tvRaza: TextView    = vista.findViewById(R.id.tvMascotaRaza)
        val tvEspecie: TextView = vista.findViewById(R.id.tvMascotaEspecie)
        val card: CardView      = vista.findViewById(R.id.cardMascota)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val vista = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_mascota, parent, false)
        return ViewHolder(vista)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val mascota = mascotas[position]
        holder.tvEmoji.text   = mascota.emoji
        holder.tvNombre.text  = mascota.nombre
        holder.tvRaza.text    = mascota.raza
        holder.tvEspecie.text = mascota.especie
        holder.card.setOnClickListener { alClickear(mascota) }
    }

    override fun getItemCount() = mascotas.size
}