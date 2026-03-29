package com.autocoreextractor.data.local.entities

import androidx.room.Entity
import androidx.room.PrimaryKey
import androidx.room.ForeignKey
import androidx.room.Index

@Entity(
    tableName = "minutes",
    foreignKeys = [
        ForeignKey(
            entity = TranscriptEntity::class,
            parentColumns = ["id"],
            childColumns = ["transcriptId"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [Index("transcriptId")]
)
data class MeetingMinutesEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val transcriptId: Long,
    val markdownContent: String,
    val createdAt: Long = System.currentTimeMillis()
)
