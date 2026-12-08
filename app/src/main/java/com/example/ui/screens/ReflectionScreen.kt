package com.example.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.EditNote
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.content.AssessmentContent
import com.example.ui.components.RantaiTopBar
import com.example.ui.components.ResponsiveScreenContainer
import com.example.ui.components.SectionHeader

@Composable
fun ReflectionScreen(
    savedAnswers: Map<String, String>,
    onSaveReflections: (Map<String, String>) -> Unit,
    onSavedSnackbar: (String) -> Unit,
    onBack: () -> Unit
) {
    val prompts = AssessmentContent.reflectionPrompts
    val draftAnswers = remember(savedAnswers) {
        mutableStateMapOf<String, String>().apply {
            prompts.forEach { p -> put(p.id, savedAnswers[p.id] ?: "") }
        }
    }

    Scaffold(
        topBar = {
            RantaiTopBar(
                title = "Refleksi Pembelajaran",
                subtitle = "Catatan Pemahaman Pribadi (Lokal)",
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
                    SectionHeader(
                        title = "Refleksi Belajar Mandiri",
                        subtitle = "Tuliskan pemahaman dan gagasanmu setelah mempelajari RANTAI TERNAK",
                        icon = Icons.Filled.EditNote
                    )
                }
            }

            items(prompts, key = { it.id }) { prompt ->
                ResponsiveScreenContainer {
                    Card(
                        colors = CardDefaults.cardColors(
                            containerColor = MaterialTheme.colorScheme.surface
                        ),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(
                            modifier = Modifier.padding(16.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Text(
                                text = prompt.question,
                                style = MaterialTheme.typography.titleSmall,
                                fontWeight = FontWeight.SemiBold
                            )
                            OutlinedTextField(
                                value = draftAnswers[prompt.id] ?: "",
                                onValueChange = { draftAnswers[prompt.id] = it },
                                placeholder = { Text(prompt.hint) },
                                minLines = 3,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .testTag("reflection_input_${prompt.id}")
                            )
                        }
                    }
                }
            }

            item {
                ResponsiveScreenContainer {
                    Button(
                        onClick = {
                            onSaveReflections(draftAnswers.toMap())
                            onSavedSnackbar("Refleksi pembelajaran berhasil disimpan di perangkat!")
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(50.dp)
                            .testTag("save_reflection_button")
                    ) {
                        Icon(imageVector = Icons.Filled.CheckCircle, contentDescription = null)
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("Simpan Refleksi Pembelajaran", fontWeight = FontWeight.Bold)
                    }
                    Spacer(modifier = Modifier.height(12.dp))
                }
            }
        }
    }
}
