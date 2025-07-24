/*
 * Copyright 2022 The Android Open Source Project
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     https://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package com.artech.insurances

/**
 * Contract for information needed on every Insurance navigation destination
 */

sealed interface InsurancesDestination {
    val route: String
    val title: String
}

/**
 * Rally app navigation destinations
 */
data object Home : InsurancesDestination {
    override val route = "home"
    override val title = "Home"
}

data object Policies : InsurancesDestination {
    override val route = "policies"
    override val title = "My Policies"
}

data object Claims : InsurancesDestination {
    override val route = "claims"
    override val title = "Claims"
}

data object Profile : InsurancesDestination {
    override val route = "profile"
    override val title = "Profiles"
}

val insuranceAppScreens = listOf(Home, Policies, Claims, Profile)
