package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Analytics
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.content.VideosAndSimulationContent
import com.example.data.model.SimulationOption
import com.example.ui.components.RantaiTopBar
import com.example.ui.components.ResponsiveScreenContainer
import com.example.ui.theme.FarmGreen
import com.example.ui.theme.ForestGreen
import com.example.ui.theme.HarvestGold
import com.example.ui.theme.InfoTeal

@Composable
fun SimulationScreen(
    bestSimulationScore: Int?,
    onRecordSimulation: (Int) -> Unit,
    onBack: () -> Unit
) {
    val steps = VideosAndSimulationContent.simulationSteps
    var currentStepIndex by remember { mutableIntStateOf(0) }
    val selectedOptions = remember { mutableStateMapOf<String, SimulationOption>() }
    var showResults by remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            RantaiTopBar(
                title = "Simulasi Ayam Pedaging",
                subtitle = bestSimulationScore?.let { "Skor Efisiensi Terbaik: $it/100" }
                    ?: "Pengelolaan Rantai Pasok 1.000 Ekor",
                onBack = onBack
            )
        }
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            item {
                ResponsiveScreenContainer {
                    Card(
                        colors = CardDefaults.cardColors(
                            containerColor = MaterialTheme.colorScheme.tertiaryContainer
                        ),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Row(
                            modifier = Modifier.padding(12.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(
                                imageVector = Icons.Filled.Info,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.onTertiaryContainer
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = "Data biaya dan skenario pada simulasi ini bersifat contoh edukatif untuk melatih keputusan rantai pasok, bukan harga pasar aktual.",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onTertiaryContainer
                            )
                        }
                    }
                }
            }

            if (!showResults) {
                val step = steps[currentStepIndex]
                val currentChoice = selectedOptions[step.id]

                item {
                    ResponsiveScreenContainer {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "Keputusan ${step.stepNumber} dari ${steps.size}",
                                style = MaterialTheme.typography.labelLarge,
                                color = MaterialTheme.colorScheme.primary,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = step.stageTitle,
                                style = MaterialTheme.typography.labelMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                        Spacer(modifier = Modifier.height(6.dp))
                        LinearProgressIndicator(
                            progress = { (currentStepIndex + 1) / steps.size.toFloat() },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(8.dp)
                                .clip(RoundedCornerShape(50))
                        )
                    }
                }

                item {
                    ResponsiveScreenContainer {
                        Card(
                            colors = CardDefaults.cardColors(
                                containerColor = MaterialTheme.colorScheme.surface
                            ),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(
                                modifier = Modifier.padding(16.dp),
                                verticalArrangement = Arrangement.spacedBy(12.dp)
                            ) {
                                Text(
                                    text = step.stageTitle,
                                    style = MaterialTheme.typography.titleLarge,
                                    color = MaterialTheme.colorScheme.primary
                                )
                                Text(
                                    text = step.prompt,
                                    style = MaterialTheme.typography.bodyLarge,
                                    fontWeight = FontWeight.Medium
                                )

                                step.options.forEach { option ->
                                    val isSelected = currentChoice?.id == option.id
                                    Surface(
                                        color = if (isSelected) {
                                            MaterialTheme.colorScheme.primaryContainer
                                        } else {
                                            MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.55f)
                                        },
                                        shape = RoundedCornerShape(14.dp),
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .clip(RoundedCornerShape(14.dp))
                                            .clickable { selectedOptions[step.id] = option }
                                            .testTag("sim_option_${option.id}")
                                    ) {
                                        Row(
                                            modifier = Modifier.padding(12.dp),
                                            verticalAlignment = Alignment.Top
                                        ) {
                                            RadioButton(
                                                selected = isSelected,
                                                onClick = { selectedOptions[step.id] = option }
                                            )
                                            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                                Text(
                                                    text = option.title,
                                                    style = MaterialTheme.typography.titleSmall,
                                                    fontWeight = FontWeight.Bold
                                                )
                                                Text(
                                                    text = option.description,
                                                    style = MaterialTheme.typography.bodySmall,
                                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                                )
                                            }
                                        }
                                    }
                                }

                                AnimatedVisibility(visible = currentChoice != null) {
                                    currentChoice?.let { choice ->
                                        Surface(
                                            color = MaterialTheme.colorScheme.secondaryContainer,
                                            shape = RoundedCornerShape(12.dp),
                                            modifier = Modifier.fillMaxWidth()
                                        ) {
                                            Column(modifier = Modifier.padding(12.dp)) {
                                                Text(
                                                    text = "Dampak Keputusan:",
                                                    style = MaterialTheme.typography.labelLarge,
                                                    color = MaterialTheme.colorScheme.primary
                                                )
                                                Text(
                                                    text = choice.feedback,
                                                    style = MaterialTheme.typography.bodySmall
                                                )
                                                Spacer(modifier = Modifier.height(6.dp))
                                                Text(
                                                    text = "Efisiensi Biaya ${choice.costScore} • Waktu ${choice.timeScore} • Kualitas ${choice.qualityScore} • Keamanan Risiko ${choice.riskScore}",
                                                    style = MaterialTheme.typography.labelSmall,
                                                    color = MaterialTheme.colorScheme.onSecondaryContainer,
                                                    fontWeight = FontWeight.SemiBold
                                                )
                                            }
                                        }
                                    }
                                }

                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                                ) {
                                    if (currentStepIndex > 0) {
                                        OutlinedButton(
                                            onClick = { currentStepIndex-- },
                                            modifier = Modifier.weight(1f)
                                        ) {
                                            Text("Sebelumnya")
                                        }
                                    }
                                    Button(
                                        onClick = {
                                            if (currentStepIndex < steps.lastIndex) {
                                                currentStepIndex++
                                            } else {
                                                val avgScore = computeOverallEfficiency(selectedOptions.values)
                                                onRecordSimulation(avgScore)
                                                showResults = true
                                            }
                                        },
                                        enabled = currentChoice != null,
                                        modifier = Modifier
                                            .weight(1f)
                                            .testTag("sim_next_button")
                                    ) {
                                        Text(
                                            if (currentStepIndex < steps.lastIndex) "Lanjut" else "Lihat Hasil Analisis"
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            } else {
                val choices = steps.mapNotNull { selectedOptions[it.id] }
                val avgCost = choices.map { it.costScore }.average().toInt()
                val avgTime = choices.map { it.timeScore }.average().toInt()
                val avgQuality = choices.map { it.qualityScore }.average().toInt()
                val avgRisk = choices.map { it.riskScore }.average().toInt()
                val overallEfficiency = computeOverallEfficiency(choices)

                item {
                    ResponsiveScreenContainer {
                        Card(
                            colors = CardDefaults.cardColors(
                                containerColor = MaterialTheme.colorScheme.primaryContainer
                            ),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(
                                modifier = Modifier.padding(18.dp),
                                horizontalAlignment = Alignment.CenterHorizontally,
                                verticalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Filled.Analytics,
                                    contentDescription = null,
                                    tint = MaterialTheme.colorScheme.primary
                                )
                                Text(
                                    text = "Skor Efisiensi Usaha Rantai Pasok",
                                    style = MaterialTheme.typography.titleMedium
                                )
                                Text(
                                    text = "$overallEfficiency / 100",
                                    style = MaterialTheme.typography.displaySmall,
                                    color = MaterialTheme.colorScheme.primary,
                                    fontWeight = FontWeight.Bold
                                )
                                Text(
                                    text = when {
                                        overallEfficiency >= 85 -> "Sangat Efisien & Tangguh (Siap Terap)"
                                        overallEfficiency >= 70 -> "Cukup Baik (Perlu Optimalisasi Terfokus)"
                                        else -> "Rentan Pemborosan & Risiko Tinggi"
                                    },
                                    style = MaterialTheme.typography.labelLarge,
                                    color = MaterialTheme.colorScheme.onPrimaryContainer
                                )
                            }
                        }
                    }
                }

                // Visual Bar Chart using Canvas
                item {
                    ResponsiveScreenContainer {
                        Card(
                            colors = CardDefaults.cardColors(
                                containerColor = MaterialTheme.colorScheme.surface
                            ),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(
                                modifier = Modifier.padding(16.dp),
                                verticalArrangement = Arrangement.spacedBy(12.dp)
                            ) {
                                Text(
                                    text = "Grafik Kinerja 4 Pilar Rantai Pasok",
                                    style = MaterialTheme.typography.titleMedium
                                )
                                SimulationBarChart(
                                    metrics = listOf(
                                        Triple("Efisiensi Biaya", avgCost, ForestGreen),
                                        Triple("Ketepatan Waktu", avgTime, InfoTeal),
                                        Triple("Kualitas Produk", avgQuality, HarvestGold),
                                        Triple("Keamanan Risiko", avgRisk, FarmGreen)
                                    )
                                )
                            }
                        }
                    }
                }

                // Rekomendasi
                item {
                    ResponsiveScreenContainer {
                        Card(
                            colors = CardDefaults.cardColors(
                                containerColor = MaterialTheme.colorScheme.secondaryContainer
                            ),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(
                                modifier = Modifier.padding(16.dp),
                                verticalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Text(
                                    text = "Rekomendasi Perbaikan Manajerial",
                                    style = MaterialTheme.typography.titleMedium,
                                    color = MaterialTheme.colorScheme.primary
                                )
                                if (avgCost < 78) {
                                    Text("• Biaya: Pertimbangkan pembelian DOC & pakan kolektif melalui koperasi dan hindari penundaan panen lewat hari ke-35.", style = MaterialTheme.typography.bodySmall)
                                }
                                if (avgTime < 80) {
                                    Text("• Waktu: Siapkan stok pengaman pakan minimal 4 hari dan jadwalkan panen serta distribusi malam/subuh.", style = MaterialTheme.typography.bodySmall)
                                }
                                if (avgQuality < 80) {
                                    Text("• Kualitas: Pastikan RPA higienis, lakukan pendinginan (chilling 0–4 °C), kemasan vakum, dan armada berpendingin.", style = MaterialTheme.typography.bodySmall)
                                }
                                if (avgRisk < 80) {
                                    Text("• Risiko: Terapkan biosekuriti, kepadatan ideal (8–10 ekor/m²), vaksinasi terjadwal, dan recording harian.", style = MaterialTheme.typography.bodySmall)
                                }
                                if (avgCost >= 78 && avgTime >= 80 && avgQuality >= 80 && avgRisk >= 80) {
                                    Text("• Luar biasa! Seluruh keputusanmu dari hulu (bibit & pakan) hingga hilir (pengolahan ASUH, rantai dingin, & saluran pendek) sudah selaras dan efisien.", style = MaterialTheme.typography.bodyMedium)
                                }

                                Spacer(modifier = Modifier.height(6.dp))
                                Button(
                                    onClick = {
                                        selectedOptions.clear()
                                        currentStepIndex = 0
                                        showResults = false
                                    },
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .testTag("sim_retry_button")
                                ) {
                                    Icon(imageVector = Icons.Filled.Refresh, contentDescription = null)
                                    Spacer(modifier = Modifier.width(8.dp))
                                    Text("Ulangi Simulasi dengan Strategi Baru")
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

private fun computeOverallEfficiency(choices: Collection<SimulationOption>): Int {
    if (choices.isEmpty()) return 0
    val cost = choices.map { it.costScore }.average()
    val time = choices.map { it.timeScore }.average()
    val quality = choices.map { it.qualityScore }.average()
    val risk = choices.map { it.riskScore }.average()
    return ((cost * 0.25) + (time * 0.20) + (quality * 0.30) + (risk * 0.25)).toInt()
}

@Composable
private fun SimulationBarChart(
    metrics: List<Triple<String, Int, Color>>
) {
    val trackColor = MaterialTheme.colorScheme.surfaceVariant
    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
        metrics.forEach { (label, score, barColor) ->
            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(text = label, style = MaterialTheme.typography.bodySmall, fontWeight = FontWeight.Medium)
                    Text(
                        text = "$score/100",
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.primary,
                        fontWeight = FontWeight.Bold
                    )
                }
                Canvas(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(14.dp)
                ) {
                    drawRoundRect(
                        color = trackColor,
                        topLeft = Offset.Zero,
                        size = size,
                        cornerRadius = CornerRadius(12f, 12f)
                    )
                    val filledWidth = (size.width * (score.coerceIn(0, 100) / 100f))
                    drawRoundRect(
                        color = barColor,
                        topLeft = Offset.Zero,
                        size = Size(filledWidth, size.height),
                        cornerRadius = CornerRadius(12f, 12f)
                    )
                }
            }
        }
    }
}
