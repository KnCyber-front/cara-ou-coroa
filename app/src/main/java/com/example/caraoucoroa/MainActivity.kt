package com.example.caraoucoroa  // altere para o nome do seu pacote

import android.annotation.SuppressLint
import android.os.Bundle
import android.view.animation.Animation
import android.view.animation.RotateAnimation
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import kotlin.random.Random

class MainActivity : AppCompatActivity() {

    private lateinit var imgMoeda: ImageView
    private lateinit var btnCara: Button
    private lateinit var btnCoroa: Button
    private lateinit var btnIniciar: Button
    private lateinit var tvResultado: TextView
    private lateinit var tvVitorias: TextView
    private lateinit var tvDerrotas: TextView

    private var escolhaUsuario: String = ""  // "cara" ou "coroa"
    private var vitorias = 0
    private var derrotas = 0
    private var girando = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        imgMoeda = findViewById(R.id.img_moeda)
        btnCara = findViewById(R.id.btn_cara)
        btnCoroa = findViewById(R.id.btn_coroa)
        btnIniciar = findViewById(R.id.btn_iniciar)
        tvResultado = findViewById(R.id.tv_resultado)
        tvVitorias = findViewById(R.id.tv_vitorias)
        tvDerrotas = findViewById(R.id.tv_derrotas)

        // Seleção de Cara ou Coroa
        btnCara.setOnClickListener {
            escolhaUsuario = "cara"
            btnCara.isEnabled = false
            btnCoroa.isEnabled = true
            btnIniciar.isEnabled = true
        }

        btnCoroa.setOnClickListener {
            escolhaUsuario = "coroa"
            btnCoroa.isEnabled = false
            btnCara.isEnabled = true
            btnIniciar.isEnabled = true
        }

        // Iniciar o jogo
        btnIniciar.setOnClickListener {
            if (escolhaUsuario.isNotEmpty() && !girando) {
                girarMoeda()
            }
        }
    }

    private fun girarMoeda() {
        girando = true
        btnIniciar.isEnabled = false
        tvResultado.text = ""

        // Animação de giro (3600 graus = 10 voltas completas)
        val rotate = RotateAnimation(
            0f, 3600f,
            Animation.RELATIVE_TO_SELF, 0.5f,
            Animation.RELATIVE_TO_SELF, 0.5f
        ).apply {
            duration = 2500
            fillAfter = true
        }

        rotate.setAnimationListener(object : Animation.AnimationListener {
            override fun onAnimationStart(animation: Animation?) {}

            @SuppressLint("SetTextI18n")
            override fun onAnimationEnd(animation: Animation?) {
                val resultado = if (Random.nextBoolean()) "cara" else "coroa"

                // Mostra o lado final
                if (resultado == "cara") {
                    imgMoeda.setImageResource(R.drawable.cara)
                } else {
                    imgMoeda.setImageResource(R.drawable.coroa)
                }

                // Verifica se ganhou
                if (resultado == escolhaUsuario) {
                    tvResultado.text = "🎉 Você GANHOU!"
                    vitorias++
                } else {
                    tvResultado.text = "😢 Você PERDEU!"
                    derrotas++
                }

                atualizarContadores()

                // Libera para jogar novamente
                girando = false
                btnIniciar.isEnabled = true
            }

            override fun onAnimationRepeat(animation: Animation?) {}
        })

        imgMoeda.startAnimation(rotate)
    }

    @SuppressLint("SetTextI18n")
    private fun atualizarContadores() {
        tvVitorias.text = "Vittoria: $vitorias"
        tvDerrotas.text = "Derrotas: $derrotas"
    }
}