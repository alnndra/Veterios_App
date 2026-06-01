package com.example.veterios

import android.content.Intent
import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.veterios.adaptadores.AdaptadorMascotas
import com.example.veterios.modelos.DatosPrueba

class InicioActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_inicio)

        // Datos del usuario
        val usuario = DatosPrueba.usuario
        findViewById<TextView>(R.id.tvNombreUsuario).text =
            usuario.nombre.split(" ").firstOrNull() + " K."

        // Stats
        findViewById<TextView>(R.id.tvNumMascotas).text =
            DatosPrueba.mascotas.size.toString()
        findViewById<TextView>(R.id.tvNumCitas).text =
            DatosPrueba.citas.size.toString()

        // Próxima cita
        val proxima = DatosPrueba.citas.firstOrNull()
        if (proxima != null) {
            findViewById<TextView>(R.id.tvProximaCita).text =
                "${proxima.mascotaNombre} — ${proxima.servicio}"
            findViewById<TextView>(R.id.tvProximaCitaFecha).text =
                "${proxima.fecha} · ${proxima.horario}"
        }

        // RecyclerView mascotas (solo primeras 3)
        val rv = findViewById<RecyclerView>(R.id.rvMascotasHome)
        rv.layoutManager = LinearLayoutManager(this)
        rv.adapter = AdaptadorMascotas(
            DatosPrueba.mascotas.take(3)
        ) { mascota ->
            val intent = Intent(this, PerfilMascotaActivity::class.java)
            intent.putExtra("mascota_id", mascota.id)
            startActivity(intent)
        }

        // Ver todas las mascotas
        findViewById<TextView>(R.id.tvVerTodas).setOnClickListener {
            startActivity(Intent(this, MascotasActivity::class.java))
        }

        // Navegación inferior
        configurarNav()
    }

    private fun configurarNav() {
        findViewById<android.widget.LinearLayout>(R.id.navInicio).setOnClickListener {
            // ya estamos aquí
        }
        findViewById<android.widget.LinearLayout>(R.id.navSolicitar).setOnClickListener {
            startActivity(Intent(this, SolicitarCitaActivity::class.java))
        }
        findViewById<android.widget.LinearLayout>(R.id.navCitas).setOnClickListener {
            startActivity(Intent(this, MisCitasActivity::class.java))
        }
        findViewById<android.widget.LinearLayout>(R.id.navHistorial).setOnClickListener {
            startActivity(Intent(this, HistorialActivity::class.java))
        }
        findViewById<android.widget.LinearLayout>(R.id.navConfig).setOnClickListener {
            startActivity(Intent(this, ConfiguracionActivity::class.java))
        }
    }
}