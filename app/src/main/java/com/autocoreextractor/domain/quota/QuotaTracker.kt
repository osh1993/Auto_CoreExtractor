package com.autocoreextractor.domain.quota

import android.content.Context
import dagger.hilt.android.qualifiers.ApplicationContext
import javax.inject.Inject

class QuotaTracker @Inject constructor(
    @ApplicationContext private val context: Context
) {
    fun incrementUsage() {
        // Stub: Save +1 to DataStore
    }
    
    fun getUsageCount(): Int {
        // Stub: Read from DataStore
        return 0
    }
}
