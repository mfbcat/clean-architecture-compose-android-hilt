package com.mfb.data.di

import com.mfb.data.ProfileRepositoryDemoImpl
import com.mfb.data.ProfileRepositoryImpl
import com.mfb.domain.ProfileRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object ProfileRepositoryModule {
    @Provides
    @Singleton
    fun provideProfileRepository(): ProfileRepository {

        val useDemoImpl = true

        return if (useDemoImpl) {
            ProfileRepositoryDemoImpl()
        } else {
            ProfileRepositoryImpl()
        }
    }
}