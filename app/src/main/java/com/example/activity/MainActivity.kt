package com.example.activity

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import android.content.Intent
import android.widget.Button
import android.widget.EditText

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val nombre = findViewById<EditText>(R.id.editTextNombre)
        val letras = findViewById<EditText>(R.id.editTextLetras)
        val numero = findViewById<EditText>(R.id.editTextNumero)
        val boton = findViewById<Button>(R.id.buttonContinuar)

        boton.setOnClickListener {
            val intent = Intent(this, MainActivity2::class.java)
            intent.putExtra("nombre", nombre.text.toString())
            intent.putExtra("Letras", letras.text.toString())
            intent.putExtra("numero", numero.text.toString())
            startActivity(intent)
        }
    }
}