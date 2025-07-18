package com.artech

import com.artech.domain.InsurancePolicy
import com.artech.domain.PoliciesRepository
import com.artech.domain.PolicyFilter
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetUserPoliciesUseCase @Inject constructor(private val policiesRepository: PoliciesRepository) {
    operator fun invoke(userId: Int, filter: PolicyFilter? = null): Flow<List<InsurancePolicy>> {
        return policiesRepository.getUserPolicies(userId, filter)
    }
}