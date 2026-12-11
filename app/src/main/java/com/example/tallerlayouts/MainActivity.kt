package com.example.tallerlayouts

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

/**
 * Botonera principal del taller: cada botón abre la ventana de un ejercicio.
 * Por ahora solo está implementado el Ejercicio 1 (LinearLayout).
 */
class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        findViewById<Button>(R.id.btnEjercicio1).setOnClickListener {
            startActivity(Intent(this, Ejercicio1Activity::class.java))
        }

        val pendientes = listOf(
            R.id.btnEjercicio2,
            R.id.btnEjercicio3,
            R.id.btnEjercicio4,
            R.id.btnEjercicio5
        )
        pendientes.forEach { id ->
            findViewById<Button>(id).setOnClickListener {
                Toast.makeText(this, R.string.proximamente, Toast.LENGTH_SHORT).show()
            }
        }
    }
}
