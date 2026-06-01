package com.example.veterios

import android.content.Intent
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Spinner
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.cardview.widget.CardView
import com.example.veterios.modelos.Cita
import com.example.veterios.modelos.DatosPrueba
import com.google.android.material.button.MaterialButton
import java.util.Calendar

class ElegirVeterinarioActivity : AppCompatActivity() {

    private var vetSeleccionado: String = ""
    private var fechaSeleccionada: String = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_elegir_veterinario)

        // Recibir datos del paso anterior
        val mascotaId = intent.getIntExtra("mascota_id", 1)
        val servicio = intent.getStringExtra("servicio") ?: "Consulta General"
        val observaciones = intent.getStringExtra("observaciones") ?: ""

        // Inicializar fecha actual
        val cal = Calendar.getInstance()
        fechaSeleccionada = "${cal.get(Calendar.DAY_OF_MONTH)}/${cal.get(Calendar.MONTH) + 1}/${cal.get(Calendar.YEAR)}"

        // Botón volver
        findViewById<TextView>(R.id.btnVolverVet).setOnClickListener {
            finish()
        }

        // Configurar selección de veterinarios
        configurarSeleccionVeterinarios()

        // Configurar selector de fecha
        configurarSelectorFecha()

        // Spinner de horarios
        configurarSpinnerHorarios()

        // Confirmar cita
        findViewById<MaterialButton>(R.id.btnConfirmarCita).setOnClickListener {
            confirmarCita(mascotaId, servicio, observaciones)
        }

        // Navegación inferior
        configurarNav()
    }

    private fun configurarSeleccionVeterinarios() {
        // Veterinario 1 - Dr. Pepe Fernandez (Disponible)
        val cardVet1 = findViewById<CardView>(R.id.cardVet1)
        cardVet1.setOnClickListener {
            vetSeleccionado = "Dr. Pepe Fernandez"
            resaltarVeterinario(1)
            Toast.makeText(this, "✅ Veterinario: Dr. Pepe Fernandez", Toast.LENGTH_SHORT).show()
        }

        // Veterinario 2 - Dra. Luna Torres (Disponible)
        val cardVet2 = findViewById<CardView>(R.id.cardVet2)
        cardVet2.setOnClickListener {
            vetSeleccionado = "Dra. Luna Torres"
            resaltarVeterinario(2)
            Toast.makeText(this, "✅ Veterinario: Dra. Luna Torres", Toast.LENGTH_SHORT).show()
        }

        // Veterinario 3 - Dr. Marco Ruiz (OCUPADO - DESHABILITADO)
        val cardVet3 = findViewById<CardView>(R.id.cardVet3)
        cardVet3.isEnabled = false
        cardVet3.isClickable = false
    }

    private fun resaltarVeterinario(seleccionado: Int) {
        val card1 = findViewById<CardView>(R.id.cardVet1)
        val card2 = findViewById<CardView>(R.id.cardVet2)

        // Resetear todos primero (fondo blanco, borde gris)
        card1.setCardBackgroundColor(resources.getColor(R.color.white, theme))
        card2.setCardBackgroundColor(resources.getColor(R.color.white, theme))

        // Resaltar el seleccionado (fondo naranja claro)
        when (seleccionado) {
            1 -> {
                card1.setCardBackgroundColor(resources.getColor(R.color.orange_light, theme))
                findViewById<TextView>(R.id.estadoVet1).text = "✓ Seleccionado"
            }
            2 -> {
                card2.setCardBackgroundColor(resources.getColor(R.color.orange_light, theme))
                findViewById<TextView>(R.id.estadoVet2).text = "✓ Seleccionado"
            }
        }
    }

    private fun configurarSelectorFecha() {
        val cal = Calendar.getInstance()
        val diaLun = findViewById<android.widget.LinearLayout>(R.id.diaLun)
        val diaMar = findViewById<android.widget.LinearLayout>(R.id.diaMar)
        val diaMie = findViewById<android.widget.LinearLayout>(R.id.diaMie)
        val diaJue = findViewById<android.widget.LinearLayout>(R.id.diaJue)

        // Configurar números de días (fechas reales)
        val hoy = cal.get(Calendar.DAY_OF_MONTH)
        val mes = cal.get(Calendar.MONTH) + 1
        val anio = cal.get(Calendar.YEAR)

        // Lunes (hoy)
        findViewById<TextView>(R.id.tvDiaLunNum).text = hoy.toString()

        // Martes (hoy + 1)
        cal.add(Calendar.DAY_OF_MONTH, 1)
        findViewById<TextView>(R.id.tvDiaMarNum).text = cal.get(Calendar.DAY_OF_MONTH).toString()

        // Miércoles (hoy + 2)
        cal.add(Calendar.DAY_OF_MONTH, 1)
        findViewById<TextView>(R.id.tvDiaMieNum).text = cal.get(Calendar.DAY_OF_MONTH).toString()

        // Jueves (hoy + 3)
        cal.add(Calendar.DAY_OF_MONTH, 1)
        findViewById<TextView>(R.id.tvDiaJueNum).text = cal.get(Calendar.DAY_OF_MONTH).toString()

        // Configurar click listeners
        diaLun.setOnClickListener { seleccionarFecha(0, diaLun) }
        diaMar.setOnClickListener { seleccionarFecha(1, diaMar) }
        diaMie.setOnClickListener { seleccionarFecha(2, diaMie) }
        diaJue.setOnClickListener { seleccionarFecha(3, diaJue) }
    }

    private fun seleccionarFecha(diasSumar: Int, diaLayout: android.widget.LinearLayout) {
        val cal = Calendar.getInstance()
        cal.add(Calendar.DAY_OF_MONTH, diasSumar)
        fechaSeleccionada = "${cal.get(Calendar.DAY_OF_MONTH)}/${cal.get(Calendar.MONTH) + 1}/${cal.get(Calendar.YEAR)}"

        // Resetear todos los días
        val dias = listOf(
            R.id.diaLun to R.id.tvDiaLunNum,
            R.id.diaMar to R.id.tvDiaMarNum,
            R.id.diaMie to R.id.tvDiaMieNum,
            R.id.diaJue to R.id.tvDiaJueNum
        )

        dias.forEach { (diaId, tvId) ->
            val layout = findViewById<android.widget.LinearLayout>(diaId)
            layout.setBackgroundResource(R.drawable.circulo_naranja)
            val tvNum = findViewById<TextView>(tvId)
            tvNum.setTextColor(resources.getColor(R.color.navy, theme))
        }

        // Resaltar el día seleccionado
        diaLayout.setBackgroundResource(R.drawable.circulo_teal)
        val tvNumFinal = when (diaLayout.id) {
            R.id.diaLun -> findViewById<TextView>(R.id.tvDiaLunNum)
            R.id.diaMar -> findViewById<TextView>(R.id.tvDiaMarNum)
            R.id.diaMie -> findViewById<TextView>(R.id.tvDiaMieNum)
            else -> findViewById<TextView>(R.id.tvDiaJueNum)
        }
        tvNumFinal.setTextColor(resources.getColor(R.color.white, theme))

        Toast.makeText(this, "📅 Fecha seleccionada: $fechaSeleccionada", Toast.LENGTH_SHORT).show()
    }

    private fun configurarSpinnerHorarios() {
        val spinner = findViewById<Spinner>(R.id.spinnerHorario)
        val adapter = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_item,
            DatosPrueba.horarios
        )
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spinner.adapter = adapter
    }

    private fun confirmarCita(mascotaId: Int, servicio: String, observaciones: String) {
        // Validar que se haya seleccionado un veterinario
        if (vetSeleccionado.isEmpty()) {
            Toast.makeText(this, "👨‍⚕️ Por favor, selecciona un veterinario disponible", Toast.LENGTH_LONG).show()
            return
        }

        val spinner = findViewById<Spinner>(R.id.spinnerHorario)
        val horarioSeleccionado = spinner.selectedItem.toString()

        val mascota = DatosPrueba.mascotas.find { it.id == mascotaId }
            ?: DatosPrueba.mascotas.first()

        // Crear nueva cita
        val nuevaCita = Cita(
            id = DatosPrueba.citas.size + 100,
            mascotaNombre = mascota.nombre,
            mascotaEspecie = mascota.especie,
            servicio = servicio,
            fecha = fechaSeleccionada,
            horario = horarioSeleccionado,
            veterinario = vetSeleccionado,
            estado = "Pendiente",
            observaciones = observaciones
        )

        DatosPrueba.citas.add(nuevaCita)

        Toast.makeText(
            this,
            "🎉 ¡Cita agendada!\n${mascota.nombre} - $servicio\n📅 $fechaSeleccionada - $horarioSeleccionado\n👨‍⚕️ $vetSeleccionado",
            Toast.LENGTH_LONG
        ).show()

        // Ir a Mis Citas
        val intent = Intent(this, MisCitasActivity::class.java)
        intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_NEW_TASK
        startActivity(intent)
        finish()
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
            startActivity(Intent(this, MisCitasActivity::class.java))
            finish()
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