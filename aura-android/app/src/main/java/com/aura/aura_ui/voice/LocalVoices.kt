package com.aura.aura_ui.voice

/**
 * Voice choices the user can pick. AURA Lite speaks with Android's built-in
 * TextToSpeech (no Piper downloads); [Voice.id] keeps its edge-tts form so
 * saved selections survive and `AuraTTSManager.voiceProfiles` can map each id
 * to a system voice.
 */
object LocalVoices {
    data class Voice(val id: String, val name: String, val accent: String, val gender: String)

    const val DEFAULT_ID = "en-US-AriaNeural"
    const val PREVIEW_TEXT = "Hi, I'm AURA. Tell me what you need and I'll take care of it."

    val all = listOf(
        Voice("en-US-AriaNeural", "Lessac", "American", "Female"),
        Voice("en-US-JennyNeural", "Amy", "American", "Female"),
        Voice("en-US-GuyNeural", "Ryan", "American", "Male"),
        Voice("en-US-ChristopherNeural", "Joe", "American", "Male"),
        Voice("en-GB-SoniaNeural", "Cori", "British", "Female"),
        Voice("en-GB-RyanNeural", "Alan", "British", "Male"),
    )

    fun byId(id: String?): Voice = all.firstOrNull { it.id == id } ?: all.first { it.id == DEFAULT_ID }
}
