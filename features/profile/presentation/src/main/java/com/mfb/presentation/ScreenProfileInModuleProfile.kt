/*
 * Copyright (c) Marc Farssac, 2025
 * marc.farssac@mfb.cat
 * https://www.mfb.cat
 *
 */

package com.mfb.presentation

import androidx.hilt.navigation.compose.hiltViewModel // For hiltViewModel()
import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import com.mfb.presentation.ui.DetailRow

@Composable
fun ScreenProfileInModuleProfile() {
    ScreenProfile(profileViewModel = hiltViewModel())
}

@Composable
fun ScreenProfile(profileViewModel: ProfileViewModel) {

    DetailRow(label = stringResource(R.string.screen_profile) + " in Module Profile", "")

}
