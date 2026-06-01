package com.example.veterios

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        findViewById<com.google.android.material.button.MaterialButton>(R.id.btnIniciarSesion)
            .setOnClickListener {
                startActivity(Intent(this, LoginActivity::class.java))
            }

        findViewById<com.google.android.material.button.MaterialButton>(R.id.btnCrearCuenta)
            .setOnClickListener {
                startActivity(Intent(this, LoginActivity::class.java))
            }
    }
}