package com.artech.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.artech.GetUserPoliciesUseCase
import com.artech.CountUserPoliciesUseCase
import com.artech.domain.InsurancePolicy
import com.artech.domain.PolicyFilter
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class PolicyViewModel @Inject constructor(
    private val getUserPoliciesUseCase: GetUserPoliciesUseCase,
    private val countUserPoliciesUseCase: CountUserPoliciesUseCase
) : ViewModel() {

    private val _policyCount = MutableStateFlow(0)
    private val _userPolicies = MutableStateFlow<List<InsurancePolicy>>(emptyList())
    val policyCount: StateFlow<Int> = _policyCount.asStateFlow()
    val userPolicies: StateFlow<List<InsurancePolicy>> = _userPolicies

    fun fetchPolicyCount(userId: Int, filter: PolicyFilter? = null) {
        viewModelScope.launch {
            getUserPoliciesUseCase(userId, filter)
                .map { policies -> countUserPoliciesUseCase(policies) }
                .collect { count -> _policyCount.value = count }
        }
    }

    fun fetchUserPolicies(userId: Int, filter: PolicyFilter? = null) {
        viewModelScope.launch {
            getUserPoliciesUseCase(userId, filter)
                .collect { policies -> _userPolicies.value = policies }
        }
    }

}