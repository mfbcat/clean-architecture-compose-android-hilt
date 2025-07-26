package com.mfb.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.mfb.GetUserPoliciesUseCase
import com.mfb.CountUserPoliciesUseCase
import com.mfb.domain.InsurancePolicy
import com.mfb.domain.PolicyFilter
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ProfileViewModel @Inject constructor(
) : ViewModel() {
}