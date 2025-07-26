/*
 * Copyright (c) Marc Farssac, 2025
 * marc.farssac@mfb.cat
 * https://www.mfb.cat
 *
 */

package com.mfb

import com.mfb.domain.InsurancePolicy
import com.mfb.domain.PoliciesRepository
import javax.inject.Inject

class CountUserPoliciesUseCase @Inject constructor(private val policiesRepository: PoliciesRepository) {
    operator fun invoke(policies: List<InsurancePolicy>): Int {
        return policies.size
    }
}