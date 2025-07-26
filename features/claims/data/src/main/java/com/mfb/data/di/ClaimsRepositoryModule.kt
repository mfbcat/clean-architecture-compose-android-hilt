package com.mfb.data.di

import com.mfb.data.ClaimsRepositoryDemoImpl
import com.mfb.data.ClaimsRepositoryImpl
import com.mfb.domain.ClaimsRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object ClaimsRepositoryModule {
    @Provides
    @Singleton
    fun provideClaimsRepository(): ClaimsRepository {

        val useDemoImpl = true

        return if (useDemoImpl) {
            ClaimsRepositoryDemoImpl()
        } else {
            ClaimsRepositoryImpl()
        }
    }
}