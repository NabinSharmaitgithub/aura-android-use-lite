package com.aura.aura_ui.voice.local

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.speech.RecognitionListener
import android.speech.RecognizerIntent
import android.speech.SpeechRecognizer
import android.util.Log
import com.aura.aura_ui.audio.AuraTTSManager
import com.aura.aura_ui.voice.LocalVoices
import com.aura.aura_ui.voice.VoiceIo
import kotlinx.coroutines.CoroutineScope

/**
 * On-phone ears and mouth ([VoiceIo]) — AURA Lite edition.
 *
 * Upstream used Moonshine (sherpa-onnx) for transcription and Piper for
 * speech. Lite removes both: Android's speech recogniser hears (offline when
 * the phone supports it) and Android TextToSpeech speaks. No model downloads.
 */
class LocalVoice(
    private val context: Context,
    private val scope: CoroutineScope,
    private val listener: VoiceIo.Listener,
) : VoiceIo {

    private val voice = LocalVoices.byId(
        context.getSharedPreferences("aura_voice_settings", Context.MODE_PRIVATE).getString("selected_voice_id", null),
    )
    private val systemTts by lazy { AuraTTSManager(context.applicationContext) }
    private var recognizer: RecognizerEars? = null

    @Volatile override var listening = false
        private set
    @Volatile override var speaking = false
        private set
    @Volatile private var closed = false

    override suspend fun open(): Boolean {
        if (!SpeechRecognizer.isRecognitionAvailable(context)) {
            listener.onTrouble("Speech recognition isn't available on this phone.")
            return false
        }
        return true
    }

    override fun listen(on: Boolean) {
        if (closed || on == listening) return
        listening = on
        if (on) {
            stopSpeaking() // the system recogniser cannot hear past AURA's voice
            recognizer = RecognizerEars(context, listener).also { it.start() }
        } else {
            recognizer?.stop()
            recognizer = null
        }
    }

    override fun say(text: String) {
        if (closed || text.isBlank()) return
        stopSpeaking()
        speaking = true
        val done = { completed: Boolean ->
            if (speaking) {
                speaking = false
                listener.onLevel(0f)
                listener.onSpoken(completed)
            }
        }
        listener.onSpeaking(text)
        systemTts.speak(text, voice.id) { done(true) }
    }

    override fun stopSpeaking() {
        if (!speaking) return
        speaking = false
        systemTts.stop()
        listener.onLevel(0f)
        listener.onSpoken(false)
    }

    override fun close() {
        if (closed) return
        closed = true
        listen(false)
        stopSpeaking()
        recognizer?.stop()
    }
}

/**
 * Android's speech recogniser as ears, (AURA Lite's ears). One utterance per
 * [start]; partial results are passed on as they come.
 * - Contract: main thread only inside; [start] and [stop] may be called from anywhere.
 */
private class RecognizerEars(private val context: Context, private val listener: VoiceIo.Listener) {
    private val main = Handler(Looper.getMainLooper())
    private var sr: SpeechRecognizer? = null

    fun start() = main.post {
        val r = runCatching { SpeechRecognizer.createSpeechRecognizer(context) }.getOrNull() ?: run {
            listener.onTrouble("Speech recognition isn't available on this phone.")
            return@post
        }
        sr = r
        r.setRecognitionListener(object : RecognitionListener {
            override fun onReadyForSpeech(params: Bundle?) {}
            override fun onBeginningOfSpeech() = listener.onUserSpeech(true)
            override fun onRmsChanged(rmsdB: Float) = listener.onLevel(((rmsdB + 2f) / 12f).coerceIn(0f, 1f))
            override fun onBufferReceived(buffer: ByteArray?) {}
            override fun onEndOfSpeech() = listener.onUserSpeech(false)
            override fun onError(error: Int) {
                listener.onLevel(0f)
                if (error != SpeechRecognizer.ERROR_NO_MATCH && error != SpeechRecognizer.ERROR_SPEECH_TIMEOUT) {
                    Log.w("RecognizerEars", "recogniser error $error")
                }
            }
            override fun onResults(results: Bundle?) {
                listener.onLevel(0f)
                results?.getStringArrayList(SpeechRecognizer.RESULTS_RECOGNITION)?.firstOrNull()
                    ?.takeIf { it.isNotBlank() }?.let(listener::onHeard)
            }
            override fun onPartialResults(partialResults: Bundle?) {
                partialResults?.getStringArrayList(SpeechRecognizer.RESULTS_RECOGNITION)?.firstOrNull()
                    ?.let(listener::onHearing)
            }
            override fun onEvent(eventType: Int, params: Bundle?) {}
        })
        r.startListening(
            Intent(RecognizerIntent.ACTION_RECOGNIZE_SPEECH)
                .putExtra(RecognizerIntent.EXTRA_LANGUAGE_MODEL, RecognizerIntent.LANGUAGE_MODEL_FREE_FORM)
                .putExtra(RecognizerIntent.EXTRA_PARTIAL_RESULTS, true)
                .putExtra(RecognizerIntent.EXTRA_PREFER_OFFLINE, true),
        )
    }

    fun stop() = main.post {
        sr?.let { runCatching { it.cancel(); it.destroy() } }
        sr = null
    }
}
