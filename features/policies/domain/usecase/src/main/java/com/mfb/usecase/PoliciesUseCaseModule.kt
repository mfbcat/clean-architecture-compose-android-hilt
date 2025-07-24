package com.mfb.usecase

import com.mfb.CountUserPoliciesUseCase
import com.mfb.GetUserPoliciesUseCase
import com.mfb.domain.PoliciesRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.components.ViewModelComponent
import dagger.hilt.android.scopes.ViewModelScoped

@Module
@InstallIn(ViewModelComponent::class) // ViewModel scope
object PoliciesUseCaseModule {

    @Provides
    @ViewModelScoped
    fun provideCountUserPoliciesUseCase(bleRepository: PoliciesRepository): CountUserPoliciesUseCase {
        return CountUserPoliciesUseCase(bleRepository)
    }

    @Provides
    @ViewModelScoped
    fun provideGetUserPoliciesUseCase(bleRepository: PoliciesRepository): GetUserPoliciesUseCase {
        return GetUserPoliciesUseCase(bleRepository)
    }

}