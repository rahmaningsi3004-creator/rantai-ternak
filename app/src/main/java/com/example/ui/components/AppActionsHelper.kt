package com.example.ui.components

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.content.Intent
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.graphics.RectF
import android.graphics.Typeface
import android.graphics.pdf.PdfDocument
import android.net.Uri
import android.os.Bundle
import android.os.CancellationSignal
import android.os.ParcelFileDescriptor
import android.print.PageRange
import android.print.PrintAttributes
import android.print.PrintDocumentAdapter
import android.print.PrintDocumentInfo
import android.print.PrintManager
import androidx.core.content.FileProvider
import java.io.File
import java.io.FileOutputStream

object AppActionsHelper {

    const val DEFAULT_SHARE_MESSAGE =
        "Yuk, belajar bersama RANTAI TERNAK! Aplikasi pembelajaran interaktif Dasar-Dasar Agribisnis Ternak untuk semua orang. Mari memahami rantai pasok peternakan dari hulu hingga hilir."

    fun buildSharePayload(optionalPublicUrl: String): String {
        val trimmedUrl = optionalPublicUrl.trim()
        return if (trimmedUrl.isNotEmpty()) {
            "$DEFAULT_SHARE_MESSAGE\n\nAkses di sini: $trimmedUrl"
        } else {
            DEFAULT_SHARE_MESSAGE
        }
    }

    fun shareTextSystem(context: Context, text: String) {
        val intent = Intent(Intent.ACTION_SEND).apply {
            type = "text/plain"
            putExtra(Intent.EXTRA_SUBJECT, "RANTAI TERNAK - Media Belajar Agribisnis Ternak")
            putExtra(Intent.EXTRA_TEXT, text)
        }
        context.startActivity(Intent.createChooser(intent, "Bagikan RANTAI TERNAK"))
    }

    fun shareToTargetPackage(context: Context, packageName: String, text: String): Boolean {
        val intent = Intent(Intent.ACTION_SEND).apply {
            type = "text/plain"
            putExtra(Intent.EXTRA_TEXT, text)
            setPackage(packageName)
        }
        return try {
            if (intent.resolveActivity(context.packageManager) != null) {
                context.startActivity(intent)
                true
            } else {
                shareTextSystem(context, text)
                false
            }
        } catch (_: Exception) {
            shareTextSystem(context, text)
            false
        }
    }

    fun copyToClipboard(context: Context, label: String, text: String) {
        val clipboard = context.getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
        clipboard.setPrimaryClip(ClipData.newPlainText(label, text))
    }

    fun openExternalUrl(context: Context, url: String): Boolean {
        return try {
            val safeUrl = if (url.startsWith("http://") || url.startsWith("https://")) {
                url
            } else {
                "https://$url"
            }
            val intent = Intent(Intent.ACTION_VIEW, Uri.parse(safeUrl))
            context.startActivity(intent)
            true
        } catch (_: Exception) {
            false
        }
    }

    data class CertificateData(
        val participantName: String,
        val completedModulesSummary: String,
        val completionDateText: String,
        val teacherName: String = "RAHMA NINGSI, S.Pt.",
        val schoolName: String = "SMK Negeri 9 Bone",
        val evalScore: Int? = null
    )

    private fun drawCertificatePage(canvas: Canvas, width: Int, height: Int, data: CertificateData) {
        val bgPaint = Paint().apply { color = Color.parseColor("#FAF7F0") }
        canvas.drawRect(0f, 0f, width.toFloat(), height.toFloat(), bgPaint)

        // Outer green frame
        val borderPaint = Paint().apply {
            color = Color.parseColor("#145223")
            style = Paint.Style.STROKE
            strokeWidth = 10f
        }
        canvas.drawRect(28f, 28f, width - 28f, height - 28f, borderPaint)

        // Inner gold accent frame
        val goldBorderPaint = Paint().apply {
            color = Color.parseColor("#F4B400")
            style = Paint.Style.STROKE
            strokeWidth = 3f
        }
        canvas.drawRect(44f, 44f, width - 44f, height - 44f, goldBorderPaint)

        // Top header band
        val bandPaint = Paint().apply { color = Color.parseColor("#145223") }
        canvas.drawRoundRect(RectF(64f, 62f, width - 64f, 134f), 12f, 12f, bandPaint)

        val headerTitlePaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = Color.WHITE
            textSize = 26f
            typeface = Typeface.create(Typeface.SANS_SERIF, Typeface.BOLD)
            textAlign = Paint.Align.CENTER
        }
        canvas.drawText("RANTAI TERNAK", width / 2f, 96f, headerTitlePaint)

        val headerSubPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = Color.parseColor("#FFE082")
            textSize = 13f
            typeface = Typeface.create(Typeface.SANS_SERIF, Typeface.NORMAL)
            textAlign = Paint.Align.CENTER
        }
        canvas.drawText(
            "Media Pembelajaran Digital Dasar-Dasar Agribisnis Ternak Kelas X Fase E SMK",
            width / 2f,
            118f,
            headerSubPaint
        )

        val titlePaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = Color.parseColor("#145223")
            textSize = 28f
            typeface = Typeface.create(Typeface.SERIF, Typeface.BOLD)
            textAlign = Paint.Align.CENTER
        }
        canvas.drawText("SERTIFIKAT PENYELESAIAN PEMBELAJARAN", width / 2f, 184f, titlePaint)

        val labelPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = Color.parseColor("#4F5E52")
            textSize = 15f
            textAlign = Paint.Align.CENTER
        }
        canvas.drawText("Diberikan kepada:", width / 2f, 222f, labelPaint)

        val namePaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = Color.parseColor("#1A241C")
            textSize = 32f
            typeface = Typeface.create(Typeface.SERIF, Typeface.BOLD)
            textAlign = Paint.Align.CENTER
        }
        val displayName = data.participantName.ifBlank { "Peserta Pembelajaran Rantai Ternak" }
        canvas.drawText(displayName, width / 2f, 266f, namePaint)

        // Divider line under name
        val linePaint = Paint().apply {
            color = Color.parseColor("#F4B400")
            strokeWidth = 2.5f
        }
        canvas.drawLine(width * 0.22f, 280f, width * 0.78f, 280f, linePaint)

        val bodyPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = Color.parseColor("#2B382D")
            textSize = 14f
            textAlign = Paint.Align.CENTER
        }
        canvas.drawText(
            "Telah menyelesaikan pembelajaran mandiri pada aplikasi digital RANTAI TERNAK",
            width / 2f,
            312f,
            bodyPaint
        )
        canvas.drawText(
            "Materi: ${data.completedModulesSummary}",
            width / 2f,
            336f,
            bodyPaint
        )
        val scoreLine = if (data.evalScore != null) {
            "Tanggal Penyelesaian: ${data.completionDateText}  •  Nilai Evaluasi Akhir: ${data.evalScore}/100"
        } else {
            "Tanggal Penyelesaian: ${data.completionDateText}"
        }
        canvas.drawText(scoreLine, width / 2f, 360f, bodyPaint)

        // Signature block
        val signLabelPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = Color.parseColor("#4F5E52")
            textSize = 13f
            textAlign = Paint.Align.CENTER
        }
        val signNamePaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = Color.parseColor("#145223")
            textSize = 15f
            typeface = Typeface.create(Typeface.SANS_SERIF, Typeface.BOLD)
            textAlign = Paint.Align.CENTER
        }
        val signX = width * 0.72f
        canvas.drawText("Guru Pengembang Pembelajaran", signX, 412f, signLabelPaint)
        canvas.drawText(data.teacherName, signX, 466f, signNamePaint)
        canvas.drawText(data.schoolName, signX, 486f, signLabelPaint)

        // Left badge
        val leftX = width * 0.28f
        canvas.drawText("Program Keahlian Agribisnis Ternak", leftX, 444f, signLabelPaint)
        canvas.drawText("Kurikulum Merdeka • Fase E", leftX, 466f, signNamePaint)

        // Disclaimer
        val disclaimerPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = Color.parseColor("#6A776C")
            textSize = 10.5f
            textAlign = Paint.Align.CENTER
        }
        canvas.drawText(
            "Catatan: Sertifikat ini merupakan bukti penyelesaian pembelajaran digital, bukan sertifikat kompetensi resmi.",
            width / 2f,
            height - 58f,
            disclaimerPaint
        )
    }

    fun printCertificate(context: Context, data: CertificateData) {
        val printManager = context.getSystemService(Context.PRINT_SERVICE) as PrintManager
        val jobName = "Sertifikat_Rantai_Ternak"
        val adapter = object : PrintDocumentAdapter() {
            override fun onLayout(
                oldAttributes: PrintAttributes?,
                newAttributes: PrintAttributes,
                cancellationSignal: CancellationSignal?,
                callback: LayoutResultCallback,
                extras: Bundle?
            ) {
                if (cancellationSignal?.isCanceled == true) {
                    callback.onLayoutCancelled()
                    return
                }
                val info = PrintDocumentInfo.Builder("Sertifikat_Rantai_Ternak.pdf")
                    .setContentType(PrintDocumentInfo.CONTENT_TYPE_DOCUMENT)
                    .setPageCount(1)
                    .build()
                callback.onLayoutFinished(info, true)
            }

            override fun onWrite(
                pages: Array<out PageRange>,
                destination: ParcelFileDescriptor,
                cancellationSignal: CancellationSignal?,
                callback: WriteResultCallback
            ) {
                val pdf = PdfDocument()
                val pageInfo = PdfDocument.PageInfo.Builder(842, 595, 1).create()
                val page = pdf.startPage(pageInfo)
                drawCertificatePage(page.canvas, 842, 595, data)
                pdf.finishPage(page)

                try {
                    FileOutputStream(destination.fileDescriptor).use { out ->
                        pdf.writeTo(out)
                    }
                    callback.onWriteFinished(arrayOf(PageRange.ALL_PAGES))
                } catch (e: Exception) {
                    callback.onWriteFailed(e.message)
                } finally {
                    pdf.close()
                }
            }
        }
        val attrs = PrintAttributes.Builder()
            .setMediaSize(PrintAttributes.MediaSize.ISO_A4.asLandscape())
            .build()
        printManager.print(jobName, adapter, attrs)
    }

    fun exportAndShareCertificatePdf(context: Context, data: CertificateData): Boolean {
        return try {
            val dir = File(context.cacheDir, "certificates").apply { mkdirs() }
            val pdfFile = File(dir, "Sertifikat_Rantai_Ternak.pdf")

            val pdf = PdfDocument()
            val pageInfo = PdfDocument.PageInfo.Builder(842, 595, 1).create()
            val page = pdf.startPage(pageInfo)
            drawCertificatePage(page.canvas, 842, 595, data)
            pdf.finishPage(page)

            FileOutputStream(pdfFile).use { out ->
                pdf.writeTo(out)
            }
            pdf.close()

            val uri = FileProvider.getUriForFile(
                context,
                "${context.packageName}.fileprovider",
                pdfFile
            )
            val shareIntent = Intent(Intent.ACTION_SEND).apply {
                type = "application/pdf"
                putExtra(Intent.EXTRA_STREAM, uri)
                putExtra(
                    Intent.EXTRA_SUBJECT,
                    "Sertifikat Pembelajaran Digital RANTAI TERNAK"
                )
                addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
            }
            context.startActivity(
                Intent.createChooser(shareIntent, "Simpan atau Bagikan Sertifikat PDF")
            )
            true
        } catch (_: Exception) {
            false
        }
    }
}
