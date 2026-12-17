package com.aura.aura_ui.remote

/**
 * The outcome of checking the owner's remote controls against this build's version code.
 *
 * - AURA Lite: always [Allowed] (see RemoteGateManager); types kept for UI compatibility.
 * - Blocking states (`KillSwitchBlocked`, `VersionBlocked`) replace the app UI with
 *   `presentation/navigation/BlockScreen.kt` and stop the overlay from opening.
 */
sealed interface GateState {
    data object Allowed : GateState
    data class KillSwitchBlocked(val message: String) : GateState
    /** [apkUrl] is the direct APK link for the in-app install; blank means use [updateUrl]. */
    data class VersionBlocked(val message: String, val updateUrl: String, val apkUrl: String = "") : GateState
    /** [versionName], [notes] and [apkUrl] are blank when the owner has not set them. */
    data class UpdateAvailable(
        val updateUrl: String,
        val versionName: String = "",
        val notes: String = "",
        val apkUrl: String = "",
    ) : GateState
}

/**
 * Picks the [GateState] for the given inputs. Pure; covered by `GateStateTest`.
 *
 * - Contract: precedence is kill switch > version below `minSupportedVersionCode` >
 *   newer `latestVersionCode` available > allowed.
 * - `minSupportedVersionCode <= 0` disables the version floor.
 */
fun evaluateGate(
    currentVersionCode: Long,
    killSwitchEnabled: Boolean,
    killSwitchMessage: String,
    minSupportedVersionCode: Long,
    versionGateMessage: String,
    latestVersionCode: Long,
    updateUrl: String,
    latestVersionName: String = "",
    releaseNotes: String = "",
    apkUrl: String = "",
): GateState = when {
    killSwitchEnabled -> GateState.KillSwitchBlocked(killSwitchMessage)
    minSupportedVersionCode > 0L && currentVersionCode < minSupportedVersionCode ->
        GateState.VersionBlocked(versionGateMessage, updateUrl, apkUrl)
    latestVersionCode > currentVersionCode -> GateState.UpdateAvailable(updateUrl, latestVersionName, releaseNotes, apkUrl)
    else -> GateState.Allowed
}

/** True for states that must block the app: kill switch or version floor. */
fun GateState.isBlocking(): Boolean =
    this is GateState.KillSwitchBlocked || this is GateState.VersionBlocked

/** The message to show for a blocking state; null when the state doesn't block. */
fun GateState.blockMessageOrNull(): String? = when (this) {
    is GateState.KillSwitchBlocked -> message
    is GateState.VersionBlocked -> message
    else -> null
}

