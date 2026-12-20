package com.example.theloup.ui.screens.dashboard

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.example.theloup.domain.model.ActivityType
import com.example.theloup.ui.components.EventCard
import com.example.theloup.ui.components.StatCard
import java.util.Locale
import kotlin.math.roundToInt

@Composable
fun DashboardScreen(
    navController: NavController,
    viewModel: DashboardViewModel = hiltViewModel()
) {
    val totalDistance by viewModel.totalDistance.collectAsState()
    val totalDuration by viewModel.totalDuration.collectAsState()
    val totalCalories by viewModel.totalCalories.collectAsState()
    val activityCount by viewModel.activityCount.collectAsState()
    val recentActivities by viewModel.recentActivities.collectAsState()
    val upcomingEvents by viewModel.upcomingEvents.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text("Привет, Волк! 🐺", style = MaterialTheme.typography.headlineMedium)
        Text(
            "Вот твоя сводка тренировок",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        Spacer(Modifier.height(4.dp))

        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            StatCard(
                title = "Общий объём",
                value = "%.1f".format(totalDistance / 1000.0),
                unit = "км",
                accent = MaterialTheme.colorScheme.primary,
                modifier = Modifier.weight(1f)
            )
            StatCard(
                title = "Время",
                value = formatHours(totalDuration),
                unit = "чч:мм",
                accent = Color(0xFF2196F3),
                modifier = Modifier.weight(1f)
            )
        }
        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            StatCard(
                title = "Калории",
                value = totalCalories.toString(),
                unit = "ккал",
                accent = Color(0xFFF44336),
                modifier = Modifier.weight(1f)
            )
            StatCard(
                title = "Тренировки",
                value = activityCount.toString(),
                unit = "шт",
                accent = Color(0xFF4CAF50),
                modifier = Modifier.weight(1f)
            )
        }

        Spacer(Modifier.height(8.dp))

        Text("Ближайшие события", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
        if (upcomingEvents.isEmpty()) {
            Text(
                "Пока ничего не запланировано — добавь в календаре",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        } else {
            upcomingEvents.forEach { event ->
                EventCard(event = event)
            }
        }

        Spacer(Modifier.height(8.dp))

        Text("Последние активности", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
        if (recentActivities.isEmpty()) {
            Text(
                "Нет записанных активностей. Нажми «Запись» на нижней панели.",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        } else {
            recentActivities.forEach { activity ->
                val km = activity.distance / 1000.0
                                val pace = if (km > 0.05) {
                    val secPerKm = (activity.duration / km).roundToInt()
                    "%d'%02d\"/км".format(secPerKm / 60, secPerKm % 60)
                } else "—"
                androidx.compose.material3.Card(modifier = Modifier.fillMaxWidth()) {
                    Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                        Text(
                            "${activity.type.label} · ${km.formatOne()} км",
                            fontWeight = FontWeight.SemiBold
                        )
                        Text(
                            "$pace · ${formatDuration(activity.duration)} · ${activity.calories} ккал",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }
        }

        // Пусто используем ActivityType, чтобы импорт не был лишним при расширении
        val types = ActivityType.entries.map { it.label }.joinToString(", ")
        Spacer(Modifier.height(16.dp))
        Text(
            "Доступные виды: $types",
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}

private fun formatHours(seconds: Long): String {
    val h = seconds / 3600
    val m = (seconds % 3600) / 60
    return "%d:%02d".format(h, m)
}

private fun formatDuration(seconds: Long): String {
    val h = seconds / 3600
    val m = (seconds % 3600) / 60
    val s = seconds % 60
    return if (h > 0) "%d:%02d:%02d".format(h, m, s) else "%02d:%02d".format(m, s)
}

private fun Double.formatOne(): String =
    String.format(Locale.US, "%.1f", this)

