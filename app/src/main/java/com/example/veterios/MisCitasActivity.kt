package com.example.veterios

import android.content.Intent
import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.veterios.adaptadores.AdaptadorCitas
import com.example.veterios.modelos.DatosPrueba

class MisCitasActivity : AppCompatActivity() {

    private var mostrandoActivas = true
    private lateinit var rv: RecyclerView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_mis_citas)

        val tabActivas = findViewById<TextView>(R.id.tabActivas)
        val tabCompletadas = findViewById<TextView>(R.id.tabCompletadas)
        rv = findViewById<RecyclerView>(R.id.rvCitas)

        rv.layoutManager = LinearLayoutManager(this)

        // Cargar activas por defecto
        cargarCitas(activas = true)

        tabActivas.setOnClickListener {
            mostrandoActivas = true
            cargarCitas(activas = true)
            tabActivas.setBackgroundResource(R.drawable.circulo_teal)
            tabActivas.setTextColor(resources.getColor(R.color.white, theme))
            tabCompletadas.setBackgroundResource(R.drawable.etiqueta_naranja)
            tabCompletadas.setTextColor(resources.getColor(R.color.amber_text, theme))
        }

        tabCompletadas.setOnClickListener {
            mostrandoActivas = false
            cargarCitas(activas = false)
            tabCompletadas.setBackgroundResource(R.drawable.circulo_teal)
            tabCompletadas.setTextColor(resources.getColor(R.color.white, theme))
            tabActivas.setBackgroundResource(R.drawable.etiqueta_naranja)
            tabActivas.setTextColor(resources.getColor(R.color.amber_text, theme))
        }

        configurarNav()
    }

    private fun cargarCitas(activas: Boolean) {
        val lista = if (activas) {
            DatosPrueba.citas.filter {
                it.estado == "Pendiente" || it.estado == "Confirmada"
            }
        } else {
            DatosPrueba.citas.filter {
                it.estado == "Completada" || it.estado == "Cancelada"
            } + DatosPrueba.historial
        }

        rv.adapter = AdaptadorCitas(lista) {
            // Cuando se cancela una cita, recargar la lista
            cargarCitas(activas = mostrandoActivas)
        }
    }

    private fun configurarNav() {
        findViewById<android.widget.LinearLayout>(R.id.navInicio).setOnClickListener {
            startActivity(Intent(this, InicioActivity::class.java))
            finish()
        }
        findViewById<android.widget.LinearLayout>(R.id.navSolicitar).setOnClickListener {
            startActivity(Intent(this, SolicitarCitaActivity::class.java))
            finish()
        }
        findViewById<android.widget.LinearLayout>(R.id.navCitas).setOnClickListener {
            // ya estamos aquí
        }
        findViewById<android.widget.LinearLayout>(R.id.navHistorial).setOnClickListener {
            startActivity(Intent(this, HistorialActivity::class.java))
            finish()
        }
        findViewById<android.widget.LinearLayout>(R.id.navConfig).setOnClickListener {
            startActivity(Intent(this, ConfiguracionActivity::class.java))
            finish()
        }
    }
}