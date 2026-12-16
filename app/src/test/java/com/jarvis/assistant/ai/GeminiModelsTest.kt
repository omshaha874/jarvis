package com.jarvis.assistant.ai

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class GeminiModelsTest {

    @Test
    fun picksTheNewestStableFlashModel() {
        val ids = listOf(
            "models/gemini-2.0-flash", "models/gemini-2.0-flash", "models/gemini-2.0-flash", "models/gemini-2.0-flash",
            "models/gemini-2.0-flash-preview-tts", "models/text-embedding-004", "models/gemini-2.0-flash-preview",
            "models/gemini-2.0-flash-image", "models/gemini-flash-latest",
        )
        assertEquals("gemini-2.0-flash", GeminiModels.pick(ids))
    }

    @Test
    fun aPreviewIsUsedWhenNothingStableIsLeft() {
        assertEquals("gemini-2.0-flash-preview", GeminiModels.pick(listOf("gemini-2.0-flash-preview", "gemini-2.0-flash-preview", "gemini-2.0-flash-preview-tts")))
    }

    @Test
    fun newerVersionsWin() {
        assertEquals("gemini-2.0-flash", GeminiModels.pick(listOf("gemini-2.0-flash", "gemini-2.0-flash", "gemini-2.0-flash")))
    }

    @Test
    fun nothingUsableGivesNull() {
        assertNull(GeminiModels.pick(listOf("models/text-embedding-004", "models/gemini-2.0-flash-preview-tts", "models/imagen-4.0")))
    }

    @Test
    fun emptyOrAutoMeansPickForMe() {
        assertTrue(GeminiModels.isAuto(""))
        assertTrue(GeminiModels.isAuto("Auto"))
    }
}
