package com.autocoreextractor.data.stt

import com.autocoreextractor.domain.stt.STTEngine
import javax.inject.Inject

class GeminiSTTEngineImpl @Inject constructor() : STTEngine {
    override suspend fun transcribe(audioFilePath: String): String {
        // Stub: Upload to Gemini API, process 429 backoff
        return "Cloud Transcription Result Stub"
    }
}
