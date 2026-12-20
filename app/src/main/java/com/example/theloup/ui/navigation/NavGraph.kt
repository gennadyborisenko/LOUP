package com.example.theloup.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.example.theloup.ui.screens.activity.RecordActivityScreen
import com.example.theloup.ui.screens.calendar.CalendarScreen
import com.example.theloup.ui.screens.calendar.DateEventsScreen
import com.example.theloup.ui.screens.competitions.CompetitionsScreen
import com.example.theloup.ui.screens.dashboard.DashboardScreen
import com.example.theloup.ui.screens.map.MapScreen
import com.example.theloup.ui.screens.profile.ProfileScreen
import com.example.theloup.ui.screens.shoes.ShoesScreen
import com.example.theloup.ui.screens.wellbeing.WellbeingScreen
import java.time.LocalDate

object Routes {
    const val DASHBOARD = "dashboard"
    const val CALENDAR = "calendar"
    const val MAP = "map"
    const val COMPETITIONS = "competitions"
    const val PROFILE = "profile"
    const val SHOES = "shoes"
    const val WELLBEING = "wellbeing"
    const val RECORD = "record"
    const val DATE_EVENTS = "dateEvents/{date}"

    fun dateEvents(date: LocalDate) = "dateEvents/$date"
}

@Composable
fun NavGraph(navController: NavHostController) {
    NavHost(
        navController = navController,
        startDestination = Routes.DASHBOARD
    ) {
        composable(Routes.DASHBOARD) { DashboardScreen(navController) }
        composable(Routes.CALENDAR) { CalendarScreen(navController) }
        composable(Routes.MAP) { MapScreen(navController) }
        composable(Routes.COMPETITIONS) { CompetitionsScreen(navController) }
        composable(Routes.PROFILE) { ProfileScreen(navController) }
        composable(Routes.SHOES) { ShoesScreen(navController) }
        composable(Routes.WELLBEING) { WellbeingScreen(navController) }
        composable(Routes.RECORD) { RecordActivityScreen() }

        composable(
            route = Routes.DATE_EVENTS,
            arguments = listOf(navArgument("date") { type = NavType.StringType })
        ) { backStackEntry ->
            val date = backStackEntry.arguments?.getString("date")
                ?.let { runCatching { LocalDate.parse(it) }.getOrNull() }
                ?: LocalDate.now()
            DateEventsScreen(navController, date)
        }
    }
}

