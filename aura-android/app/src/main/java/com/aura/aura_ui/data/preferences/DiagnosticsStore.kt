package com.aura.aura_ui.data.preferences

import android.content.Context
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

/**
 * AURA Lite: there is no Firebase project and nothing is reported anywhere,
 * so this switch is local-only and defaults to off. API preserved for the
 * Settings row.
 */
object DiagnosticsStore {
    private const val PREFS_NAME = "aura_settings"
    private const val KEY_ENABLED = "diagnostics_enabled"

    private val _enabled = MutableStateFlow(false)
    val enabled: StateFlow<Boolean> = _enabled.asStateFlow()

    private var hydrated = false

    fun hydrate(context: Context) {
        if (hydrated) return
        hydrated = true
        _enabled.value = prefs(context).getBoolean(KEY_ENABLED, false)
    }

    fun isEnabled(context: Context): Boolean {
        hydrate(context)
        return _enabled.value
    }

    fun setEnabled(context: Context, value: Boolean) {
        hydrated = true
        _enabled.value = value
        prefs(context).edit().putBoolean(KEY_ENABLED, value).apply()
    }

    private fun prefs(context: Context) =
        context.applicationContext.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
}
