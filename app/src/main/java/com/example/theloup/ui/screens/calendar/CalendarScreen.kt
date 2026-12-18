package com.example.theloup.ui.screens.calendar

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.theloup.domain.model.Event
import com.example.theloup.domain.model.EventType
import com.example.theloup.ui.components.EventCard
import java.time.DayOfWeek
import java.time.LocalDate
import java.time.LocalTime
import java.time.format.DateTimeFormatter
import java.time.format.TextStyle
import java.util.Locale
import java.util.UUID

private val eventColors = mapOf(
    EventType.TRAINING to 0xFF2196F3.toInt(),
    EventType.COMPETITION to 0xFFF44336.toInt(),
    EventType.RECOVERY to 0xFF4CAF50.toInt(),
    EventType.REST to 0xFF9C27B0.toInt()
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CalendarScreen(
    navController: NavController,
    viewModel: CalendarViewModel = androidx.hilt.navigation.compose.hiltViewModel()
) {
    val allEvents by viewModel.allEvents.collectAsState()
    var currentMonth by remember { mutableStateOf(LocalDate.now().withDayOfMonth(1)) }
    var showAddDialog by remember { mutableStateOf(false) }
    var addDate by remember { mutableStateOf(LocalDate.now()) }

    val eventsByDay: Map<Int, List<Event>> = allEvents
        .filter { it.date.year == currentMonth.year && it.date.monthValue == currentMonth.monthValue }
        .groupBy { it.date.dayOfMonth }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = currentMonth.month
                            .getDisplayName(TextStyle.FULL_STANDALONE, Locale("ru"))
                            .replaceFirstChar { it.uppercase() } +
                            " ${currentMonth.year}",
                        fontWeight = FontWeight.Bold
                    )
                },
                actions = {
                    IconButton(onClick = { currentMonth = currentMonth.minusMonths(1) }) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, "Предыдущий месяц")
                    }
                    TextButton(onClick = { currentMonth = LocalDate.now().withDayOfMonth(1) }) {
                        Text("Сегодня")
                    }
                    IconButton(onClick = { currentMonth = currentMonth.plusMonths(1) }) {
                        Icon(
                            Icons.AutoMirrored.Filled.ArrowBack,
                            "Следующий месяц",
                            modifier = Modifier.rotateLikeNext()
                        )
                    }
                }
            )
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = {
                    viewModel.selectDate(LocalDate.now())
                    addDate = viewModel.selectedDate.value
                    showAddDialog = true
                }
            ) {
                Icon(Icons.Default.Add, "Добавить событие")
            }
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(horizontal = 12.dp)
        ) {
            // Дни недели
            Row(modifier = Modifier.fillMaxWidth()) {
                DayOfWeek.entries.forEach { dow ->
                    Text(
                        text = dow.getDisplayName(TextStyle.SHORT, Locale("ru")),
                        modifier = Modifier.weight(1f),
                        textAlign = TextAlign.Center,
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
            Spacer(Modifier.height(8.dp))

            // Сетка месяца
            val firstDow = currentMonth.dayOfWeek.value - 1 // Monday=0..Sunday=6
            val daysInMonth = currentMonth.lengthOfMonth()
            val cells = firstDow + daysInMonth
            val rows = (cells + 6) / 7
            val today = LocalDate.now()

            repeat(rows) { row ->
                Row(modifier = Modifier.fillMaxWidth()) {
                    repeat(7) { col ->
                        val dayIndex = row * 7 + col - firstDow + 1
                        Box(
                            modifier = Modifier
                                .weight(1f)
                                .aspectRatio(1f)
                                .clickable(enabled = dayIndex in 1..daysInMonth) {
                                    if (dayIndex in 1..daysInMonth) {
                                        val date = currentMonth.withDayOfMonth(dayIndex)
                                        viewModel.selectDate(date)
                                        navController.navigate("dateEvents/$date")
                                    }
                                },
                            contentAlignment = Alignment.Center
                        ) {
                            if (dayIndex in 1..daysInMonth) {
                                val hasEvents = eventsByDay.containsKey(dayIndex)
                                val isToday = currentMonth.withDayOfMonth(dayIndex) == today
                                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                    Text(
                                        text = "$dayIndex",
                                        style = MaterialTheme.typography.bodyMedium,
                                                                                fontWeight =
                                        if (isToday) FontWeight.Bold else FontWeight.Normal,
                                        color =
                                        if (isToday) MaterialTheme.colorScheme.onPrimary
                                        else MaterialTheme.colorScheme.onSurface,
                                        modifier = Modifier
                                            .size(28.dp)
                                            .clip(CircleShape)
                                            .background(
                                                if (isToday) MaterialTheme.colorScheme.primary
                                                else Color.Transparent
                                            )
                                            .wrapContentSize(Alignment.Center)
                                    )
                                    if (hasEvents) {
                                        Row(horizontalArrangement = Arrangement.spacedBy(2.dp)) {
                                            eventsByDay[dayIndex]!!.take(3).forEach { e ->
                                                Box(
                                                    modifier = Modifier
                                                        .size(5.dp)
                                                        .clip(CircleShape)
                                                        .background(Color(e.color))
                                                )
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }

            Spacer(Modifier.height(12.dp))

            // События выбранного дня (быстрый просмотр)
            val selectedDate by viewModel.selectedDate.collectAsState()
            val dayEvents by viewModel.events.collectAsState()
            Text(
                text = "Выбрано: ${selectedDate.format(DateTimeFormatter.ofPattern("d MMMM yyyy", Locale("ru")))}",
                style = MaterialTheme.typography.titleMedium,
                modifier = Modifier.padding(bottom = 8.dp)
            )
            LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                items(dayEvents) { event ->
                    EventCard(
                        event = event,
                        onDelete = { viewModel.deleteEvent(event) }
                    )
                }
                if (dayEvents.isEmpty()) {
                    item {
                        Card(modifier = Modifier.fillMaxWidth()) {
                            Text(
                                "Нет событий на этот день",
                                modifier = Modifier.padding(16.dp),
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
            }
        }
    }

    if (showAddDialog) {
        AddEventDialog(
            initialDate = addDate,
            onDismiss = { showAddDialog = false },
            onSave = { event ->
                viewModel.addEvent(event)
                showAddDialog = false
            }
        )
    }
}

@Composable
private fun AddEventDialog(
    initialDate: LocalDate,
    onDismiss: () -> Unit,
    onSave: (Event) -> Unit
) {
    var title by remember { mutableStateOf("") }
    var description by remember { mutableStateOf("") }
    var type by remember { mutableStateOf(EventType.TRAINING) }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Новое событие · $initialDate") },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                OutlinedTextField(
                    value = title,
                    onValueChange = { title = it },
                    label = { Text("Название") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )
                OutlinedTextField(
                    value = description,
                    onValueChange = { description = it },
                    label = { Text("Описание") },
                    modifier = Modifier.fillMaxWidth()
                )
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    EventType.entries.forEach { t ->
                        FilterChip(
                            selected = type == t,
                            onClick = { type = t },
                            label = {
                                Text(t.name.lowercase().replaceFirstChar { c -> c.uppercase() })
                            }
                        )
                    }
                }
            }
        },
        confirmButton = {
            Button(
                enabled = title.isNotBlank(),
                onClick = {
                    onSave(
                        Event(
                            id = UUID.randomUUID().toString(),
                            title = title.trim(),
                            description = description.trim(),
                            date = initialDate,
                            time = LocalTime.of(8, 0),
                            type = type,
                            color = eventColors[type] ?: 0xFF2196F3.toInt()
                        )
                    )
                }
            ) { Text("Сохранить") }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) { Text("Отмена") }
        }
    )
}

// --- маленькие помощники модификаторов ---

private fun Modifier.rotateLikeNext(): Modifier = this.rotate(180f)
