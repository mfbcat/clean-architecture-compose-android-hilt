/*
 * Copyright (c) Marc Farssac, 2025
 * marc.farssac@mfb.cat
 * https://www.mfb.cat
 *
 */

package com.mfb.presentation

import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import androidx.hilt.navigation.compose.hiltViewModel
import com.mfb.presentation.ui.DetailRow

@Composable
fun ScreenHomeInModuleHome() {
    ScreenHomeInModuleHome(homeViewModel = hiltViewModel())
}

@Composable
fun ScreenHomeInModuleHome(homeViewModel: HomeViewModel) {

    DetailRow(label = stringResource(R.string.screen_home) + " in Module Home", "")

}

