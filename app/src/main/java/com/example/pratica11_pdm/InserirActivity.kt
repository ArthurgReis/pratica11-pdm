package com.example.pratica11_pdm

import TarefaHelper
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class InserirActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_inserir)
        val helper = TarefaHelper(this)
        val btn = findViewById<Button>(R.id.btnSalvar)
        btn.setOnClickListener {
            val tarefa = Tarefa(
                descricao = findViewById<EditText>(R.id.edtDescricao).text.toString(),
                responsavel = findViewById<EditText>(R.id.edtResponsavel).text.toString(),
                status = findViewById<EditText>(R.id.edtStatus).text.toString().toInt()
            )
            helper.adicionarTarefa(tarefa)
            Toast.makeText(this, "Tarefa Salva!", Toast.LENGTH_SHORT).show()
            finish()
        }
    }
}