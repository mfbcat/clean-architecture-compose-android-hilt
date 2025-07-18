package com.artech.insurances

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.artech.insurances.ui.BottomNavigationBar
import com.artech.insurances.ui.theme.InsurancesTheme
import com.artech.presentation.ScreenPoliciesInModulePolicies
import com.artech.presentation.ui.DetailRow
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
            topBar = { // Add topBar here
                TopAppBar(
                    title = { Text("Insurances App | $currentScreen") },
                    navigationIcon = {
                        IconButton(onClick = { /* Handle navigation icon click */ }) {
                            Image(
                                painter = painterResource(id = R.drawable.logo),
                                contentDescription = "App Icon",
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
    DetailRow(label = "Screen home", "")
}


@Composable
fun ScreenClaims() {
    DetailRow(label = "Screen claims", "")
}

@Composable
fun ScreenProfile() {
    DetailRow(label ="Screen profile", "")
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