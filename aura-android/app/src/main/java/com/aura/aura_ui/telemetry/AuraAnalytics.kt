package com.aura.aura_ui.telemetry

import android.content.Context

/**
 * AURA Lite: analytics removed. Every entry point is a local no-op — nothing
 * leaves the device. API preserved so call sites stay unchanged.
 */
object AuraAnalytics {
    fun assistantOpened(context: Context, source: String) = Unit
    fun agentTask(
        context: Context,
        source: String,
        outcome: String,
        steps: Int,
        toolFailures: Int,
        durationMs: Long,
        failure: Throwable? = null,
    ) = Unit
    fun mcpSessionStarted(platform: String?) = Unit
    fun mcpToolCall() = Unit
    fun mcpSessionEnded() = Unit
    fun mcpPairing(approved: Boolean) = Unit
    fun onboardingStep(context: Context, step: Int) = Unit
    fun onboardingComplete(context: Context) = Unit
}
