package com.autocoreextractor.presentation.viewer

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.autocoreextractor.data.local.dao.TranscriptDao
import com.autocoreextractor.data.local.entities.MeetingMinutesEntity
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class MarkdownViewerViewModel @Inject constructor(
    private val transcriptDao: TranscriptDao,
    savedStateHandle: SavedStateHandle
) : ViewModel() {

    private val transcriptId: Long = savedStateHandle.get<Long>("transcriptId") ?: -1L
    
    private val _minutesContent = MutableStateFlow<MeetingMinutesEntity?>(null)
    val minutesContent: StateFlow<MeetingMinutesEntity?> = _minutesContent

    init {
        fetchMinutes()
    }

    private fun fetchMinutes() {
        if (transcriptId != -1L) {
            viewModelScope.launch {
                _minutesContent.value = transcriptDao.getMinutesForTranscript(transcriptId)
            }
        }
    }
}
