package com.autocoreextractor.data.storage

import android.content.Context
import dagger.hilt.android.qualifiers.ApplicationContext
import java.io.File
import java.io.FileOutputStream
import java.io.InputStream
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class AudioStorageHandler @Inject constructor(
    @ApplicationContext private val context: Context
) {
    private val audioCacheDir: File = File(context.filesDir, "audio_cache").apply {
        if (!exists()) {
            mkdirs()
        }
    }

    /**
     * Saves audio input stream to the local audio_cache directory.
     * @return absolute path of the saved file
     */
    fun saveAudioFile(inputStream: InputStream, originalName: String): String {
        val safeFileName = "${System.currentTimeMillis()}_$originalName"
        val destinationFile = File(audioCacheDir, safeFileName)
        
        inputStream.use { input ->
            FileOutputStream(destinationFile).use { output ->
                input.copyTo(output)
            }
        }
        
        return destinationFile.absolutePath
    }
}
