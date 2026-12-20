package com.example.theloup.ui.screens.wellbeing

import androidx.compose.foundation.clickable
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
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Slider
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.example.theloup.domain.model.TrainingLoad
import com.example.theloup.domain.model.TrainingRecommendation
import kotlinx.coroutines.delay
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import java.util.Locale
import kotlin.math.roundToInt

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun WellbeingScreen(
    navController: NavController,
    viewModel: WellbeingViewModel = hiltViewModel()
) {
    val todayEntry by viewModel.todayEntry.collectAsState()
    val recommendation by viewModel.recommendation.collectAsState()
    val savedTick by viewModel.savedTick.collectAsState()

    var sleepHours by remember { mutableFloatStateOf(7f) }
    var sleepQuality by remember { mutableIntStateOf(3) }
    var energyLevel by remember { mutableIntStateOf(3) }
    var stressLevel by remember { mutableIntStateOf(2) }
    var muscleSoreness by remember { mutableIntStateOf(2) }
    var hasCold by remember { mutableStateOf(false) }
    var hasInjury by remember { mutableStateOf(false) }
    var injuryDescription by remember { mutableStateOf("") }
    var notes by remember { mutableStateOf("") }
    var showSaved by remember { mutableStateOf(false) }

    LaunchedEffect(todayEntry) {
        todayEntry?.let { entry ->
            sleepHours = entry.sleepHours
            sleepQuality = entry.sleepQuality
            energyLevel = entry.energyLevel
            stressLevel = entry.stressLevel
            muscleSoreness = entry.muscleSoreness
            hasCold = entry.hasCold
            hasInjury = entry.hasInjury
            injuryDescription = entry.injuryDescription
            notes = entry.notes
        }
    }

    LaunchedEffect(savedTick) {
        if (savedTick > 0) {
            showSaved = true
            delay(2_000)
            showSaved = false
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Самочувствие") },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, "Назад")
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Text(
                text = LocalDate.now().format(
                    DateTimeFormatter.ofPattern("d MMMM yyyy", Locale("ru"))
                ),
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            recommendation?.let { RecommendationCard(it) }

            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text("Сон", style = MaterialTheme.typography.titleMedium)
                    Text(
                        String.format(Locale.US, "%.1f ч", sleepHours),
                        color = MaterialTheme.colorScheme.primary,
                        fontWeight = FontWeight.SemiBold
                    )
                }
                Slider(
                    value = sleepHours,
                    onValueChange = { value ->
                        sleepHours = (value * 2f).roundToInt() / 2f
                    },
                    valueRange = 0f..12f
                )
            }

            RatingRow(
                label = "Качество сна",
                value = sleepQuality,
                onChange = { sleepQuality = it }
            )
            RatingRow(
                label = "Уровень энергии",
                value = energyLevel,
                onChange = { energyLevel = it }
            )
            RatingRow(
                label = "Уровень стресса",
                value = stressLevel,
                onChange = { stressLevel = it }
            )
            RatingRow(
                label = "Мышечная болезненность",
                value = muscleSoreness,
                onChange = { muscleSoreness = it }
            )

            CheckboxRow(
                label = "Есть признаки простуды",
                checked = hasCold,
                onCheckedChange = { hasCold = it }
            )
            CheckboxRow(
                label = "Есть травма или боль",
                checked = hasInjury,
                onCheckedChange = { hasInjury = it }
            )

            if (hasInjury) {
                OutlinedTextField(
                    value = injuryDescription,
                    onValueChange = { injuryDescription = it },
                    label = { Text("Что именно беспокоит") },
                    modifier = Modifier.fillMaxWidth()
                )
            }

            OutlinedTextField(
                value = notes,
                onValueChange = { notes = it },
                label = { Text("Заметки о самочувствии") },
                modifier = Modifier.fillMaxWidth(),
                minLines = 2
            )

            Button(
                onClick = {
                    viewModel.save(
                        sleepHours = sleepHours,
                        sleepQuality = sleepQuality,
                        energyLevel = energyLevel,
                        stressLevel = stressLevel,
                        muscleSoreness = muscleSoreness,
                        hasCold = hasCold,
                        hasInjury = hasInjury,
                        injuryDescription = injuryDescription,
                        notes = notes
                    )
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp)
            ) {
                Text(
                    text = "Сохранить самочувствие",
                    style = MaterialTheme.typography.titleMedium
                )
            }

            if (showSaved) {
                Text(
                    text = "Сохранено",
                    color = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.align(Alignment.CenterHorizontally)
                )
            }

            Spacer(Modifier.height(8.dp))
        }
    }
}

@Composable
private fun RecommendationCard(recommendation: TrainingRecommendation) {
    val colors = when (recommendation.load) {
        TrainingLoad.HIGH -> CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.primaryContainer,
            contentColor = MaterialTheme.colorScheme.onPrimaryContainer
        )
        TrainingLoad.MEDIUM -> CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.secondaryContainer,
            contentColor = MaterialTheme.colorScheme.onSecondaryContainer
        )
        TrainingLoad.LOW -> CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.tertiaryContainer,
            contentColor = MaterialTheme.colorScheme.onTertiaryContainer
        )
        TrainingLoad.REST -> CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.errorContainer,
            contentColor = MaterialTheme.colorScheme.onErrorContainer
        )
    }
    Card(colors = colors, modifier = Modifier.fillMaxWidth()) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = recommendation.load.label,
                        style = MaterialTheme.typography.labelLarge
                    )
                    Text(
                        text = recommendation.title,
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold
                    )
                }
                Text(
                    text = "${recommendation.score}/100",
                    style = MaterialTheme.typography.headlineMedium,
                    fontWeight = FontWeight.Bold
                )
            }
            Text(
                text = recommendation.advice,
                style = MaterialTheme.typography.bodyMedium
            )
        }
    }
}

@Composable
private fun RatingRow(
    label: String,
    value: Int,
    onChange: (Int) -> Unit
) {
    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
        Text(label, style = MaterialTheme.typography.titleMedium)
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            (1..5).forEach { rating ->
                FilterChip(
                    selected = value == rating,
                    onClick = { onChange(rating) },
                    label = { Text(rating.toString()) }
                )
            }
        }
    }
}

@Composable
private fun CheckboxRow(
    label: String,
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onCheckedChange(!checked) },
        verticalAlignment = Alignment.CenterVertically
    ) {
        Checkbox(checked = checked, onCheckedChange = onCheckedChange)
        Text(label, style = MaterialTheme.typography.bodyMedium)
    }
}
