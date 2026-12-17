package com.aura.aura_ui.remote

import android.content.Context
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import javax.inject.Inject
import javax.inject.Singleton

/**
 * AURA Lite: the remote kill switch / version floor / per-device blocklist
 * (Firebase Remote Config + Firestore upstream) is removed. The gate is
 * always [GateState.Allowed] — the app never blocks itself waiting on a
 * server. API preserved so entry points keep their (now always-passing)
 * checks.
 */
@Singleton
class RemoteGateManager @Inject constructor(
    @ApplicationContext private val context: Context,
) {
    val gateState: StateFlow<GateState> = state

    /** No-op in Lite: there is nothing to fetch. */
    suspend fun refresh() = Unit

    companion object {
        private val _state = MutableStateFlow<GateState>(GateState.Allowed)
        val state: StateFlow<GateState> = _state.asStateFlow()
        val latestState: GateState get() = _state.value
        fun isBlocked(): Boolean = false
        fun blockMessage(): String? = null
        fun hydrate(context: Context) = Unit
    }
}
