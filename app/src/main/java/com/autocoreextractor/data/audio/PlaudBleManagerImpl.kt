package com.autocoreextractor.data.audio

import com.autocoreextractor.domain.audio.PlaudBleManager
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.emptyFlow
import java.io.InputStream
import javax.inject.Inject

class PlaudBleManagerImpl @Inject constructor() : PlaudBleManager {
    override fun connectToDevice(macAddress: String) {
        // Stub: Wrapper for Plaud SDK connection
    }

    override fun getDownloadStream(): Flow<Pair<String, InputStream>> {
        // Stub: Listen to new audio files from the device
        return emptyFlow()
    }

    override fun disconnect() {
        // Stub: Disconnect device
    }
}
