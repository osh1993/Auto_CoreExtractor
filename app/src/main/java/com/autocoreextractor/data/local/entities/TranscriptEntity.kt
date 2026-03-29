package com.autocoreextractor.data.local.entities

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "transcripts")
data class TranscriptEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val fileName: String,
    val localAudioPath: String,
    val status: String = "PENDING_STT",
    val createdAt: Long = System.currentTimeMillis()
)
