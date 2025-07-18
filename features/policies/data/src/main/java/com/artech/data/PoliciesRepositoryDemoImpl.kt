package com.artech.data

import com.artech.domain.InsurancePolicy
import com.artech.domain.PoliciesRepository
import com.artech.domain.PolicyFilter
import com.artech.domain.PolicyFrequency
import com.artech.domain.PolicyStatus
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import java.time.LocalDate

class PoliciesRepositoryDemoImpl() : PoliciesRepository {

    // Hardcoded list of UserPolicies objects
    private val hardCodedUserPolicies = listOf(
        InsurancePolicy(
            id = 1,
            name = "Policy 1",
            number = 1,
            status = PolicyStatus.ACTIVE,
            nextPremiumDue = LocalDate.parse("2018-01-01"),
            startDate = LocalDate.parse("2018-12-12"),
            maturityDate = LocalDate.parse("2018-12-12"),
            sumAssured = 1_000,
            premiumFrequency = PolicyFrequency.YEARLY,
            lastPremiumPaid = 1_000,
            nextPremiumAmount = 1_000
        ),
        InsurancePolicy(
            id = 2,
            name = "Policy 2",
            number = 2,
            status = PolicyStatus.ACTIVE,
            nextPremiumDue = LocalDate.parse("2018-02-02"),
            startDate = LocalDate.parse("2018-12-12"),
            maturityDate = LocalDate.parse("2018-12-12"),
            sumAssured = 1_000,
            premiumFrequency = PolicyFrequency.YEARLY,
            lastPremiumPaid = 2_000,
            nextPremiumAmount = 2_000
        ),
        InsurancePolicy(
            id = 3,
            name = "Policy 3",
            number = 3,
            status = PolicyStatus.ACTIVE,
            nextPremiumDue = LocalDate.parse("2018-03-03"),
            startDate = LocalDate.parse("2018-12-12"),
            maturityDate = LocalDate.parse("2018-12-12"),
            sumAssured = 1_000,
            premiumFrequency = PolicyFrequency.YEARLY,
            lastPremiumPaid = 3_000,
            nextPremiumAmount = 3_000
        ),
    )

    override fun getUserPolicies(userId: Int, filter: PolicyFilter?): Flow<List<InsurancePolicy>> {
        return flow {
            // Emit the hardcoded list
            emit(hardCodedUserPolicies)
        }
    }

    override fun countUserPolicies(
        userId: Int,
        filter: PolicyFilter?
    ): Flow<List<InsurancePolicy>> {
        return flow {
            // Emit the hardcoded list
            emit(hardCodedUserPolicies)
        }
    }
}

