package com.reelsblocker.app

import android.graphics.Rect
import android.view.accessibility.AccessibilityNodeInfo

/**
 * Regras de detecção. Os IDs pertencem ao Instagram e podem mudar.
 * CONFIRA NO SEU APARELHO pelo Logcat antes de ligar o bloqueio.
 */
object DetectorReels {
    const val INSTAGRAM = "com.instagram.android"

    private val IDS_VISUALIZADOR = listOf("$INSTAGRAM:id/clips_viewer_view_pager")
    private const val ID_ABA_REELS = "$INSTAGRAM:id/clips_tab"
    private const val ID_ABA_INICIO = "$INSTAGRAM:id/feed_tab"

    /** Critério principal: visualizador visível ocupando quase toda a altura. */
    fun visualizadorAberto(raiz: AccessibilityNodeInfo): Boolean {
        val tela = Rect().also { raiz.getBoundsInScreen(it) }
        return IDS_VISUALIZADOR.any { id ->
            raiz.findAccessibilityNodeInfosByViewId(id).any { no ->
                val area = Rect().also { no.getBoundsInScreen(it) }
                no.isVisibleToUser && area.height() >= tela.height() * 0.7
            }
        }
    }

    /** Sinal extra, usado só no registro. */
    fun abaReelsSelecionada(raiz: AccessibilityNodeInfo): Boolean =
        raiz.findAccessibilityNodeInfosByViewId(ID_ABA_REELS).any { it.isSelected }

    fun tocarAbaInicio(raiz: AccessibilityNodeInfo): Boolean =
        raiz.findAccessibilityNodeInfosByViewId(ID_ABA_INICIO)
            .any { it.performAction(AccessibilityNodeInfo.ACTION_CLICK) }

    /** Só IDs das views visíveis: nenhum texto ou mensagem é registrado. */
    fun idsVisiveis(no: AccessibilityNodeInfo, saida: MutableSet<String> = sortedSetOf()): Set<String> {
        if (no.isVisibleToUser) no.viewIdResourceName?.let { saida.add(it.substringAfter(":id/")) }
        for (i in 0 until no.childCount) no.getChild(i)?.let { idsVisiveis(it, saida) }
        return saida
    }
}
