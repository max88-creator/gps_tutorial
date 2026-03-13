package com.max_grank.gps_tutorial.di

import com.max_grank.gps_tutorial.utils.TimerManager
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object MainModule {

    @Provides
    @Singleton
    fun provideTimeManager(): TimerManager {
        return TimerManager()
    }
}