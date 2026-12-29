package com.reelsblocker.app

import android.accessibilityservice.AccessibilityService
import android.os.SystemClock
import android.util.Log
import android.view.accessibility.AccessibilityEvent

class ReelsService : AccessibilityService() {

    companion object {
        /** true = só registra no Logcat. no false ele ja começa a bloquear o insta */
        private const val SOMENTE_REGISTRAR = false
        private const val INTERVALO_MS = 1000L
        private const val MAX_VOLTAR = 2
        private const val TAG = "ReelsBlocker"
    }

    private var ultimaAcao = 0L
    private var tentativas = 0

    override fun onAccessibilityEvent(event: AccessibilityEvent) {
        if (event.packageName != DetectorReels.INSTAGRAM) return
        val prefs = getSharedPreferences("reelsblocker", MODE_PRIVATE)
        if (!prefs.getBoolean("ativado", false)) return

        val agora = SystemClock.elapsedRealtime()
        if (agora - ultimaAcao < INTERVALO_MS) return

        val raiz = rootInActiveWindow ?: return
        if (raiz.packageName != DetectorReels.INSTAGRAM) return

        val reel = DetectorReels.visualizadorAberto(raiz)

        if (SOMENTE_REGISTRAR) {
            ultimaAcao = agora
            Log.d(TAG, "Reel detectado=$reel abaReels=${DetectorReels.abaReelsSelecionada(raiz)}")
            Log.d(TAG, "IDs: ${DetectorReels.idsVisiveis(raiz).joinToString()}")
            return
        }

        if (!reel) {
            tentativas = 0
            return
        }

        ultimaAcao = agora
        if (tentativas < MAX_VOLTAR) {
            tentativas++
            performGlobalAction(GLOBAL_ACTION_BACK)
        } else if (DetectorReels.tocarAbaInicio(raiz)) {
            tentativas = 0
        }
    }

    override fun onInterrupt() {}
}
