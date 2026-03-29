package com.autocoreextractor.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.autocoreextractor.data.local.entities.MeetingMinutesEntity
import com.autocoreextractor.data.local.entities.TranscriptEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface TranscriptDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertTranscript(transcript: TranscriptEntity): Long

    @Update
    suspend fun updateTranscript(transcript: TranscriptEntity)

    @Query("SELECT * FROM transcripts ORDER BY createdAt DESC")
    fun getAllTranscripts(): Flow<List<TranscriptEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertMeetingMinutes(minutes: MeetingMinutesEntity): Long

    @Query("SELECT * FROM minutes WHERE transcriptId = :transcriptId")
    suspend fun getMinutesForTranscript(transcriptId: Long): MeetingMinutesEntity?
}
