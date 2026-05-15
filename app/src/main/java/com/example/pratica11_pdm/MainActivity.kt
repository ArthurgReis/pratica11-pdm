package com.example.pratica11_pdm

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import kotlin.jvm.java

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        val btnAdd = findViewById<Button>(R.id.btnCadastrar)
        val btnView = findViewById<Button>(R.id.btnVisualizar)
        btnAdd.setOnClickListener {
            val intent = Intent(this, InserirActivity::class.java)
            startActivity(intent)
        }
        btnView.setOnClickListener {
            val intent = Intent(this, VisualizarActivity::class.java)
            startActivity(intent)
        }
    }
}