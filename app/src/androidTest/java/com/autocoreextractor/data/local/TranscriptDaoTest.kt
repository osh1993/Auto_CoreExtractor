package com.autocoreextractor.data.local

import android.content.Context
import androidx.room.Room
import androidx.test.core.app.ApplicationProvider
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.autocoreextractor.data.local.dao.TranscriptDao
import com.autocoreextractor.data.local.entities.MeetingMinutesEntity
import com.autocoreextractor.data.local.entities.TranscriptEntity
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class TranscriptDaoTest {

    private lateinit var db: AppDatabase
    private lateinit var transcriptDao: TranscriptDao

    @Before
    fun createDb() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        db = Room.inMemoryDatabaseBuilder(context, AppDatabase::class.java).build()
        transcriptDao = db.transcriptDao()
    }

    @After
    fun closeDb() {
        db.close()
    }

    @Test
    fun writeTranscriptAndReadInList() = runBlocking {
        val transcript = TranscriptEntity(fileName = "test.wav", localAudioPath = "/path/test.wav", status = "PENDING_STT")
        val id = transcriptDao.insertTranscript(transcript)

        val retrievedList = transcriptDao.getAllTranscripts().first()
        assertEquals(1, retrievedList.size)
        assertEquals("test.wav", retrievedList[0].fileName)
    }

    @Test
    fun writeMeetingMinutesAndRetrieveByTranscriptId() = runBlocking {
        val transcript = TranscriptEntity(fileName = "test.wav", localAudioPath = "/path/test.wav")
        val transcriptId = transcriptDao.insertTranscript(transcript)

        val minutes = MeetingMinutesEntity(transcriptId = transcriptId, markdownContent = "# Summary")
        transcriptDao.insertMeetingMinutes(minutes)

        val retrievedMinutes = transcriptDao.getMinutesForTranscript(transcriptId)
        assertNotNull(retrievedMinutes)
        assertEquals("# Summary", retrievedMinutes?.markdownContent)
    }
}
