package com.example.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Assignment
import androidx.compose.material.icons.automirrored.filled.HelpOutline
import androidx.compose.material.icons.automirrored.filled.MenuBook
import androidx.compose.material.icons.filled.AccountTree
import androidx.compose.material.icons.filled.Analytics
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.DeleteOutline
import androidx.compose.material.icons.filled.EditNote
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.PlayCircle
import androidx.compose.material.icons.filled.Quiz
import androidx.compose.material.icons.filled.School
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.filled.Workspaces
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.content.ConceptMapAndCasesContent
import com.example.data.model.LocalLearningProgress
import com.example.ui.components.ResetProgressDialog
import com.example.ui.components.ResponsiveScreenContainer
import com.example.ui.components.SectionHeader
import com.example.ui.navigation.AppRoutes
import com.example.ui.theme.ForestGreen
import com.example.ui.theme.HarvestGold
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

private data class HomeMenuItem(
    val route: String,
    val title: String,
    val subtitle: String,
    val icon: ImageVector,
    val badge: String? = null,
    val testTag: String
)

@Composable
fun HomeScreen(
    progress: LocalLearningProgress,
    onNavigate: (String) -> Unit,
    onOpenShareDialog: () -> Unit,
    onResetProgress: () -> Unit
) {
    var showResetDialog by remember { mutableStateOf(false) }

    val menuItems = remember(progress) {
        listOf(
            HomeMenuItem(
                route = AppRoutes.MATERIALS,
                title = "Materi (6 Bab)",
                subtitle = "Hulu, budidaya, olahan, distribusi & efisiensi",
                icon = Icons.AutoMirrored.Filled.MenuBook,
                badge = "${progress.completedChapterIds.size}/6",
                testTag = "menu_materials"
            ),
            HomeMenuItem(
                route = AppRoutes.CONCEPT_MAP,
                title = "Peta Konsep",
                subtitle = "Diagram interaktif 7 tahap rantai pasok",
                icon = Icons.Filled.AccountTree,
                badge = "7 Tahap",
                testTag = "menu_concept_map"
            ),
            HomeMenuItem(
                route = AppRoutes.VIDEOS,
                title = "Video Belajar",
                subtitle = "6 kategori video komoditas ternak",
                icon = Icons.Filled.PlayCircle,
                badge = "YouTube",
                testTag = "menu_videos"
            ),
            HomeMenuItem(
                route = AppRoutes.SIMULATION,
                title = "Simulasi Usaha",
                subtitle = "Kelola rantai pasok ayam pedaging",
                icon = Icons.Filled.Analytics,
                badge = progress.bestSimulationScore?.let { "Skor $it" } ?: "Interaktif",
                testTag = "menu_simulation"
            ),
            HomeMenuItem(
                route = AppRoutes.CASE_STUDIES,
                title = "Studi Kasus",
                subtitle = "Ayam pedaging, sapi potong & telur",
                icon = Icons.Filled.Workspaces,
                badge = "${progress.completedCaseStudyIds.size}/3",
                testTag = "menu_case_studies"
            ),
            HomeMenuItem(
                route = AppRoutes.QUIZ,
                title = "Kuis (15 Soal)",
                subtitle = "Latihan acak + pembahasan langsung",
                icon = Icons.Filled.Quiz,
                badge = progress.bestQuizScore?.let { "Terbaik $it" } ?: "Acak",
                testTag = "menu_quiz"
            ),
            HomeMenuItem(
                route = AppRoutes.EVALUATION,
                title = "Evaluasi Akhir",
                subtitle = "20 soal bertingkat & nilai otomatis",
                icon = Icons.AutoMirrored.Filled.Assignment,
                badge = progress.bestEvaluationScore?.let { "Nilai $it" } ?: "20 Soal",
                testTag = "menu_evaluation"
            ),
            HomeMenuItem(
                route = AppRoutes.REFLECTION,
                title = "Refleksi",
                subtitle = "Catatan pemahaman & ide solusi",
                icon = Icons.Filled.EditNote,
                badge = if (progress.reflectionAnswers.values.any { it.isNotBlank() }) "Terisi" else null,
                testTag = "menu_reflection"
            ),
            HomeMenuItem(
                route = AppRoutes.CERTIFICATE,
                title = "Sertifikat PDF",
                subtitle = "Cetak & simpan bukti penyelesaian",
                icon = Icons.Filled.EmojiEvents,
                badge = "PDF",
                testTag = "menu_certificate"
            ),
            HomeMenuItem(
                route = AppRoutes.GUIDE_OBJECTIVES,
                title = "Panduan & Tujuan",
                subtitle = "Cara pakai & 7 indikator belajar",
                icon = Icons.AutoMirrored.Filled.HelpOutline,
                testTag = "menu_guide"
            )
        )
    }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            ResponsiveScreenContainer {
                // Hero Banner Card
                Card(
                    shape = MaterialTheme.shapes.large,
                    colors = CardDefaults.cardColors(containerColor = ForestGreen),
                    elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(164.dp)
                        ) {
                            Image(
                                painter = painterResource(id = R.drawable.img_hero_farm),
                                contentDescription = "Ilustrasi peternakan RANTAI TERNAK",
                                contentScale = ContentScale.Crop,
                                modifier = Modifier.fillMaxSize()
                            )
                            Box(
                                modifier = Modifier
                                    .fillMaxSize()
                                    .background(
                                        Brush.verticalGradient(
                                            colors = listOf(
                                                Color.Black.copy(alpha = 0.15f),
                                                ForestGreen.copy(alpha = 0.92f)
                                            )
                                        )
                                    )
                            )
                            Column(
                                modifier = Modifier
                                    .align(Alignment.BottomStart)
                                    .padding(16.dp)
                            ) {
                                Surface(
                                    color = HarvestGold,
                                    shape = RoundedCornerShape(50)
                                ) {
                                    Text(
                                        text = "AKSES TERBUKA • TANPA LOGIN",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = Color(0xFF1A241C),
                                        fontWeight = FontWeight.Bold,
                                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                                    )
                                }
                                Spacer(modifier = Modifier.height(8.dp))
                                Text(
                                    text = "Selamat Datang di RANTAI TERNAK",
                                    style = MaterialTheme.typography.headlineSmall,
                                    color = Color.White,
                                    fontWeight = FontWeight.Bold
                                )
                                Text(
                                    text = "Belajar Rantai Pasok, Membangun Agribisnis Ternak yang Efisien.",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = Color(0xFFE6F4EA)
                                )
                            }
                        }

                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(16.dp),
                            verticalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Text(
                                text = "Media belajar digital interaktif mata pelajaran Dasar-Dasar Agribisnis Ternak Kelas X Fase E SMK. Terbuka gratis untuk murid, guru, mahasiswa, dan calon wirausaha peternakan.",
                                style = MaterialTheme.typography.bodyMedium,
                                color = Color.White.copy(alpha = 0.92f)
                            )

                            Surface(
                                color = Color.White.copy(alpha = 0.12f),
                                shape = RoundedCornerShape(12.dp),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    modifier = Modifier.padding(12.dp)
                                ) {
                                    Icon(
                                        imageVector = Icons.Filled.School,
                                        contentDescription = null,
                                        tint = Color(0xFFFFE082),
                                        modifier = Modifier.size(22.dp)
                                    )
                                    Spacer(modifier = Modifier.width(10.dp))
                                    Column {
                                        Text(
                                            text = "Guru Mapel: RAHMA NINGSI, S.Pt.",
                                            style = MaterialTheme.typography.labelLarge,
                                            color = Color.White
                                        )
                                        Text(
                                            text = "SMK NEGERI 9 BONE",
                                            style = MaterialTheme.typography.labelSmall,
                                            color = Color(0xFFFFE082)
                                        )
                                    }
                                }
                            }

                            Button(
                                onClick = { onNavigate(AppRoutes.MATERIALS) },
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = HarvestGold,
                                    contentColor = Color(0xFF1A241C)
                                ),
                                shape = RoundedCornerShape(14.dp),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(50.dp)
                                    .testTag("start_learning_button")
                            ) {
                                Text(
                                    text = "MULAI BELAJAR",
                                    style = MaterialTheme.typography.labelLarge,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }
                    }
                }
            }
        }

        // Tujuan Pembelajaran Singkat
        item {
            ResponsiveScreenContainer {
                Card(
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.secondaryContainer
                    ),
                    shape = MaterialTheme.shapes.medium,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "Tujuan Pembelajaran Utama",
                                style = MaterialTheme.typography.titleSmall,
                                color = MaterialTheme.colorScheme.primary
                            )
                            TextButton(
                                onClick = { onNavigate(AppRoutes.GUIDE_OBJECTIVES) },
                                modifier = Modifier.testTag("view_objectives_button")
                            ) {
                                Text("7 Indikator →")
                            }
                        }
                        Text(
                            text = ConceptMapAndCasesContent.mainLearningObjective,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSecondaryContainer
                        )
                    }
                }
            }
        }

        // Progres Belajar Lokal
        item {
            ResponsiveScreenContainer {
                Card(
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.surface
                    ),
                    shape = MaterialTheme.shapes.medium,
                    elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column {
                                Text(
                                    text = "Progres Belajar Lokal",
                                    style = MaterialTheme.typography.titleMedium
                                )
                                Text(
                                    text = "Tersimpan otomatis di perangkat ini tanpa akun",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                            Surface(
                                color = MaterialTheme.colorScheme.primaryContainer,
                                shape = RoundedCornerShape(50)
                            ) {
                                Text(
                                    text = "${progress.overallReadinessPercent}%",
                                    style = MaterialTheme.typography.labelLarge,
                                    color = MaterialTheme.colorScheme.primary,
                                    fontWeight = FontWeight.Bold,
                                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 5.dp)
                                )
                            }
                        }

                        LinearProgressIndicator(
                            progress = { progress.overallReadinessPercent / 100f },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(8.dp)
                                .clip(RoundedCornerShape(50)),
                            color = MaterialTheme.colorScheme.primary,
                            trackColor = MaterialTheme.colorScheme.surfaceVariant
                        )

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            ProgressStatTile(
                                label = "Bab Selesai",
                                value = "${progress.completedChapterIds.size}/6",
                                modifier = Modifier.weight(1f)
                            )
                            ProgressStatTile(
                                label = "Kuis Terbaik",
                                value = progress.bestQuizScore?.toString() ?: "-",
                                modifier = Modifier.weight(1f)
                            )
                            ProgressStatTile(
                                label = "Evaluasi",
                                value = progress.bestEvaluationScore?.toString() ?: "-",
                                modifier = Modifier.weight(1f)
                            )
                            ProgressStatTile(
                                label = "Simulasi",
                                value = progress.bestSimulationScore?.toString() ?: "-",
                                modifier = Modifier.weight(1f)
                            )
                        }

                        if (progress.history.isNotEmpty()) {
                            val latest = progress.history.first()
                            val dateStr = remember(latest.timestampMillis) {
                                SimpleDateFormat("dd MMM, HH:mm", Locale("id", "ID"))
                                    .format(Date(latest.timestampMillis))
                            }
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Icon(
                                    imageVector = Icons.Filled.History,
                                    contentDescription = null,
                                    tint = MaterialTheme.colorScheme.onSurfaceVariant,
                                    modifier = Modifier.size(16.dp)
                                )
                                Spacer(modifier = Modifier.width(6.dp))
                                Text(
                                    text = "Terakhir: ${latest.activityLabel} — ${latest.detail} ($dateStr)",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                    maxLines = 1
                                )
                            }
                        }

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.End
                        ) {
                            TextButton(
                                onClick = { showResetDialog = true },
                                modifier = Modifier.testTag("reset_progress_button")
                            ) {
                                Icon(
                                    imageVector = Icons.Filled.DeleteOutline,
                                    contentDescription = null,
                                    tint = MaterialTheme.colorScheme.error,
                                    modifier = Modifier.size(16.dp)
                                )
                                Spacer(modifier = Modifier.width(4.dp))
                                Text(
                                    text = "Reset Progres",
                                    color = MaterialTheme.colorScheme.error
                                )
                            }
                        }
                    }
                }
            }
        }

        // Menu Pembelajaran Utama
        item {
            ResponsiveScreenContainer {
                SectionHeader(
                    title = "Menu Pembelajaran Interaktif",
                    subtitle = "Pilih fitur belajar sesuai kebutuhanmu"
                )
                Spacer(modifier = Modifier.height(10.dp))

                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    menuItems.chunked(2).forEach { pair ->
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            pair.forEach { item ->
                                MenuCard(
                                    item = item,
                                    onClick = { onNavigate(item.route) },
                                    modifier = Modifier.weight(1f)
                                )
                            }
                            if (pair.size == 1) {
                                Spacer(modifier = Modifier.weight(1f))
                            }
                        }
                    }
                }
            }
        }

        // Tombol Bagikan Aplikasi
        item {
            ResponsiveScreenContainer {
                Card(
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.tertiaryContainer
                    ),
                    shape = MaterialTheme.shapes.medium,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Text(
                            text = "Bagikan ke Teman & Rekan Guru",
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.onTertiaryContainer
                        )
                        Text(
                            text = "Bantu lebih banyak pelajar SMK memahami rantai pasok peternakan secara gratis tanpa login.",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onTertiaryContainer
                        )
                        OutlinedButton(
                            onClick = onOpenShareDialog,
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(48.dp)
                                .testTag("share_app_button")
                        ) {
                            Icon(
                                imageVector = Icons.Filled.Share,
                                contentDescription = null,
                                modifier = Modifier.size(18.dp)
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = "BAGIKAN APLIKASI RANTAI TERNAK",
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }
                Spacer(modifier = Modifier.height(12.dp))
            }
        }
    }

    if (showResetDialog) {
        ResetProgressDialog(
            onConfirmReset = {
                onResetProgress()
                showResetDialog = false
            },
            onDismiss = { showResetDialog = false }
        )
    }
}

@Composable
private fun ProgressStatTile(
    label: String,
    value: String,
    modifier: Modifier = Modifier
) {
    Surface(
        color = MaterialTheme.colorScheme.surfaceVariant,
        shape = RoundedCornerShape(12.dp),
        modifier = modifier
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.padding(vertical = 8.dp, horizontal = 4.dp)
        ) {
            Text(
                text = value,
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.primary,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = label,
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@Composable
private fun MenuCard(
    item: HomeMenuItem,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),
        shape = MaterialTheme.shapes.medium,
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
        modifier = modifier
            .clip(MaterialTheme.shapes.medium)
            .clickable(onClick = onClick)
            .testTag(item.testTag)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .size(40.dp)
                        .clip(CircleShape)
                        .background(MaterialTheme.colorScheme.primaryContainer),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = item.icon,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.size(22.dp)
                    )
                }
                if (item.badge != null) {
                    Surface(
                        color = MaterialTheme.colorScheme.secondaryContainer,
                        shape = RoundedCornerShape(50)
                    ) {
                        Text(
                            text = item.badge,
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.primary,
                            fontWeight = FontWeight.SemiBold,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                        )
                    }
                }
            }
            Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                Text(
                    text = item.title,
                    style = MaterialTheme.typography.titleSmall,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Text(
                    text = item.subtitle,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 2
                )
            }
        }
    }
}
