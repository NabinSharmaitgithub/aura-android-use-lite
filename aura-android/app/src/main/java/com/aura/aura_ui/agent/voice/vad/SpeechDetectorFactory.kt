package com.aura.aura_ui.agent.voice.vad

import android.content.Context

/**
 * Builds the app's speech detector. AURA Lite removes the Silero neural VAD
 * (ONNX); the RMS [EnergyScorer] with the legacy 1500 ms end-pointing window
 * is the detector. Signature kept for call sites and tests.
 */
object SpeechDetectorFactory {

    fun create(
        context: Context?,
        neuralScorerProvider: ((Context?) -> FrameScorer)? = null,
    ): SpeechSegmenter {
        val scorer = neuralScorerProvider?.let { runCatching { it(context) }.getOrNull() }
        return if (scorer != null) {
            SpeechSegmenter(scorer, SegmenterConfig())
        } else {
            SpeechSegmenter(EnergyScorer(), EnergyScorer.LEGACY_CONFIG)
        }
    }
}
