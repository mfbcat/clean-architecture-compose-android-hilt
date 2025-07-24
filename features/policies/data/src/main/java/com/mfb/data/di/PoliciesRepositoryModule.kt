package com.mfb.data.di

import com.mfb.data.PoliciesRepositoryDemoImpl
import com.mfb.data.PoliciesRepositoryImpl
import com.mfb.domain.PoliciesRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object PoliciesRepositoryModule {
    @Provides
    @Singleton
    fun providePoliciesRepository(): PoliciesRepository {

        val useDemoImpl = true

        return if (useDemoImpl) {
            PoliciesRepositoryDemoImpl()
        } else {
            PoliciesRepositoryImpl()
        }
    }
}