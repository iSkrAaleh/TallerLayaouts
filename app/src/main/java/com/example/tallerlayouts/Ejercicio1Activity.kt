package com.example.tallerlayouts

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity

/** Ejercicio 1: LinearLayout — Tarjeta de perfil. */
class Ejercicio1Activity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.ejercicio1)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
    }

    override fun onSupportNavigateUp(): Boolean {
        finish()
        return true
    }
}
