package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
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
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.PictureAsPdf
import androidx.compose.material.icons.filled.Print
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.data.model.LocalLearningProgress
import com.example.ui.components.AppActionsHelper
import com.example.ui.components.RantaiTopBar
import com.example.ui.components.ResponsiveScreenContainer
import com.example.ui.theme.HarvestGold
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@Composable
fun CertificateScreen(
    progress: LocalLearningProgress,
    onSaveParticipantName: (String) -> Unit,
    onSnackbar: (String) -> Unit,
    onBack: () -> Unit
) {
    val context = LocalContext.current
    var nameInput by remember(progress.participantName) {
        mutableStateOf(progress.participantName)
    }

    val completionDate = remember {
        SimpleDateFormat("dd MMMM yyyy", Locale("id", "ID")).format(Date())
    }
    val completedSummary = remember(progress.completedChapterIds) {
        if (progress.completedChapterIds.size >= 6) {
            "Seluruh Bab 1–6 Alur Rantai Pasok Agribisnis Ternak"
        } else if (progress.completedChapterIds.isNotEmpty()) {
            "Dasar-Dasar Agribisnis Ternak (${progress.completedChapterIds.size} dari 6 Bab)"
        } else {
            "Pengenalan Alur Rantai Pasok Agribisnis Ternak"
        }
    }

    val certData = AppActionsHelper.CertificateData(
        participantName = nameInput.trim().ifBlank { "Peserta Belajar Mandiri" },
        completedModulesSummary = completedSummary,
        completionDateText = completionDate,
        evalScore = progress.bestEvaluationScore
    )

    Scaffold(
        topBar = {
            RantaiTopBar(
                title = "Sertifikat Digital",
                subtitle = "Cetak & Simpan PDF Tanpa Login",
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
                            containerColor = MaterialTheme.colorScheme.surface
                        ),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(
                            modifier = Modifier.padding(16.dp),
                            verticalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Text(
                                text = "Isi Nama Peserta (Sukarela)",
                                style = MaterialTheme.typography.titleMedium
                            )
                            Text(
                                text = "Nama hanya digunakan untuk dicetak pada sertifikat digital ini dan tidak wajib untuk mengakses materi belajar.",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            OutlinedTextField(
                                value = nameInput,
                                onValueChange = {
                                    nameInput = it
                                    onSaveParticipantName(it)
                                },
                                label = { Text("Nama Lengkap Peserta") },
                                placeholder = { Text("Contoh: Andi Pratama") },
                                singleLine = true,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .testTag("certificate_name_input")
                            )
                        }
                    }
                }
            }

            // Live Certificate Preview Card
            item {
                ResponsiveScreenContainer {
                    Card(
                        colors = CardDefaults.cardColors(
                            containerColor = MaterialTheme.colorScheme.background
                        ),
                        border = BorderStroke(3.dp, MaterialTheme.colorScheme.primary),
                        shape = RoundedCornerShape(18.dp),
                        elevation = CardDefaults.cardElevation(defaultElevation = 3.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(
                            modifier = Modifier.padding(20.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Surface(
                                color = MaterialTheme.colorScheme.primary,
                                shape = RoundedCornerShape(50)
                            ) {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    modifier = Modifier.padding(horizontal = 14.dp, vertical = 6.dp)
                                ) {
                                    Icon(
                                        imageVector = Icons.Filled.EmojiEvents,
                                        contentDescription = null,
                                        tint = HarvestGold
                                    )
                                    Spacer(modifier = Modifier.width(6.dp))
                                    Text(
                                        text = "RANTAI TERNAK",
                                        style = MaterialTheme.typography.labelLarge,
                                        color = MaterialTheme.colorScheme.onPrimary,
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                            }

                            Text(
                                text = "SERTIFIKAT PENYELESAIAN PEMBELAJARAN",
                                style = MaterialTheme.typography.titleMedium,
                                color = MaterialTheme.colorScheme.primary,
                                fontWeight = FontWeight.Bold,
                                textAlign = TextAlign.Center
                            )

                            Text(
                                text = "Diberikan kepada:",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )

                            Text(
                                text = certData.participantName,
                                style = MaterialTheme.typography.headlineSmall,
                                fontWeight = FontWeight.Bold,
                                textAlign = TextAlign.Center
                            )

                            HorizontalDivider(
                                color = HarvestGold,
                                thickness = 2.dp,
                                modifier = Modifier.width(200.dp)
                            )

                            Text(
                                text = "Telah menyelesaikan pembelajaran digital mandiri pada materi:",
                                style = MaterialTheme.typography.bodySmall,
                                textAlign = TextAlign.Center
                            )
                            Text(
                                text = certData.completedModulesSummary,
                                style = MaterialTheme.typography.titleSmall,
                                color = MaterialTheme.colorScheme.primary,
                                fontWeight = FontWeight.SemiBold,
                                textAlign = TextAlign.Center
                            )
                            Text(
                                text = "Tanggal: ${certData.completionDateText}",
                                style = MaterialTheme.typography.bodySmall
                            )
                            if (certData.evalScore != null) {
                                Text(
                                    text = "Nilai Evaluasi Akhir: ${certData.evalScore}/100",
                                    style = MaterialTheme.typography.labelLarge,
                                    color = MaterialTheme.colorScheme.primary
                                )
                            }

                            Spacer(modifier = Modifier.height(6.dp))
                            HorizontalDivider()
                            Spacer(modifier = Modifier.height(4.dp))

                            Text(
                                text = "Guru Pengembang Pembelajaran",
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            Text(
                                text = "RAHMA NINGSI, S.Pt.",
                                style = MaterialTheme.typography.titleSmall,
                                color = MaterialTheme.colorScheme.primary,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = "SMK Negeri 9 Bone",
                                style = MaterialTheme.typography.labelMedium
                            )
                        }
                    }
                }
            }

            // Disclaimer + Action Buttons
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
                                text = "Sertifikat ini merupakan bukti penyelesaian pembelajaran digital, bukan sertifikat kompetensi resmi.",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onTertiaryContainer
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(12.dp))

                    Button(
                        onClick = {
                            onSaveParticipantName(nameInput)
                            AppActionsHelper.printCertificate(context, certData)
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(50.dp)
                            .testTag("print_certificate_button")
                    ) {
                        Icon(imageVector = Icons.Filled.Print, contentDescription = null)
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("Cetak / Simpan sebagai PDF", fontWeight = FontWeight.Bold)
                    }

                    Spacer(modifier = Modifier.height(10.dp))

                    OutlinedButton(
                        onClick = {
                            onSaveParticipantName(nameInput)
                            val ok = AppActionsHelper.exportAndShareCertificatePdf(context, certData)
                            if (!ok) {
                                onSnackbar("Gagal membuat berkas PDF sertifikat.")
                            }
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(48.dp)
                            .testTag("share_certificate_pdf_button")
                    ) {
                        Icon(imageVector = Icons.Filled.PictureAsPdf, contentDescription = null)
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("Ekspor & Bagikan File PDF")
                    }
                }
            }
        }
    }
}
