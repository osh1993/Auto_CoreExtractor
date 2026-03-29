package com.autocoreextractor.presentation.dashboard

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.autocoreextractor.data.local.dao.TranscriptDao
import com.autocoreextractor.data.local.entities.TranscriptEntity
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class DashboardViewModel @Inject constructor(
    private val transcriptDao: TranscriptDao
) : ViewModel() {

    val transcripts: StateFlow<List<TranscriptEntity>> = transcriptDao.getAllTranscripts()
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    fun triggerMinutesGeneration(transcriptId: Long) {
        // Stub: Trigger WorkManager for MinutesGenerationWorker
    }
}
