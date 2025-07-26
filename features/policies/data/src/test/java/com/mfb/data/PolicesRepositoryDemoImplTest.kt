package com.mfb.data

import com.mfb.domain.PolicyStatus
import com.mfb.data.PoliciesRepositoryDemoImpl
import org.junit.Test

import org.junit.Assert.*

import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking
import java.time.LocalDate

class PoliciesRepositoryDemoImplTest {

    @Test
    fun `getUserPolicies should return the hardcoded list of policies`() = runBlocking {
        // Arrange
        val repository = PoliciesRepositoryDemoImpl()
        val userId = 123 // Doesn't matter for this implementation
        val filter = null  // Doesn't matter for this implementation

        // Act
        val policiesFlow = repository.getUserPolicies(userId, filter)
        val policies = policiesFlow.first()

        // Assert
        assertEquals(3, policies.size)
        assertSame("Policy 1", policies[0].name)
        assertEquals("Policy 2", policies[1].name)
        assertEquals("Policy 3", policies[2].name)

        assertEquals(1, policies[0].number)
        assertEquals(2, policies[1].number)
        assertEquals(3, policies[2].number)

        assertEquals(PolicyStatus.ACTIVE, policies[0].status)
        assertEquals(PolicyStatus.LAPSED, policies[1].status)
        assertEquals(PolicyStatus.ACTIVE, policies[2].status)

        assertEquals(LocalDate.parse("2018-01-01"), policies[0].nextPremiumDue)
        assertEquals(LocalDate.parse("2018-02-02"), policies[1].nextPremiumDue)
        assertEquals(LocalDate.parse("2018-03-03"), policies[2].nextPremiumDue)
        // Add more assertions to check other properties as needed
    }

    @org.junit.Test
    fun `countUserPolicies should return the hardcoded list of policies`() = runBlocking {
        // Arrange
        val repository = PoliciesRepositoryDemoImpl()
        val userId = 123 // Doesn't matter for this implementation
        val filter = null  // Doesn't matter for this implementation

        // Act
        val policiesFlow = repository.countUserPolicies(userId, filter)
        val policies = policiesFlow.first()

        // Assert
        assertEquals(3, policies.size) // Check the number of policies
        assertEquals("Policy 1", policies[0].name)
        assertEquals("Policy 2", policies[1].name)
        assertEquals("Policy 3", policies[2].name)

        assertEquals(1, policies[0].number)
        assertEquals(2, policies[1].number)
        assertEquals(3, policies[2].number)

        assertEquals(PolicyStatus.ACTIVE, policies[0].status)
        assertEquals(PolicyStatus.LAPSED, policies[1].status)
        assertEquals(PolicyStatus.ACTIVE, policies[2].status)

        assertEquals(LocalDate.parse("2018-01-01"), policies[0].nextPremiumDue)
        assertEquals(LocalDate.parse("2018-02-02"), policies[1].nextPremiumDue)
        assertEquals(LocalDate.parse("2018-03-03"), policies[2].nextPremiumDue)
    }
}