package com.example.veterios

import android.content.Intent
import android.os.Bundle
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.cardview.widget.CardView
import com.example.veterios.modelos.DatosPrueba
import com.example.veterios.modelos.Mascota
import com.google.android.material.button.MaterialButton
import com.google.android.material.textfield.TextInputEditText

class SolicitarCitaActivity : AppCompatActivity() {

    private var mascotaSeleccionada: Mascota? = null
    private var servicioSeleccionado: String = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_solicitar_cita)

        // Cerrar
        findViewById<TextView>(R.id.btnCerrarSolicitud).setOnClickListener {
            finish()
        }

        // Configurar selección de mascotas
        configurarSeleccionMascotas()

        // Configurar selección de servicios
        configurarSeleccionServicios()

        // Siguiente paso
        findViewById<MaterialButton>(R.id.btnSiguientePaso).setOnClickListener {
            avanzarAlSiguientePaso()
        }

        // Navegación inferior
        configurarNav()
    }

    private fun configurarSeleccionMascotas() {
        val mascotas = DatosPrueba.mascotas

        // Card 1 - Hachi
        val card1 = findViewById<CardView>(R.id.cardMascotaSeleccionada1)
        card1.setOnClickListener {
            mascotaSeleccionada = mascotas.getOrNull(0)
            resaltarMascota(0)
            Toast.makeText(this, "✅ Mascota: ${mascotaSeleccionada?.nombre}", Toast.LENGTH_SHORT).show()
        }

        // Card 2 - Papas
        val card2 = findViewById<CardView>(R.id.cardMascotaSeleccionada2)
        card2.setOnClickListener {
            mascotaSeleccionada = mascotas.getOrNull(1)
            resaltarMascota(1)
            Toast.makeText(this, "✅ Mascota: ${mascotaSeleccionada?.nombre}", Toast.LENGTH_SHORT).show()
        }

        // Card 3 - Lalo
        val card3 = findViewById<CardView>(R.id.cardMascotaSeleccionada3)
        card3.setOnClickListener {
            mascotaSeleccionada = mascotas.getOrNull(2)
            resaltarMascota(2)
            Toast.makeText(this, "✅ Mascota: ${mascotaSeleccionada?.nombre}", Toast.LENGTH_SHORT).show()
        }
    }

    private fun resaltarMascota(seleccionada: Int) {
        val cards = listOf(
            R.id.cardMascotaSeleccionada1 to findViewById<CardView>(R.id.cardMascotaSeleccionada1),
            R.id.cardMascotaSeleccionada2 to findViewById<CardView>(R.id.cardMascotaSeleccionada2),
            R.id.cardMascotaSeleccionada3 to findViewById<CardView>(R.id.cardMascotaSeleccionada3)
        )

        cards.forEachIndexed { index, (_, card) ->
            if (index == seleccionada) {
                // Resaltar la seleccionada - cambiar fondo y borde
                card.setCardBackgroundColor(resources.getColor(R.color.orange_light, theme))
                // Cambiar el check visible
                mostrarCheck(index + 1, true)
            } else {
                // Quitar resaltado de las demás
                card.setCardBackgroundColor(resources.getColor(R.color.white, theme))
                mostrarCheck(index + 1, false)
            }
        }
    }

    private fun mostrarCheck(numeroMascota: Int, mostrar: Boolean) {
        val checkId = when (numeroMascota) {
            1 -> R.id.tvCheck1
            2 -> R.id.tvCheck2
            3 -> R.id.tvCheck3
            else -> return
        }
        val checkView = findViewById<TextView>(checkId)
        if (mostrar) {
            checkView.text = "✓"
            checkView.setTextColor(resources.getColor(R.color.orange, theme))
        } else {
            checkView.text = ""
        }
    }

    private fun configurarSeleccionServicios() {
        // Consulta General
        findViewById<CardView>(R.id.btnServicioConsulta).setOnClickListener {
            servicioSeleccionado = "Consulta General"
            resetearServicios()
            cambiarColorServicio(R.id.btnServicioConsulta, true)
            Toast.makeText(this, "🩺 Consulta General", Toast.LENGTH_SHORT).show()
        }

        // Grooming / Baño
        findViewById<CardView>(R.id.btnServicioGrooming).setOnClickListener {
            servicioSeleccionado = "Grooming / Baño"
            resetearServicios()
            cambiarColorServicio(R.id.btnServicioGrooming, true)
            Toast.makeText(this, "✂️ Grooming / Baño", Toast.LENGTH_SHORT).show()
        }

        // Vacunación
        findViewById<CardView>(R.id.btnServicioVacuna).setOnClickListener {
            servicioSeleccionado = "Vacunación"
            resetearServicios()
            cambiarColorServicio(R.id.btnServicioVacuna, true)
            Toast.makeText(this, "💉 Vacunación", Toast.LENGTH_SHORT).show()
        }

        // Análisis de sangre
        findViewById<CardView>(R.id.btnServicioAnalisis).setOnClickListener {
            servicioSeleccionado = "Análisis de sangre"
            resetearServicios()
            cambiarColorServicio(R.id.btnServicioAnalisis, true)
            Toast.makeText(this, "🔬 Análisis de sangre", Toast.LENGTH_SHORT).show()
        }
    }

    private fun resetearServicios() {
        cambiarColorServicio(R.id.btnServicioConsulta, false)
        cambiarColorServicio(R.id.btnServicioGrooming, false)
        cambiarColorServicio(R.id.btnServicioVacuna, false)
        cambiarColorServicio(R.id.btnServicioAnalisis, false)
    }

    private fun cambiarColorServicio(cardId: Int, seleccionado: Boolean) {
        val card = findViewById<CardView>(cardId)

        // Mapeo de textos según el ID
        val textViewId = when (cardId) {
            R.id.btnServicioConsulta -> R.id.tvServicioConsulta
            R.id.btnServicioGrooming -> R.id.tvServicioGrooming
            R.id.btnServicioVacuna -> R.id.tvServicioVacuna
            R.id.btnServicioAnalisis -> R.id.tvServicioAnalisis
            else -> return
        }
        val textView = findViewById<TextView>(textViewId)

        if (seleccionado) {
            // Servicio seleccionado - Fondo naranja, texto blanco
            card.setCardBackgroundColor(resources.getColor(R.color.orange, theme))
            textView.setTextColor(resources.getColor(R.color.white, theme))
        } else {
            // Servicio no seleccionado - Fondo blanco, texto azul marino
            card.setCardBackgroundColor(resources.getColor(R.color.white, theme))
            textView.setTextColor(resources.getColor(R.color.navy, theme))
        }
    }

    private fun avanzarAlSiguientePaso() {
        when {
            mascotaSeleccionada == null -> {
                Toast.makeText(this, "🐾 Por favor, selecciona una mascota", Toast.LENGTH_LONG).show()
                return
            }
            servicioSeleccionado.isEmpty() -> {
                Toast.makeText(this, "🩺 Por favor, selecciona un tipo de servicio", Toast.LENGTH_LONG).show()
                return
            }
            else -> {
                val observaciones = findViewById<TextInputEditText>(R.id.etObservaciones)
                    .text.toString().trim()

                val intent = Intent(this, ElegirVeterinarioActivity::class.java)
                intent.putExtra("mascota_id", mascotaSeleccionada!!.id)
                intent.putExtra("servicio", servicioSeleccionado)
                intent.putExtra("observaciones", observaciones)
                startActivity(intent)
            }
        }
    }

    private fun configurarNav() {
        // Inicio
        findViewById<android.widget.LinearLayout>(R.id.navInicio).setOnClickListener {
            startActivity(Intent(this, InicioActivity::class.java))
            finish()
        }

        // Solicitar - No hacer nada (ya estamos aquí)
        findViewById<android.widget.LinearLayout>(R.id.navSolicitar).setOnClickListener {
            Toast.makeText(this, "Ya estás en Solicitar cita", Toast.LENGTH_SHORT).show()
        }

        // Citas
        findViewById<android.widget.LinearLayout>(R.id.navCitas).setOnClickListener {
            startActivity(Intent(this, MisCitasActivity::class.java))
            finish()
        }

        // Historial
        findViewById<android.widget.LinearLayout>(R.id.navHistorial).setOnClickListener {
            startActivity(Intent(this, HistorialActivity::class.java))
            finish()
        }

        // Configuración
        findViewById<android.widget.LinearLayout>(R.id.navConfig).setOnClickListener {
            startActivity(Intent(this, ConfiguracionActivity::class.java))
            finish()
        }
    }
}