package com.autocoreextractor.domain.audio

import kotlinx.coroutines.flow.Flow
import java.io.InputStream

interface PlaudBleManager {
    fun connectToDevice(macAddress: String)
    fun getDownloadStream(): Flow<Pair<String, InputStream>> // fileName and Stream
    fun disconnect()
}
