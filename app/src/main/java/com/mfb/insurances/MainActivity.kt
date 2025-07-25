/*
 * Copyright (c) Marc Farssac, 2025
 * marc.farssac@mfb.cat
 * https://www.mfb.cat
 *
 */

package com.mfb.insurances

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.mfb.insurances.R
import com.mfb.insurances.ui.BottomNavigationBar
import com.mfb.insurances.ui.theme.InsurancesTheme
import com.mfb.presentation.ScreenPoliciesInModulePolicies
import com.mfb.presentation.ui.DetailRow
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            InsuranceApp()
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun InsuranceApp() {

    InsurancesTheme {

        val navController = rememberNavController()
        val currentBackStack by navController.currentBackStackEntryAsState()
        val currentDestination = currentBackStack?.destination
        val currentScreen =
            insuranceAppScreens.find { it.route == currentDestination?.route } ?: Home

        Scaffold(
            topBar = {
                TopAppBar(
                    title = { Text("Insurances App | ${currentScreen.title}") },
                    navigationIcon = {
                        IconButton(onClick = { /* Handle navigation icon click */ }) {
                            Image(
                                painter = painterResource(id = R.drawable.logo),
                                contentDescription = stringResource(R.string.app_icon),
                                modifier = Modifier.size(48.dp)
                            )                        }
                    },
                )
            }, bottomBar = {
                BottomAppBar(
                    modifier = Modifier.height(120.dp)
                ) {
                    BottomNavigationBar(
                        navController = navController
                    )
                }
            }
        ) { innerPadding ->
            NavHost(
                navController = navController,
                startDestination = Home.route,
                modifier = Modifier.padding(innerPadding)
            ) {
                composable(route = Home.route) {
                    ScreenHome()
                }
                composable(route = Policies.route) {
                    ScreenPoliciesInModulePolicies()
                }
                composable(route = Claims.route) {
                    ScreenClaims()
                }
                composable(route = Profile.route) {
                    ScreenProfile()
                }
            }
        }
    }
}

@Composable
fun ScreenHome() {
    DetailRow(label = stringResource(R.string.screen_home), "")
}


@Composable
fun ScreenClaims() {
    DetailRow(label = stringResource(R.string.screen_claims), "")
}

@Composable
fun ScreenProfile() {
    DetailRow(label = stringResource(R.string.screen_profile), "")
}

@Preview(showBackground = true)
@Composable
fun ScreenHomePreview() {
    InsurancesTheme {
        ScreenHome()
    }
}

@Preview(showBackground = true)
@Composable
fun ScreenPoliciesPreview() {
    InsurancesTheme {
        ScreenPoliciesInModulePolicies()
    }
}

@Preview(showBackground = true)
@Composable
fun ScreenClaimsPreview() {
    InsurancesTheme {
        ScreenClaims()
    }
}

@Preview(showBackground = true)
@Composable
fun ScreenProfilePreview() {
    InsurancesTheme {
        ScreenProfile()
    }
}