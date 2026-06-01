package com.example.veterios

import android.content.Intent
import android.os.Bundle
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.veterios.modelos.DatosPrueba
import com.google.android.material.button.MaterialButton
import com.google.android.material.textfield.TextInputEditText

class ConfiguracionActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_configuracion)

        val usuario = DatosPrueba.usuario

        // Header
        findViewById<TextView>(R.id.tvNombreConfig).text = usuario.nombre
        findViewById<TextView>(R.id.tvCorreoConfig).text = usuario.correo
        val iniciales = usuario.nombre
            .split(" ")
            .take(2)
            .mapNotNull { it.firstOrNull()?.toString() }
            .joinToString("")
        findViewById<TextView>(R.id.tvAvatarConfig).text = iniciales.uppercase()

        // Campos editables
        val etNombre = findViewById<TextInputEditText>(R.id.etNombreConfig)
        val etTelefono = findViewById<TextInputEditText>(R.id.etTelefonoConfig)
        etNombre.setText(usuario.nombre)
        etTelefono.setText(usuario.telefono)

        // Guardar cambios
        findViewById<MaterialButton>(R.id.btnGuardarConfig).setOnClickListener {
            val nuevoNombre = etNombre.text.toString().trim()
            val nuevoTelefono = etTelefono.text.toString().trim()

            if (nuevoNombre.isEmpty()) {
                Toast.makeText(this, "El nombre no puede estar vacío", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // Actualizar en memoria
            DatosPrueba.usuario = DatosPrueba.usuario.copy(
                nombre = nuevoNombre,
                telefono = nuevoTelefono
            )

            Toast.makeText(this, "✅ Cambios guardados", Toast.LENGTH_SHORT).show()
            findViewById<TextView>(R.id.tvNombreConfig).text = nuevoNombre

            // Actualizar iniciales del avatar
            val nuevasIniciales = nuevoNombre
                .split(" ")
                .take(2)
                .mapNotNull { it.firstOrNull()?.toString() }
                .joinToString("")
            findViewById<TextView>(R.id.tvAvatarConfig).text = nuevasIniciales.uppercase()
        }

        // Cerrar sesión
        findViewById<MaterialButton>(R.id.btnCerrarSesion).setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
            startActivity(intent)
            finish()
        }

        configurarNav()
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
            // ya estamos aquí
        }
    }
}