package com.autocoreextractor.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import com.autocoreextractor.data.local.dao.TranscriptDao
import com.autocoreextractor.data.local.entities.MeetingMinutesEntity
import com.autocoreextractor.data.local.entities.TranscriptEntity

@Database(
    entities = [TranscriptEntity::class, MeetingMinutesEntity::class],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun transcriptDao(): TranscriptDao
}
