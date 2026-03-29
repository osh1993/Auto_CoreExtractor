package com.autocoreextractor.data.minutes

import com.autocoreextractor.domain.minutes.MinutesEngine
import javax.inject.Inject

class GeminiMinutesEngineImpl @Inject constructor() : MinutesEngine {
    override suspend fun generateMinutes(transcribedText: String, promptTemplate: String): String {
        // Stub: Retrofit call to Gemini 2.5 Flash API with custom prompt
        return "# Meeting Summary\n\nGenerated Markdown Stub."
    }
}
