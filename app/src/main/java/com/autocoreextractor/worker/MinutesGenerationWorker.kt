package com.autocoreextractor.worker

import android.content.Context
import androidx.hilt.work.HiltWorker
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
import dagger.assisted.Assisted
import dagger.assisted.AssistedInject

@HiltWorker
class MinutesGenerationWorker @AssistedInject constructor(
    @Assisted context: Context,
    @Assisted params: WorkerParameters
) : CoroutineWorker(context, params) {

    override suspend fun doWork(): Result {
        val transcriptId = inputData.getLong("transcriptId", -1L)
        if (transcriptId == -1L) return Result.failure()
        
        // Stub: Fetch TRANSCRIBED text, run GeminiMinutesEngine
        // Stub: Check QuotaTracker
        // Stub: Save to MeetingMinutesEntity
        return Result.success()
    }
}
