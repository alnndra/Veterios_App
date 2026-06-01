package com.example.veterios

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.example.veterios.modelos.DatosPrueba

class PerfilMascotaActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_perfil_mascota)

        // Recibir el id de la mascota
        val mascotaId = intent.getIntExtra("mascota_id", 1)
        val mascota = DatosPrueba.mascotas.find { it.id == mascotaId }
            ?: DatosPrueba.mascotas.first()

        // Header
        findViewById<TextView>(R.id.tvEmojiPerfil).text   = mascota.emoji
        findViewById<TextView>(R.id.tvNombrePerfil).text  = mascota.nombre
        findViewById<TextView>(R.id.tvEspeciePerfil).text = mascota.especie
        findViewById<TextView>(R.id.tvSubtituloPerfil).text =
            "${mascota.raza} · ${mascota.sexo} · ${calcularEdad(mascota.fechaNacimiento)} años"

        // Stats
        val citasDeMascota = (DatosPrueba.citas + DatosPrueba.historial)
            .count { it.mascotaNombre == mascota.nombre }
        findViewById<TextView>(R.id.tvNumCitasPerfil).text = citasDeMascota.toString()
        findViewById<TextView>(R.id.tvEstadoPerfil).text   = "Sano"

        // Info
        findViewById<TextView>(R.id.tvInfoEspecie).text    = mascota.especie
        findViewById<TextView>(R.id.tvInfoRaza).text       = mascota.raza
        findViewById<TextView>(R.id.tvInfoNacimiento).text = mascota.fechaNacimiento
        findViewById<TextView>(R.id.tvInfoSexo).text       = mascota.sexo

        // Última visita
        val ultimaCita = DatosPrueba.historial
            .filter { it.mascotaNombre == mascota.nombre }
            .lastOrNull()

        if (ultimaCita != null) {
            findViewById<TextView>(R.id.tvUltimaVisita).text =
                "${ultimaCita.servicio} — ${ultimaCita.fecha}"
            findViewById<TextView>(R.id.tvVetUltimaVisita).text =
                ultimaCita.veterinario
        } else {
            findViewById<TextView>(R.id.tvUltimaVisita).text = "Sin visitas aún"
            findViewById<TextView>(R.id.tvVetUltimaVisita).text = ""
        }

        // Botón volver
        findViewById<TextView>(R.id.btnVolver).setOnClickListener {
            finish()
        }
    }

    private fun calcularEdad(fechaNacimiento: String): Int {
        return try {
            val partes = fechaNacimiento.split("/")
            val anioNac = partes[2].toInt()
            val anioActual = java.util.Calendar.getInstance().get(java.util.Calendar.YEAR)
            anioActual - anioNac
        } catch (e: Exception) {
            0
        }
    }
}