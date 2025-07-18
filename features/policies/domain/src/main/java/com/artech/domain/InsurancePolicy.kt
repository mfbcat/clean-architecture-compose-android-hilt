package com.artech.domain

import java.time.LocalDate
import java.util.Date

data class InsurancePolicy(
    val id: Int,
    val name: String,
    val number: Int,
    val status: PolicyStatus,
    val nextPremiumDue: LocalDate?,
    val startDate: LocalDate,
    val maturityDate: LocalDate,
    val sumAssured: Int,
    val premiumFrequency: Int,
    val lastPremiumPaid: LocalDate?,
    val nextPremiumAmount: Int
)
