package com.cwbapphouse.marcadortruco

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.cwbapphouse.marcadortruco.databinding.ActivityMainBinding

class HistoricoJogadasActivity : AppCompatActivity() {

    private lateinit var tvHistP1 : TextView
    private lateinit var tvHistP2 : TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_historico_jogadas)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        tvHistP1 = findViewById(R.id.tvHistP1)
        tvHistP2 = findViewById(R.id.tvHistP2)

        tvHistP1.text = intent.getStringExtra("hist1")
        tvHistP2.text = intent.getStringExtra("hist2")
    }

    fun btnHistoricoJogadasVoltarOnClick(view: View) {
        val intent = Intent(this, MainActivity::class.java)
        intent.putExtra("hist1", tvHistP1.text.toString())
        intent.putExtra("hist2", tvHistP2.text.toString())
        startActivity(intent)
    }
}