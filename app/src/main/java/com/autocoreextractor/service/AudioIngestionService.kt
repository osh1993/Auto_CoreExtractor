package com.autocoreextractor.service

import android.app.Service
import android.content.Intent
import android.os.IBinder
import com.autocoreextractor.domain.audio.PlaudBleManager
import dagger.hilt.android.AndroidEntryPoint
import javax.inject.Inject

@AndroidEntryPoint
class AudioIngestionService : Service() {
    @Inject lateinit var plaudBleManager: PlaudBleManager

    override fun onBind(intent: Intent?): IBinder? = null

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        // Start Foreground Service logic
        plaudBleManager.connectToDevice("STUB_MAC")
        return START_STICKY
    }

    override fun onDestroy() {
        super.onDestroy()
        plaudBleManager.disconnect()
    }
}
