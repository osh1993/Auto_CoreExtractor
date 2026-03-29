package com.autocoreextractor.worker

import android.content.Context
import androidx.hilt.work.HiltWorker
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
import dagger.assisted.Assisted
import dagger.assisted.AssistedInject

@HiltWorker
class TranscriptionWorker @AssistedInject constructor(
    @Assisted private val context: Context,
    @Assisted params: WorkerParameters
) : CoroutineWorker(context, params) {

    override suspend fun doWork(): Result {
        val transcriptId = inputData.getLong("transcriptId", -1L)
        if (transcriptId == -1L) return Result.failure()
        
        // Stub: Pick Whisper or Gemini engine, run transcription
        // Stub: Update TranscriptEntity status to TRANSCRIBED
        return Result.success()
    }
}
