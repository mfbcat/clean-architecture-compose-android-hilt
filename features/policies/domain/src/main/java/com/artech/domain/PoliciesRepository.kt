package com.artech.domain

import kotlinx.coroutines.flow.Flow

interface PoliciesRepository {
    fun getUserPolicies(userId: Int, filter: PolicyFilter? = null): Flow<List<InsurancePolicy>> //Return a list of policies
    fun countUserPolicies(userId: Int, filter: PolicyFilter? = null): Flow<List<InsurancePolicy>> //Return a list of policies
}