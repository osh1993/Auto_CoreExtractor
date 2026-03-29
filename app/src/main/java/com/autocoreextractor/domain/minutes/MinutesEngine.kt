package com.autocoreextractor.domain.minutes

interface MinutesEngine {
    suspend fun generateMinutes(transcribedText: String, promptTemplate: String): String
}
