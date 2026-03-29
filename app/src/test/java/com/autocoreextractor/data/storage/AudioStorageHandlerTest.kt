package com.autocoreextractor.data.storage

import android.content.Context
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test
import org.mockito.Mockito.mock
import org.mockito.Mockito.`when`
import java.io.ByteArrayInputStream
import java.io.File
import java.nio.file.Files

class AudioStorageHandlerTest {

    private lateinit var context: Context
    private lateinit var storageHandler: AudioStorageHandler
    private lateinit var tempFilesDir: File

    @Before
    fun setup() {
        context = mock(Context::class.java)
        tempFilesDir = Files.createTempDirectory("test_files_dir").toFile()
        `when`(context.filesDir).thenReturn(tempFilesDir)

        storageHandler = AudioStorageHandler(context)
    }

    @Test
    fun `saveAudioFile successfully writes stream to local storage`() {
        val testData = "dummy audio content".toByteArray()
        val inputStream = ByteArrayInputStream(testData)
        
        val savedPath = storageHandler.saveAudioFile(inputStream, "test_audio.wav")
        
        val savedFile = File(savedPath)
        assertTrue("Saved file must exist", savedFile.exists())
        assertTrue("Saved file must be grouped in audio_cache", savedPath.contains("audio_cache"))
    }
}
