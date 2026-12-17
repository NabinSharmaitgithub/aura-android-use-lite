package com.aura.aura_ui.voice

import org.junit.Assert.assertEquals
import org.junit.Test

class LocalVoicesTest {

    @Test
    fun `unknown or retired saved ids fall back to the default voice`() {
        assertEquals(LocalVoices.DEFAULT_ID, LocalVoices.byId("en-AU-NatashaNeural").id)
        assertEquals(LocalVoices.DEFAULT_ID, LocalVoices.byId(null).id)
        assertEquals(LocalVoices.all.size, LocalVoices.all.map { it.id }.toSet().size)
    }
}
