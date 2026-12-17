package com.aura.aura_ui

import android.app.Application
import com.aura.aura_ui.audio.RecordableVoiceStore
import dagger.hilt.android.HiltAndroidApp
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.launch

/**
 * AURA Lite application. No Firebase, no remote gate, no device registry,
 * no wake-word restart — local only.
 */
@HiltAndroidApp
class AuraApplication : Application() {

    override fun onCreate() {
        super.onCreate()
        com.aura.aura_ui.ui.theme.AppearanceStore.hydrate(this)
        instance = this
        com.aura.aura_ui.data.preferences.DiagnosticsStore.hydrate(this)
        // Hydrated here rather than lazily in composition: the audio players read it statically,
        // and a service-started process (boot, quick-settings tile) never runs a Compose screen.
        RecordableVoiceStore.hydrate(this)
        com.aura.aura_ui.data.preferences.ReadScreenImageStore.hydrate(this)
        val appScope = CoroutineScope(Dispatchers.IO + SupervisorJob())
        // Scheduled tasks and digests run from a periodic worker; enqueue it whichever way the
        // process came up, not only when the chat screen is opened.
        appScope.launch {
            runCatching { com.aura.aura_ui.agentcore.AgentCore.get(this@AuraApplication).start() }
        }
    }

    companion object {
        lateinit var instance: AuraApplication
            private set
    }
}
