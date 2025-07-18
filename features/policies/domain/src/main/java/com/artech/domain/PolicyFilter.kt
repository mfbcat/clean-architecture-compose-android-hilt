package com.artech.domain

import java.time.LocalDate

data class PolicyFilter(val status: PolicyStatus? = null, val startDate: LocalDate? = null, val endDate: LocalDate? = null) //A filter class

enum class PolicyStatus {
    ACTIVE, LAPSED
}

enum class PolicyFrequency {
    MONTHLY, YEARLY
}