package com.artech.domain

import java.time.LocalDate

data class InsurancePolicy(
    val id: Int,
    val name: String,
    val number: Int,
    val status: PolicyStatus,
    val nextPremiumDue: LocalDate?,
    val startDate: LocalDate,
    val maturityDate: LocalDate,
    val sumAssured: Int,
    val premiumFrequency: PolicyFrequency,
    val lastPremiumPaid: Int,
    val nextPremiumAmount: Int
)
