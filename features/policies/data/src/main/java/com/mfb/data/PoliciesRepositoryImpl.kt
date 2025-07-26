package com.mfb.data

import com.mfb.domain.InsurancePolicy
import com.mfb.domain.PoliciesRepository
import com.mfb.domain.PolicyFilter
import kotlinx.coroutines.flow.Flow

class PoliciesRepositoryImpl : PoliciesRepository {
    override fun getUserPolicies(userId: Int, filter: PolicyFilter?): Flow<List<InsurancePolicy>> {
         TODO("Not yet implemented")
    }

    override fun countUserPolicies(
        userId: Int,
        filter: PolicyFilter?
    ): Flow<List<InsurancePolicy>> {
        TODO("Not yet implemented")
    }

}

