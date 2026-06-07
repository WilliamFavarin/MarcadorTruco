package com.cwbapphouse.marcadortruco

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.EditText
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class InformarJogadoresActivity : AppCompatActivity() {

    private lateinit var etNome1 : EditText
    private lateinit var etNome2 : EditText

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_informar_jogadores)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        etNome1 = findViewById(R.id.etNome1)
        etNome2 = findViewById(R.id.etNome2)
    }

    fun btnInformarJogadoresOnClick(view: View) {
        val intent = Intent(this, MainActivity::class.java)
        intent.putExtra("nome1", etNome1.text.toString())
        intent.putExtra("nome2", etNome2.text.toString())
        startActivity(intent)
    }
}