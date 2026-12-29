package com.reelsblocker.app

import android.content.ComponentName
import android.content.Intent
import android.os.Bundle
import android.provider.Settings
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity

class BloqueioActivity : AppCompatActivity() {

    private val prefs by lazy { getSharedPreferences("reelsblocker", MODE_PRIVATE) }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_bloqueio)
        findViewById<ImageView>(R.id.interruptor).setOnClickListener { alternar() }
    }

    // Atualiza ao voltar das configurações do Android
    override fun onResume() {
        super.onResume()
        atualizarTela()
    }

    private fun alternar() {
        when {
            ligado() -> salvar(false)
            !prefs.getBoolean("consentimento", false) -> pedirConsentimento()
            else -> ativar()
        }
        atualizarTela()
    }

    private fun pedirConsentimento() {
        AlertDialog.Builder(this)
            .setTitle(R.string.aviso_titulo)
            .setMessage(R.string.aviso_texto)
            .setPositiveButton(R.string.aceito) { _, _ ->
                prefs.edit().putBoolean("consentimento", true).apply()
                ativar()
            }
            .setNegativeButton(R.string.agora_nao, null)
            .show()
    }

    private fun ativar() {
        salvar(true)
        if (!servicoHabilitado()) startActivity(Intent(Settings.ACTION_ACCESSIBILITY_SETTINGS))
        atualizarTela()
    }

    private fun salvar(valor: Boolean) = prefs.edit().putBoolean("ativado", valor).apply()

    private fun ligado() = prefs.getBoolean("ativado", false) && servicoHabilitado()

    private fun servicoHabilitado(): Boolean {
        val meu = ComponentName(this, ReelsService::class.java)
        val lista = Settings.Secure.getString(
            contentResolver, Settings.Secure.ENABLED_ACCESSIBILITY_SERVICES
        ) ?: return false
        return lista.split(':').any { ComponentName.unflattenFromString(it) == meu }
    }

    private fun atualizarTela() {
        val on = ligado()
        findViewById<ImageView>(R.id.cadeado).setImageResource(
            if (on) R.drawable.ic_cadeado_fechado else R.drawable.ic_cadeado_aberto
        )
        findViewById<ImageView>(R.id.interruptor).setImageResource(
            if (on) R.drawable.switch_ligado else R.drawable.switch_desligado
        )
        findViewById<TextView>(R.id.status).setText(
            if (on) R.string.bloqueio_ativado else R.string.bloqueio_desativado
        )
    }
}
