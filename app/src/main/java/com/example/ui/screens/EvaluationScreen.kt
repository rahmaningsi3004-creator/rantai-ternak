package com.example.ui.screens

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
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AssignmentTurnedIn
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.ErrorOutline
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
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.content.AssessmentContent
import com.example.data.model.QuestionDifficulty
import com.example.ui.components.RantaiTopBar
import com.example.ui.components.ResponsiveScreenContainer
import kotlin.math.roundToInt

@Composable
fun EvaluationScreen(
    bestEvaluationScore: Int?,
    onRecordEvaluation: (scorePercent: Int, correct: Int, total: Int) -> Unit,
    onOpenMaterials: () -> Unit,
    onOpenCertificate: () -> Unit,
    onBack: () -> Unit
) {
    val questions = AssessmentContent.evaluationQuestions
    var currentIndex by remember { mutableIntStateOf(0) }
    val selectedAnswers = remember { mutableStateMapOf<String, Int>() }
    var submitted by remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            RantaiTopBar(
                title = "Evaluasi Akhir (20 Soal)",
                subtitle = bestEvaluationScore?.let { "Nilai Terbaik: $it/100" }
                    ?: "Mudah 30% • Sedang 40% • Sulit 30%",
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
            if (!submitted) {
                val q = questions[currentIndex]
                val selected = selectedAnswers[q.id] ?: -1

                item {
                    ResponsiveScreenContainer {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "Soal ${currentIndex + 1} dari ${questions.size}",
                                style = MaterialTheme.typography.labelLarge,
                                color = MaterialTheme.colorScheme.primary,
                                fontWeight = FontWeight.Bold
                            )
                            Surface(
                                color = when (q.difficulty) {
                                    QuestionDifficulty.MUDAH -> MaterialTheme.colorScheme.primaryContainer
                                    QuestionDifficulty.SEDANG -> MaterialTheme.colorScheme.tertiaryContainer
                                    QuestionDifficulty.SULIT -> MaterialTheme.colorScheme.errorContainer
                                },
                                shape = RoundedCornerShape(50)
                            ) {
                                Text(
                                    text = "${q.difficulty.label} • ${q.topicTag}",
                                    style = MaterialTheme.typography.labelSmall,
                                    fontWeight = FontWeight.SemiBold,
                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                                )
                            }
                        }
                        Spacer(modifier = Modifier.height(6.dp))
                        LinearProgressIndicator(
                            progress = { (selectedAnswers.size) / questions.size.toFloat() },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(8.dp)
                                .clip(RoundedCornerShape(50))
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = "Terjawab ${selectedAnswers.size} dari ${questions.size} soal",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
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
                                    text = q.question,
                                    style = MaterialTheme.typography.titleMedium
                                )
                                q.options.forEachIndexed { idx, opt ->
                                    Surface(
                                        color = if (selected == idx) {
                                            MaterialTheme.colorScheme.primaryContainer
                                        } else {
                                            MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.55f)
                                        },
                                        shape = RoundedCornerShape(12.dp),
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .clip(RoundedCornerShape(12.dp))
                                            .clickable { selectedAnswers[q.id] = idx }
                                            .testTag("eval_option_$idx")
                                    ) {
                                        Row(
                                            verticalAlignment = Alignment.CenterVertically,
                                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 8.dp)
                                        ) {
                                            RadioButton(
                                                selected = selected == idx,
                                                onClick = { selectedAnswers[q.id] = idx }
                                            )
                                            Text(text = opt, style = MaterialTheme.typography.bodyMedium)
                                        }
                                    }
                                }

                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                                ) {
                                    if (currentIndex > 0) {
                                        OutlinedButton(
                                            onClick = { currentIndex-- },
                                            modifier = Modifier.weight(1f)
                                        ) {
                                            Text("Sebelumnya")
                                        }
                                    }
                                    Button(
                                        onClick = {
                                            if (currentIndex < questions.lastIndex) {
                                                currentIndex++
                                            } else {
                                                val correct = questions.count {
                                                    selectedAnswers[it.id] == it.correctIndex
                                                }
                                                val finalScore = ((correct.toDouble() / questions.size) * 100).roundToInt()
                                                onRecordEvaluation(finalScore, correct, questions.size)
                                                submitted = true
                                            }
                                        },
                                        enabled = selected >= 0,
                                        modifier = Modifier
                                            .weight(1f)
                                            .testTag("eval_next_button")
                                    ) {
                                        Text(
                                            if (currentIndex < questions.lastIndex) "Lanjut" else "Selesaikan & Hitung Nilai"
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            } else {
                val correctCount = questions.count { selectedAnswers[it.id] == it.correctIndex }
                val wrongCount = questions.size - correctCount
                val finalScore = ((correctCount.toDouble() / questions.size) * 100).roundToInt()
                val categoryLabel = when {
                    finalScore >= 90 -> "Sangat Baik (Mahir Rantai Pasok)"
                    finalScore >= 75 -> "Baik (Memenuhi Capaian Pembelajaran)"
                    finalScore >= 60 -> "Cukup (Perlu Penguatan Konsep)"
                    else -> "Perlu Bimbingan & Pendalaman Materi"
                }
                val recommendation = when {
                    finalScore >= 90 -> "Penguasaanmu sangat kuat! Lanjutkan membuat refleksi dan cetak sertifikat penyelesaian pembelajaranmu."
                    finalScore >= 75 -> "Pemahamanmu sudah baik. Tinjau kembali soal bertingkat Sulit pada pembahasan di bawah agar makin matang."
                    finalScore >= 60 -> "Pelajari ulang Bab 3 (FCR & Biosekuriti), Bab 4 (ASUH), dan Bab 6 (Efisiensi) lalu coba evaluasi ulang."
                    else -> "Disarankan membaca kembali Bab 1–6 dan mengeksplorasi Peta Konsep Interaktif sebelum mengulang Evaluasi Akhir."
                }

                item {
                    ResponsiveScreenContainer {
                        Card(
                            colors = CardDefaults.cardColors(
                                containerColor = MaterialTheme.colorScheme.primaryContainer
                            ),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(20.dp),
                                horizontalAlignment = Alignment.CenterHorizontally,
                                verticalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Filled.AssignmentTurnedIn,
                                    contentDescription = null,
                                    tint = MaterialTheme.colorScheme.primary
                                )
                                Text(
                                    text = "Nilai Evaluasi Akhir",
                                    style = MaterialTheme.typography.titleLarge
                                )
                                Text(
                                    text = "$finalScore / 100",
                                    style = MaterialTheme.typography.displaySmall,
                                    color = MaterialTheme.colorScheme.primary,
                                    fontWeight = FontWeight.Bold
                                )
                                Text(
                                    text = "Rumus: ($correctCount / ${questions.size}) × 100 = $finalScore",
                                    style = MaterialTheme.typography.labelMedium,
                                    color = MaterialTheme.colorScheme.onPrimaryContainer
                                )
                                Text(
                                    text = "Benar: $correctCount  •  Salah: $wrongCount",
                                    style = MaterialTheme.typography.bodyMedium,
                                    fontWeight = FontWeight.SemiBold
                                )
                                Surface(
                                    color = MaterialTheme.colorScheme.surface,
                                    shape = RoundedCornerShape(12.dp),
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Column(
                                        modifier = Modifier.padding(12.dp),
                                        verticalArrangement = Arrangement.spacedBy(4.dp)
                                    ) {
                                        Text(
                                            text = "Kategori: $categoryLabel",
                                            style = MaterialTheme.typography.titleSmall,
                                            color = MaterialTheme.colorScheme.primary
                                        )
                                        Text(
                                            text = "Rekomendasi: $recommendation",
                                            style = MaterialTheme.typography.bodySmall
                                        )
                                    }
                                }

                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    OutlinedButton(
                                        onClick = {
                                            selectedAnswers.clear()
                                            currentIndex = 0
                                            submitted = false
                                        },
                                        modifier = Modifier.weight(1f)
                                    ) {
                                        Icon(imageVector = Icons.Filled.Refresh, contentDescription = null)
                                        Spacer(modifier = Modifier.width(6.dp))
                                        Text("Ulangi")
                                    }
                                    Button(
                                        onClick = if (finalScore >= 60) onOpenCertificate else onOpenMaterials,
                                        modifier = Modifier.weight(1f)
                                    ) {
                                        Text(if (finalScore >= 60) "Buat Sertifikat" else "Baca Materi")
                                    }
                                }
                            }
                        }
                    }
                }

                item {
                    ResponsiveScreenContainer {
                        Text(
                            text = "Pembahasan Lengkap 20 Soal",
                            style = MaterialTheme.typography.titleMedium
                        )
                    }
                }

                itemsIndexed(questions, key = { _, it -> it.id }) { idx, q ->
                    val chosen = selectedAnswers[q.id] ?: -1
                    val isCorrect = chosen == q.correctIndex
                    ResponsiveScreenContainer {
                        Card(
                            colors = CardDefaults.cardColors(
                                containerColor = if (isCorrect) {
                                    MaterialTheme.colorScheme.secondaryContainer
                                } else {
                                    MaterialTheme.colorScheme.errorContainer
                                }
                            ),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(
                                modifier = Modifier.padding(14.dp),
                                verticalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Icon(
                                        imageVector = if (isCorrect) Icons.Filled.CheckCircle else Icons.Filled.ErrorOutline,
                                        contentDescription = null,
                                        tint = if (isCorrect) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.error
                                    )
                                    Spacer(modifier = Modifier.width(6.dp))
                                    Text(
                                        text = "No. ${idx + 1} (${q.difficulty.label} • ${q.topicTag})",
                                        style = MaterialTheme.typography.labelLarge,
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                                Text(text = q.question, style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.Medium)
                                Text(
                                    text = "Jawabanmu: ${q.options.getOrElse(chosen) { "-" }}",
                                    style = MaterialTheme.typography.bodySmall
                                )
                                if (!isCorrect) {
                                    Text(
                                        text = "Kunci Jawaban: ${q.options[q.correctIndex]}",
                                        style = MaterialTheme.typography.bodySmall,
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                                Text(
                                    text = "Pembahasan: ${q.explanation}",
                                    style = MaterialTheme.typography.bodySmall
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}
