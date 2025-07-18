package com.artech.data.di

import com.artech.data.PoliciesRepositoryDemoImpl
import com.artech.data.PoliciesRepositoryImpl
import com.artech.domain.PoliciesRepository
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