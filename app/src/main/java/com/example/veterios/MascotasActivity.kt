package com.example.veterios

import android.content.Intent
import android.os.Bundle
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.veterios.adaptadores.AdaptadorMascotas
import com.example.veterios.modelos.DatosPrueba

class MascotasActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_mascotas)

        // Contador
        findViewById<TextView>(R.id.tvConteoMascotas).text =
            "${DatosPrueba.mascotas.size} compañeros registrados"

        // RecyclerView
        val rv = findViewById<RecyclerView>(R.id.rvMascotas)
        rv.layoutManager = LinearLayoutManager(this)
        rv.adapter = AdaptadorMascotas(DatosPrueba.mascotas) { mascota ->
            val intent = Intent(this, PerfilMascotaActivity::class.java)
            intent.putExtra("mascota_id", mascota.id)
            startActivity(intent)
        }

        // Botón nueva mascota
        findViewById<com.google.android.material.button.MaterialButton>(
            R.id.btnNuevaMascota
        ).setOnClickListener {
            Toast.makeText(this, "Agregar mascota próximamente", Toast.LENGTH_SHORT).show()
        }

        // Navegación inferior
        configurarNav()
    }

    private fun configurarNav() {
        findViewById<android.widget.LinearLayout>(R.id.navInicio).setOnClickListener {
            startActivity(Intent(this, InicioActivity::class.java))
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