package com.autocoreextractor.di

import com.autocoreextractor.data.audio.PlaudBleManagerImpl
import com.autocoreextractor.data.minutes.GeminiMinutesEngineImpl
import com.autocoreextractor.data.stt.WhisperEngineImpl
import com.autocoreextractor.domain.audio.PlaudBleManager
import com.autocoreextractor.domain.minutes.MinutesEngine
import com.autocoreextractor.domain.stt.STTEngine
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class PhaseModule {

    @Binds
    @Singleton
    abstract fun bindPlaudBleManager(impl: PlaudBleManagerImpl): PlaudBleManager

    @Binds
    @Singleton
    abstract fun bindSTTEngine(impl: WhisperEngineImpl): STTEngine

    @Binds
    @Singleton
    abstract fun bindMinutesEngine(impl: GeminiMinutesEngineImpl): MinutesEngine
}
