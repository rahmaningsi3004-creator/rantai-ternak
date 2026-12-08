package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.Image
import androidx.compose.foundation.horizontalScroll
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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.content.ConceptMapAndCasesContent
import com.example.ui.components.InfoBadge
import com.example.ui.components.RantaiTopBar
import com.example.ui.components.ResponsiveScreenContainer

@Composable
fun CaseStudiesScreen(
    completedCaseIds: Set<String>,
    savedNotes: Map<String, String>,
    onSaveNote: (String, String, String) -> Unit,
    onSavedSnackbar: (String) -> Unit,
    onBack: () -> Unit
) {
    val cases = ConceptMapAndCasesContent.caseStudies
    var selectedCaseIndex by remember { mutableIntStateOf(0) }
    val activeCase = cases[selectedCaseIndex]
    var noteInput by remember(activeCase.id, savedNotes) {
        mutableStateOf(savedNotes[activeCase.id] ?: "")
    }
    var showGuide by remember(activeCase.id) { mutableStateOf(false) }

    Scaffold(
        topBar = {
            RantaiTopBar(
                title = "Studi Kasus Agribisnis",
                subtitle = "Analisis Masalah Nyata Rantai Pasok",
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
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .horizontalScroll(rememberScrollState()),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        cases.forEachIndexed { idx, cs ->
                            FilterChip(
                                selected = selectedCaseIndex == idx,
                                onClick = { selectedCaseIndex = idx },
                                label = { Text("Kasus ${idx + 1}: ${cs.commodity}") }
                            )
                        }
                    }
                }
            }

            item {
                ResponsiveScreenContainer {
                    Image(
                        painter = painterResource(id = activeCase.imageRes),
                        contentDescription = activeCase.title,
                        contentScale = ContentScale.Crop,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(176.dp)
                            .clip(MaterialTheme.shapes.large)
                    )
                    Spacer(modifier = Modifier.height(10.dp))
                    InfoBadge(
                        text = if (completedCaseIds.contains(activeCase.id)) {
                            "${activeCase.commodity} • Analisis Tersimpan"
                        } else {
                            activeCase.commodity
                        },
                        isSuccess = completedCaseIds.contains(activeCase.id)
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = activeCase.title,
                        style = MaterialTheme.typography.headlineSmall
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = activeCase.contextSummary,
                        style = MaterialTheme.typography.bodyLarge
                    )
                }
            }

            // Alur Rantai Pasok Kasus
            item {
                ResponsiveScreenContainer {
                    Card(
                        colors = CardDefaults.cardColors(
                            containerColor = MaterialTheme.colorScheme.secondaryContainer
                        ),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(
                            modifier = Modifier.padding(14.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Text(
                                text = "Alur Pelaku pada Kasus Ini",
                                style = MaterialTheme.typography.titleSmall,
                                color = MaterialTheme.colorScheme.primary
                            )
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .horizontalScroll(rememberScrollState()),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                activeCase.chainFlow.forEachIndexed { idx, actor ->
                                    Surface(
                                        color = MaterialTheme.colorScheme.surface,
                                        shape = MaterialTheme.shapes.small
                                    ) {
                                        Text(
                                            text = actor,
                                            style = MaterialTheme.typography.labelMedium,
                                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                                        )
                                    }
                                    if (idx < activeCase.chainFlow.lastIndex) {
                                        Icon(
                                            imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                                            contentDescription = null,
                                            tint = MaterialTheme.colorScheme.primary,
                                            modifier = Modifier.padding(horizontal = 4.dp)
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }

            // Permasalahan, Penyebab, Dampak
            item {
                ResponsiveScreenContainer {
                    Card(
                        colors = CardDefaults.cardColors(
                            containerColor = MaterialTheme.colorScheme.errorContainer
                        ),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(
                            modifier = Modifier.padding(14.dp),
                            verticalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Text(
                                text = "Permasalahan Utama",
                                style = MaterialTheme.typography.titleSmall,
                                color = MaterialTheme.colorScheme.error
                            )
                            Text(text = activeCase.problem, style = MaterialTheme.typography.bodyMedium)
                        }
                    }
                    Spacer(modifier = Modifier.height(10.dp))
                    Card(
                        colors = CardDefaults.cardColors(
                            containerColor = MaterialTheme.colorScheme.surface
                        ),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(
                            modifier = Modifier.padding(14.dp),
                            verticalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Text(
                                text = "Akar Penyebab",
                                style = MaterialTheme.typography.titleSmall,
                                color = MaterialTheme.colorScheme.primary
                            )
                            activeCase.causes.forEach { c ->
                                Text("• $c", style = MaterialTheme.typography.bodyMedium)
                            }
                            Spacer(modifier = Modifier.height(6.dp))
                            Text(
                                text = "Dampak terhadap Usaha",
                                style = MaterialTheme.typography.titleSmall,
                                color = MaterialTheme.colorScheme.primary
                            )
                            activeCase.impacts.forEach { imp ->
                                Text("• $imp", style = MaterialTheme.typography.bodyMedium)
                            }
                        }
                    }
                }
            }

            // Pertanyaan Analisis & Jawaban Siswa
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
                            verticalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Text(
                                text = "Pertanyaan Analisis",
                                style = MaterialTheme.typography.titleMedium,
                                color = MaterialTheme.colorScheme.primary
                            )
                            activeCase.analysisQuestions.forEachIndexed { idx, q ->
                                Text(
                                    text = "${idx + 1}. $q",
                                    style = MaterialTheme.typography.bodyMedium,
                                    fontWeight = FontWeight.Medium
                                )
                            }

                            OutlinedTextField(
                                value = noteInput,
                                onValueChange = { noteInput = it },
                                label = { Text("Jawaban & Solusi Analisismu") },
                                placeholder = { Text("Tuliskan hasil analisismu di sini...") },
                                minLines = 4,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .testTag("case_note_input")
                            )

                            Button(
                                onClick = {
                                    onSaveNote(activeCase.id, activeCase.title, noteInput)
                                    onSavedSnackbar("Jawaban analisis studi kasus tersimpan di perangkat!")
                                },
                                enabled = noteInput.isNotBlank(),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .testTag("save_case_note_button")
                            ) {
                                Icon(imageVector = Icons.Filled.CheckCircle, contentDescription = null)
                                Spacer(modifier = Modifier.width(8.dp))
                                Text("Simpan Analisis Lokal")
                            }

                            OutlinedButton(
                                onClick = { showGuide = !showGuide },
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Icon(
                                    imageVector = if (showGuide) Icons.Filled.VisibilityOff else Icons.Filled.Visibility,
                                    contentDescription = null
                                )
                                Spacer(modifier = Modifier.width(8.dp))
                                Text(if (showGuide) "Sembunyikan Kunci Diskusi" else "Lihat Panduan Solusi Guru")
                            }

                            AnimatedVisibility(visible = showGuide) {
                                Surface(
                                    color = MaterialTheme.colorScheme.primaryContainer,
                                    shape = MaterialTheme.shapes.medium,
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Text(
                                        text = activeCase.discussionGuide,
                                        style = MaterialTheme.typography.bodyMedium,
                                        modifier = Modifier.padding(12.dp)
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
