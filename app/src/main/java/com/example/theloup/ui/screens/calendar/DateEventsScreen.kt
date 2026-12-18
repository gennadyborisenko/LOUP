package com.example.theloup.ui.screens.calendar

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.example.theloup.ui.components.EventCard
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import java.util.Locale

/**
 * Экран событий конкретной даты (открывается кликом по дню в календаре).
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DateEventsScreen(
    navController: NavController,
    date: LocalDate,
    viewModel: CalendarViewModel = hiltViewModel()
) {
        // Синхронизируем выбранную дату с переданной из навигации (побочный эффект — в LaunchedEffect)
    androidx.compose.runtime.LaunchedEffect(date) {
        if (viewModel.selectedDate.value != date) {
            viewModel.selectDate(date)
        }
    }
    val events by viewModel.events.collectAsState()

    val formatter = DateTimeFormatter.ofPattern("d MMMM yyyy", Locale("ru"))

    Scaffold(
        topBar = {
            androidx.compose.material3.TopAppBar(
                title = {
                    Text(
                        text = date.format(formatter)
                            .replaceFirstChar { it.uppercase(Locale("ru")) },
                        fontWeight = FontWeight.Bold
                    )
                },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, "Назад")
                    }
                }
            )
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(events) { event ->
                EventCard(
                    event = event,
                    onDelete = { viewModel.deleteEvent(event) }
                )
            }
            if (events.isEmpty()) {
                item {
                    Column(modifier = Modifier.padding(top = 48.dp)) {
                        Text(
                            "В этот день событий нет",
                            style = MaterialTheme.typography.titleMedium
                        )
                        Text(
                            "Добавьте тренировку или соревнование через FAB на экране календаря",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.padding(top = 8.dp)
                        )
                    }
                }
            }
        }
    }
}
