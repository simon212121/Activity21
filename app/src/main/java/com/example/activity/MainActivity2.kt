package com.example.activity

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import android.widget.TextView

class MainActivity2 : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main2)

        val nombre = intent.getStringExtra("nombre")
        val letras = intent.getStringExtra("letras")
        val numero = intent.getStringExtra("numero")

        findViewById<TextView>(R.id.textViewNombre).text = "Nombre: $nombre"
        findViewById<TextView>(R.id.textViewLetras).text = "Letras: $letras"
        findViewById<TextView>(R.id.textViewNumero).text = "Número: $numero"
    }
}