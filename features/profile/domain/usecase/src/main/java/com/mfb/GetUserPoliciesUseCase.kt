package com.mfb

import com.mfb.domain.InsurancePolicy
import com.mfb.domain.PoliciesRepository
import com.mfb.domain.PolicyFilter
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetUserPoliciesUseCase @Inject constructor(private val policiesRepository: PoliciesRepository) {
    operator fun invoke(userId: Int, filter: PolicyFilter? = null): Flow<List<InsurancePolicy>> {
        return policiesRepository.getUserPolicies(userId, filter)
    }
}