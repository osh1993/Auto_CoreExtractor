package com.autocoreextractor.presentation.dashboard

import com.autocoreextractor.data.local.dao.TranscriptDao
import com.autocoreextractor.data.local.entities.TranscriptEntity
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.UnconfinedTestDispatcher
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test
import org.mockito.Mockito.mock
import org.mockito.Mockito.`when`

@OptIn(ExperimentalCoroutinesApi::class)
class DashboardViewModelTest {

    private val testDispatcher = UnconfinedTestDispatcher()
    private lateinit var transcriptDao: TranscriptDao
    private lateinit var viewModel: DashboardViewModel

    @Before
    fun setup() {
        Dispatchers.setMain(testDispatcher)
        transcriptDao = mock(TranscriptDao::class.java)
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun `transcripts flow emits data from DAO`() {
        val mockData = listOf(
            TranscriptEntity(1, "audio_1.wav", "/path/1", "PENDING_STT", 1000L),
            TranscriptEntity(2, "audio_2.wav", "/path/2", "COMPLETED", 2000L)
        )
        `when`(transcriptDao.getAllTranscripts()).thenReturn(flowOf(mockData))

        viewModel = DashboardViewModel(transcriptDao)

        assertEquals("ViewModel should emit exact same list fetched from DAO", mockData, viewModel.transcripts.value)
    }
}
