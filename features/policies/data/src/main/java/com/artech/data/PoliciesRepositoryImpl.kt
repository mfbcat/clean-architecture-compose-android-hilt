package com.artech.data

import com.artech.domain.InsurancePolicy
import com.artech.domain.PoliciesRepository
import com.artech.domain.PolicyFilter
import kotlinx.coroutines.flow.Flow

class PoliciesRepositoryImpl() : PoliciesRepository {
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

