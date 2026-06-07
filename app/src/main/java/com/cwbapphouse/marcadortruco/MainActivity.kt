package com.cwbapphouse.marcadortruco

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.cwbapphouse.marcadortruco.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding : ActivityMainBinding

    var ptosP1 : Int = 0
    var ptosP2 : Int = 0
    var histP1 : Int = 0
    var histP2 : Int = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)

        enableEdgeToEdge()
        setContentView(binding.main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        binding.tvP1Name.text = intent.getStringExtra("nome1")
        binding.tvP2Name.text = intent.getStringExtra("nome2")

        histP1 = intent.getStringExtra("hist1")?.toIntOrNull() ?: 0
        histP2 = intent.getStringExtra("hist2")?.toIntOrNull() ?: 0
    }

    fun btnP1_1OnClick(view: View) {
        ptosP1 = ptosP1 + 1
        binding.tvP1Pontos.text = ptosP1.toString()

        if (ptosP1 >= 12) {
            mostrarVitoria(binding.tvP1Name.text.toString(), 1)
        }
    }
    fun btnP1_3OnClick(view: View) {
        ptosP1 = ptosP1 + 3
        binding.tvP1Pontos.text = ptosP1.toString()

        if (ptosP1 >= 12) {
            mostrarVitoria(binding.tvP1Name.text.toString(), 1)
        }
    }
    fun btnP1_6OnClick(view: View) {
        ptosP1 = ptosP1 + 6
        binding.tvP1Pontos.text = ptosP1.toString()

        if (ptosP1 >= 12) {
            mostrarVitoria(binding.tvP1Name.text.toString(), 1)
        }
    }
    fun btnP1_9OnClick(view: View) {
        ptosP1 = ptosP1 + 9
        binding.tvP1Pontos.text = ptosP1.toString()

        if (ptosP1 >= 12) {
            mostrarVitoria(binding.tvP1Name.text.toString(), 1)
        }
    }
    fun btnP1_12OnClick(view: View) {
        ptosP1 = ptosP1 + 12
        binding.tvP1Pontos.text = ptosP1.toString()

        if (ptosP1 >= 12) {
            mostrarVitoria(binding.tvP1Name.text.toString(), 1)
        }
    }
    fun btnP2_1OnClick(view: View) {
        ptosP2 = ptosP2 + 1
        binding.tvP2Pontos.text = ptosP2.toString()

        if (ptosP2 >= 12) {
            mostrarVitoria(binding.tvP2Name.text.toString(), 1)
        }
    }
    fun btnP2_3OnClick(view: View) {
        ptosP2 = ptosP2 + 3
        binding.tvP2Pontos.text = ptosP2.toString()

        if (ptosP2 >= 12) {
            mostrarVitoria(binding.tvP2Name.text.toString(), 2)
        }
    }
    fun btnP2_6OnClick(view: View) {
        ptosP2 = ptosP2 + 6
        binding.tvP2Pontos.text = ptosP2.toString()

        if (ptosP2 >= 12) {
            mostrarVitoria(binding.tvP2Name.text.toString(), 2)
        }
    }
    fun btnP2_9OnClick(view: View) {
        ptosP2 = ptosP2 + 9
        binding.tvP2Pontos.text = ptosP2.toString()

        if (ptosP2 >= 12) {
            mostrarVitoria(binding.tvP2Name.text.toString(), 2)
        }
    }
    fun btnP2_12OnClick(view: View) {
        ptosP2 = ptosP2 + 12
        binding.tvP2Pontos.text = ptosP2.toString()

        if (ptosP2 >= 12) {
            mostrarVitoria(binding.tvP2Name.text.toString(), 2)
        }
    }
    fun btnHistJogadasOnClick(view: View) {
        val intent = Intent(this, HistoricoJogadasActivity::class.java)
        intent.putExtra("hist1", histP1.toString())
        intent.putExtra("hist2", histP2.toString())
        startActivity(intent)
    }
    fun btnZerarHistoricoOnClick(view: View) {
        ptosP1 = 0
        ptosP2 = 0
        histP1 = 0
        histP2 = 0
    }
    fun btnInformarNomesOnClick(view: View) {
        val intent = Intent(this, InformarJogadoresActivity::class.java)
        startActivity(intent)
    }

    private fun mostrarVitoria(vencedor: String, jogador:Int) {
        com.google.android.material.dialog.MaterialAlertDialogBuilder(this)
            .setTitle("Fim de Jogo")
            .setMessage("O jogador $vencedor venceu a partida!")
            .setPositiveButton("OK") { dialog, _ ->
                ptosP1 = 0
                ptosP2 = 0

                if (jogador == 1) {
                    histP1 = histP1 + 1
                } else {
                    histP2 = histP2 + 1
                }

                binding.tvP1Pontos.text = ptosP1.toString()
                binding.tvP2Pontos.text = ptosP2.toString()
                dialog.dismiss()
            }
            .setCancelable(false) // Impede fechar ao clicar fora
            .show()
    }
}