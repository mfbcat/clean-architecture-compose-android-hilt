package com.mfb.data.di

import com.mfb.data.HomeRepositoryDemoImpl
import com.mfb.data.HomeRepositoryImpl
import com.mfb.domain.HomeRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object HomeRepositoryModule {
    @Provides
    @Singleton
    fun provideHomeRepository(): HomeRepository {

        val useDemoImpl = true

        return if (useDemoImpl) {
            HomeRepositoryDemoImpl()
        } else {
            HomeRepositoryImpl()
        }
    }
}