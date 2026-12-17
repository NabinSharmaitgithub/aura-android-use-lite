package com.aura.aura_ui.remote

import android.content.Context
import android.content.Intent
import com.aura.aura_ui.MainActivity
import kotlinx.coroutines.CoroutineScope

/**
 * AURA Lite: no remote gate exists, so nothing is ever shut down remotely.
 * [watch]/[shutDown]/[restore] are no-ops; [openBlockScreen] simply opens
 * the app. API preserved for entry points.
 */
object GateEnforcer {
    fun watch(context: Context, scope: CoroutineScope) = Unit
    fun shutDown(context: Context) = Unit
    fun restore(context: Context) = Unit

    fun openBlockScreen(context: Context) {
        runCatching {
            context.startActivity(
                Intent(context, MainActivity::class.java)
                    .addFlags(Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TOP),
            )
        }
    }
}
