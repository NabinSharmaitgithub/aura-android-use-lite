package com.aura.aura_ui.remote

import android.content.Context
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import javax.inject.Inject
import javax.inject.Singleton

/** Update progress states, kept for BlockScreen/UpdateDialog compatibility. */
sealed interface UpdateProgress {
    data object Idle : UpdateProgress
    data object NeedsInstallPermission : UpdateProgress
    data class Downloading(val percent: Int?) : UpdateProgress
    data object WaitingForInstall : UpdateProgress
    data class Failed(val reason: String) : UpdateProgress
}

/**
 * AURA Lite: in-app APK self-update removed (no remote version feed).
 * Always idle; [install] reports that updates are manual in Lite.
 */
@Singleton
class AppUpdater @Inject constructor(
    @ApplicationContext private val context: Context,
) {
    private val _progress = MutableStateFlow<UpdateProgress>(UpdateProgress.Idle)
    val progress: StateFlow<UpdateProgress> = _progress.asStateFlow()

    suspend fun install(apkUrl: String) {
        _progress.value = UpdateProgress.Failed("AURA Lite updates manually — install the new APK yourself.")
    }

    fun reset() {
        _progress.value = UpdateProgress.Idle
    }
}
