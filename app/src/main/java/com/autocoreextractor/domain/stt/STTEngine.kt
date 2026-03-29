package com.autocoreextractor.domain.stt

/**
 * Interface representing a Transcription Engine (Offline Whisper or Cloud Gemini STT)
 */
interface STTEngine {
    suspend fun transcribe(audioFilePath: String): String
}
