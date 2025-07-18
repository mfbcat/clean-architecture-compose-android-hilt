/*
 * Copyright (c) Marc Farssac, 2025
 * marc.farssac@mfb.cat
 * https://www.mfb.cat
 *
 */

package com.artech

import com.artech.domain.InsurancePolicy
import com.artech.domain.PoliciesRepository
import javax.inject.Inject

class CountUserPoliciesUseCase @Inject constructor(private val policiesRepository: PoliciesRepository) {
    operator fun invoke(policies: List<InsurancePolicy>): Int {
        return policies.size
    }
}