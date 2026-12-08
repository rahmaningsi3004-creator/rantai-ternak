package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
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
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.RadioButton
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
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.content.AssessmentContent
import com.example.data.model.MultipleChoiceQuestion
import com.example.ui.components.RantaiTopBar
import com.example.ui.components.ResponsiveScreenContainer
import kotlin.math.roundToInt

@Composable
fun QuizScreen(
    bestQuizScore: Int?,
    onRecordQuiz: (scorePercent: Int, correct: Int, total: Int) -> Unit,
    onBack: () -> Unit
) {
    var seed by remember { mutableIntStateOf(0) }
    val questions: List<MultipleChoiceQuestion> = remember(seed) {
        AssessmentContent.quizQuestions.shuffled()
    }
    var currentIndex by remember(seed) { mutableIntStateOf(0) }
    var selectedOption by remember(seed, currentIndex) { mutableIntStateOf(-1) }
    var isAnswered by remember(seed, currentIndex) { mutableStateOf(false) }
    var correctCount by remember(seed) { mutableIntStateOf(0) }
    var isFinished by remember(seed) { mutableStateOf(false) }

    Scaffold(
        topBar = {
            RantaiTopBar(
                title = "Kuis Interaktif (15 Soal)",
                subtitle = bestQuizScore?.let { "Skor Terbaik: $it" } ?: "Latihan Acak + Pembahasan",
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
            if (!isFinished) {
                val q = questions[currentIndex]
                item {
                    ResponsiveScreenContainer {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(
                                text = "Soal ${currentIndex + 1} dari ${questions.size}",
                                style = MaterialTheme.typography.labelLarge,
                                color = MaterialTheme.colorScheme.primary,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = "${q.topicTag} • Benar: $correctCount",
                                style = MaterialTheme.typography.labelMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                        Spacer(modifier = Modifier.height(6.dp))
                        LinearProgressIndicator(
                            progress = { (currentIndex + 1) / questions.size.toFloat() },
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
                                    text = q.question,
                                    style = MaterialTheme.typography.titleMedium
                                )

                                q.options.forEachIndexed { idx, opt ->
                                    val bg = when {
                                        isAnswered && idx == q.correctIndex -> MaterialTheme.colorScheme.primaryContainer
                                        isAnswered && idx == selectedOption -> MaterialTheme.colorScheme.errorContainer
                                        selectedOption == idx -> MaterialTheme.colorScheme.secondaryContainer
                                        else -> MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.55f)
                                    }
                                    Surface(
                                        color = bg,
                                        shape = RoundedCornerShape(12.dp),
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .clip(RoundedCornerShape(12.dp))
                                            .clickable(enabled = !isAnswered) { selectedOption = idx }
                                            .testTag("quiz_option_$idx")
                                    ) {
                                        Row(
                                            verticalAlignment = Alignment.CenterVertically,
                                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 8.dp)
                                        ) {
                                            RadioButton(
                                                selected = selectedOption == idx,
                                                onClick = { if (!isAnswered) selectedOption = idx }
                                            )
                                            Text(
                                                text = opt,
                                                style = MaterialTheme.typography.bodyMedium
                                            )
                                        }
                                    }
                                }

                                if (!isAnswered) {
                                    Button(
                                        onClick = {
                                            isAnswered = true
                                            if (selectedOption == q.correctIndex) {
                                                correctCount++
                                            }
                                        },
                                        enabled = selectedOption >= 0,
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .testTag("quiz_check_button")
                                    ) {
                                        Text("Kirim Jawaban")
                                    }
                                } else {
                                    AnimatedVisibility(visible = true) {
                                        val right = selectedOption == q.correctIndex
                                        Surface(
                                            color = if (right) {
                                                MaterialTheme.colorScheme.primaryContainer
                                            } else {
                                                MaterialTheme.colorScheme.errorContainer
                                            },
                                            shape = RoundedCornerShape(12.dp),
                                            modifier = Modifier.fillMaxWidth()
                                        ) {
                                            Column(modifier = Modifier.padding(12.dp)) {
                                                Text(
                                                    text = if (right) "Jawaban Benar!" else "Kurang Tepat",
                                                    style = MaterialTheme.typography.titleSmall,
                                                    fontWeight = FontWeight.Bold
                                                )
                                                Spacer(modifier = Modifier.height(4.dp))
                                                Text(
                                                    text = q.explanation,
                                                    style = MaterialTheme.typography.bodySmall
                                                )
                                            }
                                        }
                                    }

                                    Button(
                                        onClick = {
                                            if (currentIndex < questions.lastIndex) {
                                                currentIndex++
                                            } else {
                                                val score = ((correctCount.toDouble() / questions.size) * 100).roundToInt()
                                                onRecordQuiz(score, correctCount, questions.size)
                                                isFinished = true
                                            }
                                        },
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .testTag("quiz_next_button")
                                    ) {
                                        Text(
                                            if (currentIndex < questions.lastIndex) "Soal Berikutnya" else "Selesaikan Kuis"
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            } else {
                val score = ((correctCount.toDouble() / questions.size) * 100).roundToInt()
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
                                    .padding(24.dp),
                                horizontalAlignment = Alignment.CenterHorizontally,
                                verticalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Filled.EmojiEvents,
                                    contentDescription = null,
                                    tint = MaterialTheme.colorScheme.primary
                                )
                                Text(
                                    text = "Hasil Kuis Interaktif",
                                    style = MaterialTheme.typography.titleLarge
                                )
                                Text(
                                    text = "$score",
                                    style = MaterialTheme.typography.displaySmall,
                                    color = MaterialTheme.colorScheme.primary,
                                    fontWeight = FontWeight.Bold
                                )
                                Text(
                                    text = "Benar: $correctCount dari ${questions.size} soal • Salah: ${questions.size - correctCount}",
                                    style = MaterialTheme.typography.bodyMedium
                                )
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Icon(
                                        imageVector = Icons.Filled.CheckCircle,
                                        contentDescription = null,
                                        tint = MaterialTheme.colorScheme.primary
                                    )
                                    Spacer(modifier = Modifier.width(6.dp))
                                    Text(
                                        text = "Skor tersimpan di perangkat",
                                        style = MaterialTheme.typography.labelMedium
                                    )
                                }
                                Spacer(modifier = Modifier.height(6.dp))
                                Button(
                                    onClick = { seed++ },
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .testTag("quiz_retry_button")
                                ) {
                                    Icon(imageVector = Icons.Filled.Refresh, contentDescription = null)
                                    Spacer(modifier = Modifier.width(8.dp))
                                    Text("Ulangi Kuis (Acak Ulang)")
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
