package com.autocoreextractor.data.stt

import com.autocoreextractor.domain.stt.STTEngine
import javax.inject.Inject

class WhisperEngineImpl @Inject constructor() : STTEngine {
    override suspend fun transcribe(audioFilePath: String): String {
        // Stub: JNI Call to whisper.cpp
        return "Offline Transcription Result Stub"
    }
}
