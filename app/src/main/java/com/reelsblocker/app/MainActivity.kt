package com.reelsblocker.app

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val botao = findViewById<TextView>(R.id.botaoContinuar)

        // O botão surge aos 2,5 s, em um fade de 2 s, como no vídeo
        botao.alpha = 0f
        botao.postDelayed({
            botao.visibility = View.VISIBLE
            botao.animate().alpha(1f).setDuration(2000).start()
        }, 2500)

        botao.setOnClickListener {
            startActivity(Intent(this, BloqueioActivity::class.java))
            finish()
        }
    }
}
