package com.example.veterios

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.veterios.adaptadores.AdaptadorHistorial
import com.example.veterios.modelos.DatosPrueba

class HistorialActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_historial)

        val rv = findViewById<RecyclerView>(R.id.rvHistorial)
        rv.layoutManager = LinearLayoutManager(this)
        rv.adapter = AdaptadorHistorial(DatosPrueba.historial)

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
            // ya estamos aquí
        }
        findViewById<android.widget.LinearLayout>(R.id.navConfig).setOnClickListener {
            startActivity(Intent(this, ConfiguracionActivity::class.java))
        }
    }
}