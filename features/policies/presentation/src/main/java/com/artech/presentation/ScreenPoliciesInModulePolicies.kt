package com.artech.presentation

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.hilt.navigation.compose.hiltViewModel // For hiltViewModel()
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.compose.LocalLifecycleOwner
import androidx.lifecycle.repeatOnLifecycle
import androidx.lifecycle.compose.currentStateAsState
import com.artech.domain.InsurancePolicy
import com.artech.domain.PolicyFilter
import com.artech.domain.PolicyStatus
import com.artech.presentation.ui.PolicyCard

@Composable
fun ScreenPoliciesInModulePolicies() {
    ScreenPolicies(policyViewModel = hiltViewModel())
}

@Composable
fun ScreenPolicies(policyViewModel: PolicyViewModel) {

    val lifecycleOwner = LocalLifecycleOwner.current
    val policyCount: Int by policyViewModel.policyCount.collectAsState()
    val userPolicies: List<InsurancePolicy> by policyViewModel.userPolicies.collectAsState()

    LaunchedEffect(key1 = lifecycleOwner.lifecycle.currentStateAsState().value) {
        // Optional: Only launch the effect when the lifecycle is at least STARTED
        lifecycleOwner.lifecycle.repeatOnLifecycle(Lifecycle.State.STARTED) {
            policyViewModel.fetchPolicyCount(1, PolicyFilter(PolicyStatus.ACTIVE))
            policyViewModel.fetchUserPolicies(1, PolicyFilter(PolicyStatus.ACTIVE))
        }
    }

    val scrollState = rememberScrollState()

    Box() {
        Column(modifier = Modifier
            .fillMaxSize()
            .padding(4.dp)
            .verticalScroll(scrollState)) {

            Text("There are $policyCount policies")

            if ((policyCount != 0) && (userPolicies.isNotEmpty())) {
                for (policy in userPolicies) {
                    PolicyCard(policy)
                }
            }
        }
    }
}