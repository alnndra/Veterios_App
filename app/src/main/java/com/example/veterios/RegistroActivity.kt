package com.example.veterios

import android.content.Intent
import android.os.Bundle
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.veterios.modelos.DatosPrueba
import com.example.veterios.modelos.Usuario
import com.google.android.material.button.MaterialButton
import com.google.android.material.textfield.TextInputEditText

class RegistroActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_registro)

        val etNombre = findViewById<TextInputEditText>(R.id.etNombreRegistro)
        val etCorreo = findViewById<TextInputEditText>(R.id.etCorreoRegistro)
        val etTelefono = findViewById<TextInputEditText>(R.id.etTelefonoRegistro)
        val etContrasena = findViewById<TextInputEditText>(R.id.etContrasenaRegistro)
        val etConfirmarContrasena = findViewById<TextInputEditText>(R.id.etConfirmarContrasena)

        findViewById<MaterialButton>(R.id.btnRegistrarse).setOnClickListener {
            val nombre = etNombre.text.toString().trim()
            val correo = etCorreo.text.toString().trim()
            val telefono = etTelefono.text.toString().trim()
            val contrasena = etContrasena.text.toString().trim()
            val confirmarContrasena = etConfirmarContrasena.text.toString().trim()

            when {
                nombre.isEmpty() -> {
                    Toast.makeText(this, "Ingresa tu nombre completo", Toast.LENGTH_SHORT).show()
                }
                correo.isEmpty() -> {
                    Toast.makeText(this, "Ingresa tu correo electrónico", Toast.LENGTH_SHORT).show()
                }
                telefono.isEmpty() -> {
                    Toast.makeText(this, "Ingresa tu teléfono", Toast.LENGTH_SHORT).show()
                }
                contrasena.isEmpty() -> {
                    Toast.makeText(this, "Ingresa una contraseña", Toast.LENGTH_SHORT).show()
                }
                contrasena.length < 6 -> {
                    Toast.makeText(this, "La contraseña debe tener al menos 6 caracteres", Toast.LENGTH_SHORT).show()
                }
                contrasena != confirmarContrasena -> {
                    Toast.makeText(this, "Las contraseñas no coinciden", Toast.LENGTH_SHORT).show()
                }
                else -> {
                    // Guardar usuario en DatosPrueba
                    DatosPrueba.usuario = Usuario(
                        id = 1,
                        nombre = nombre,
                        correo = correo,
                        telefono = telefono
                    )

                    Toast.makeText(this, "✅ ¡Cuenta creada exitosamente!", Toast.LENGTH_LONG).show()

                    // Ir al inicio
                    val intent = Intent(this, InicioActivity::class.java)
                    intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
                    startActivity(intent)
                    finish()
                }
            }
        }

        findViewById<TextView>(R.id.tvIniciarSesion).setOnClickListener {
            startActivity(Intent(this, LoginActivity::class.java))
            finish()
        }
    }
}