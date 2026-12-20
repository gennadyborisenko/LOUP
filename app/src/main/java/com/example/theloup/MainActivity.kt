package com.example.theloup

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.theloup.data.preferences.UserPreferences
import com.example.theloup.ui.components.BottomNavBar
import com.example.theloup.ui.navigation.NavGraph
import com.example.theloup.ui.screens.onboarding.OnboardingScreen
import com.example.theloup.ui.theme.TheLoupTheme
import dagger.hilt.android.AndroidEntryPoint
import javax.inject.Inject

@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    @Inject
    lateinit var userPreferences: UserPreferences

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            TheLoupTheme {
                var onboardingDone by remember {
                    mutableStateOf(userPreferences.isOnboardingDone())
                }
                if (onboardingDone) {
                    LoupAppRoot()
                } else {
                    OnboardingScreen(
                        onComplete = {
                            userPreferences.setOnboardingDone(true)
                            onboardingDone = true
                        }
                    )
                }
            }
        }
    }
}

private val mainRoutes = setOf(
    "dashboard", "calendar", "record", "competitions", "profile"
)

@Composable
fun LoupAppRoot() {
    val navController: NavHostController = rememberNavController()
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = backStackEntry?.destination?.route
    val showBottomBar = currentRoute in mainRoutes

    Scaffold(
        bottomBar = {
            if (showBottomBar) {
                BottomNavBar(
                    currentRoute = currentRoute,
                    onNavigate = { route ->
                        navController.navigate(route) {
                            popUpTo("dashboard") { saveState = true }
                            launchSingleTop = true
                            restoreState = true
                        }
                    }
                )
            }
        }
    ) { padding ->
        androidx.compose.foundation.layout.Box(
            modifier = if (showBottomBar) Modifier.padding(padding) else Modifier
        ) {
            NavGraph(navController = navController)
        }
    }
}

