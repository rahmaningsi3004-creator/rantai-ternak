package com.example.data.content

import com.example.data.model.SimulationOption
import com.example.data.model.SimulationStep
import com.example.data.model.VideoCategoryItem

object VideosAndSimulationContent {

    val videoCategories: List<String> = listOf(
        "Semua",
        "Pengenalan agribisnis ternak",
        "Peternakan ayam pedaging",
        "Peternakan sapi potong",
        "Peternakan kambing",
        "Pengolahan hasil ternak",
        "Distribusi produk ternak"
    )

    val videos: List<VideoCategoryItem> = listOf(
        VideoCategoryItem(
            id = "vid_1",
            category = "Pengenalan agribisnis ternak",
            title = "Pengantar Agribisnis Peternakan & Rantai Pasok Hulu-Hilir",
            description = "Mengenal peluang usaha, subsistem hulu, budidaya on-farm, pengolahan, hingga pemasaran di bidang peternakan SMK.",
            durationLabel = "Referensi YouTube",
            youtubeUrl = "https://www.youtube.com/results?search_query=dasar+agribisnis+ternak+rantai+pasok+smk",
            channelName = "Pencarian Edukasi YouTube"
        ),
        VideoCategoryItem(
            id = "vid_2",
            category = "Peternakan ayam pedaging",
            title = "Manajemen Pemeliharaan Ayam Pedaging (Broiler) dari DOC hingga Panen",
            description = "Panduan manajemen brooding, pemberian pakan, biosekuriti kandang, dan perhitungan FCR usaha ayam pedaging.",
            durationLabel = "Referensi YouTube",
            youtubeUrl = "https://www.youtube.com/results?search_query=manajemen+budidaya+ayam+pedaging+broiler+panen",
            channelName = "Pencarian Edukasi YouTube"
        ),
        VideoCategoryItem(
            id = "vid_3",
            category = "Peternakan sapi potong",
            title = "Agribisnis Penggemukan Sapi Potong & Manajemen Pakan",
            description = "Mengamati teknik pemilihan bakalan sapi unggul, pemberian hijauan dan konsentrat, serta pemasaran sapi potong.",
            durationLabel = "Referensi YouTube",
            youtubeUrl = "https://www.youtube.com/results?search_query=agribisnis+penggemukan+sapi+potong+modern+indonesia",
            channelName = "Pencarian Edukasi YouTube"
        ),
        VideoCategoryItem(
            id = "vid_4",
            category = "Peternakan kambing",
            title = "Budidaya Kambing Pedaging & Perah Berkelanjutan",
            description = "Pelajari pengelolaan kandang panggung, pakan silase/fermentasi, pengendalian penyakit, dan rantai jual ternak kambing.",
            durationLabel = "Referensi YouTube",
            youtubeUrl = "https://www.youtube.com/results?search_query=budidaya+ternak+kambing+modern+pakan+fermentasi",
            channelName = "Pencarian Edukasi YouTube"
        ),
        VideoCategoryItem(
            id = "vid_5",
            category = "Pengolahan hasil ternak",
            title = "Penanganan Pascapanen & Pengolahan Hasil Ternak Standar ASUH",
            description = "Proses pemotongan higienis di RPH/RPA, sortasi telur, pasteurisasi susu, hingga pengemasan produk olahan daging.",
            durationLabel = "Referensi YouTube",
            youtubeUrl = "https://www.youtube.com/results?search_query=pengolahan+hasil+ternak+ASUH+daging+susu+telur",
            channelName = "Pencarian Edukasi YouTube"
        ),
        VideoCategoryItem(
            id = "vid_6",
            category = "Distribusi produk ternak",
            title = "Logistik Rantai Dingin (Cold Chain) & Pemasaran Produk Ternak",
            description = "Melihat bagaimana daging, susu, dan telur dikirim aman dengan kontrol suhu dari peternakan sampai konsumen akhir.",
            durationLabel = "Referensi YouTube",
            youtubeUrl = "https://www.youtube.com/results?search_query=rantai+dingin+cold+chain+distribusi+produk+peternakan",
            channelName = "Pencarian Edukasi YouTube"
        )
    )

    val simulationSteps: List<SimulationStep> = listOf(
        SimulationStep(
            id = "sim_doc",
            stepNumber = 1,
            stageTitle = "Pemasok Bibit (DOC)",
            prompt = "Kamu akan memulai siklus usaha 1.000 ekor ayam pedaging. Pemasok DOC mana yang kamu pilih?",
            options = listOf(
                SimulationOption(
                    id = "doc_certified",
                    title = "Hatchery Bersertifikat Grade A",
                    description = "Harga bibit contoh Rp7.500/ekor, bobot seragam ≥37 g, bebas penyakit bawaan, garansi tepat waktu.",
                    costScore = 72,
                    timeScore = 92,
                    qualityScore = 95,
                    riskScore = 92,
                    feedback = "Pilihan sangat baik! Bibit sehat dan seragam membuat fase brooding lancar dan FCR lebih rendah."
                ),
                SimulationOption(
                    id = "doc_cheap",
                    title = "Pemasok Informal Harga Miring",
                    description = "Harga contoh Rp5.800/ekor, namun ukuran DOC tidak seragam dan tanpa sertifikat kesehatan.",
                    costScore = 88,
                    timeScore = 65,
                    qualityScore = 52,
                    riskScore = 40,
                    feedback = "Hemat di awal, tetapi berisiko kematian tinggi di minggu pertama dan panen tidak seragam."
                ),
                SimulationOption(
                    id = "doc_coop",
                    title = "Kemitraan Koperasi Sekolah/Peternak",
                    description = "Harga contoh Rp7.000/ekor melalui pembelian kolektif koperasi, mutu teruji dan terjadwal.",
                    costScore = 84,
                    timeScore = 86,
                    qualityScore = 88,
                    riskScore = 86,
                    feedback = "Efisien dan aman! Pembelian kolektif menekan biaya input tanpa mengorbankan kualitas bibit."
                )
            )
        ),
        SimulationStep(
            id = "sim_feed",
            stepNumber = 2,
            stageTitle = "Pemasok Pakan",
            prompt = "Pakan menyerap 65% biaya produksi. Bagaimana strategi pengadaan pakanmu?",
            options = listOf(
                SimulationOption(
                    id = "feed_standard",
                    title = "Pakan Komplit Pabrikan Terjadwal + Stok 4 Hari",
                    description = "Nutrisi stabil (starter/finisher), biaya contoh Rp8.600/kg, pengiriman terjadwal dengan cadangan.",
                    costScore = 75,
                    timeScore = 94,
                    qualityScore = 92,
                    riskScore = 92,
                    feedback = "Stok pengaman 4 hari mencegah keterlambatan pakan dan menjaga FCR tetap optimal."
                ),
                SimulationOption(
                    id = "feed_spot",
                    title = "Beli Eceran Mendadak Saat Habis",
                    description = "Tanpa gudang cadangan, bergantung pada stok toko terdekat setiap 3 hari.",
                    costScore = 62,
                    timeScore = 52,
                    qualityScore = 70,
                    riskScore = 45,
                    feedback = "Berisiko tinggi telat pakan dan harga eceran lebih mahal sehingga menggerus margin."
                ),
                SimulationOption(
                    id = "feed_coop",
                    title = "Kontrak Kolektif Kelompok Peternak",
                    description = "Membeli pakan pabrikan mutu A secara kolektif (contoh Rp8.100/kg) dengan jadwal antar rutin.",
                    costScore = 90,
                    timeScore = 88,
                    qualityScore = 90,
                    riskScore = 88,
                    feedback = "Sangat efisien! Harga input lebih rendah dengan nutrisi tetap terstandar."
                )
            )
        ),
        SimulationStep(
            id = "sim_coop",
            stepNumber = 3,
            stageTitle = "Pengelolaan Kandang",
            prompt = "Bagaimana kamu mengelola lingkungan kandang untuk 1.000 ekor ayam pedaging?",
            options = listOf(
                SimulationOption(
                    id = "coop_optimal",
                    title = "Kepadatan Ideal + Ventilasi & Biosekuriti Ketat",
                    description = "Kepadatan 8–10 ekor/m², tirai diatur sesuai suhu, bak celup disinfektan aktif di pintu masuk.",
                    costScore = 78,
                    timeScore = 86,
                    qualityScore = 94,
                    riskScore = 95,
                    feedback = "Lingkungan nyaman mengurangi stres panas dan menekan angka kematian di bawah 3%."
                ),
                SimulationOption(
                    id = "coop_dense",
                    title = "Dipadatkan 15 Ekor/m² Agar Muat Banyak",
                    description = "Menghemat sewa kandang per ekor, namun sirkulasi udara pengap dan litter cepat basah.",
                    costScore = 82,
                    timeScore = 70,
                    qualityScore = 50,
                    riskScore = 38,
                    feedback = "Kepadatan berlebih memicu amonia tinggi, ayam sulit makan, dan rentan wabah penyakit."
                ),
                SimulationOption(
                    id = "coop_semi",
                    title = "Kandang Terbuka Standar dengan Kipas Tambahan",
                    description = "Kepadatan 10 ekor/m², dibantu kipas angin saat siang terik dan pembersihan tempat minum 2x sehari.",
                    costScore = 84,
                    timeScore = 84,
                    qualityScore = 86,
                    riskScore = 84,
                    feedback = "Keseimbangan biaya investasi dan kenyamanan ternak yang baik untuk skala pemula."
                )
            )
        ),
        SimulationStep(
            id = "sim_care",
            stepNumber = 4,
            stageTitle = "Strategi Pemeliharaan",
            prompt = "Metode pemeliharaan dan pencatatan harian seperti apa yang kamu terapkan?",
            options = listOf(
                SimulationOption(
                    id = "care_recording",
                    title = "Recording Harian + Vaksinasi Tepat Jadwal",
                    description = "Mencatat pakan, minum, bobot sampel mingguan, serta program vaksinasi ND-IB sesuai umur.",
                    costScore = 80,
                    timeScore = 90,
                    qualityScore = 94,
                    riskScore = 94,
                    feedback = "Recording memungkinkan deteksi dini gangguan pertumbuhan sehingga FCR terkendali."
                ),
                SimulationOption(
                    id = "care_manual",
                    title = "Tanpa Pencatatan, Beri Obat Jika Sakit Saja",
                    description = "Tidak menimbang bobot mingguan dan tidak melakukan vaksinasi pencegahan.",
                    costScore = 85,
                    timeScore = 68,
                    qualityScore = 55,
                    riskScore = 35,
                    feedback = "Sangat berisiko! Tanpa vaksinasi dan recording, penyakit mudah menyebar dan biaya pakan bocor."
                )
            )
        ),
        SimulationStep(
            id = "sim_harvest",
            stepNumber = 5,
            stageTitle = "Waktu Panen",
            prompt = "Ayam sudah memasuki minggu kelima. Kapan dan bagaimana strategi panenmu?",
            options = listOf(
                SimulationOption(
                    id = "harvest_right",
                    title = "Panen Tepat Bobot (Hari 32–34) Malam Hari",
                    description = "Bobot rata-rata 1,9 kg (FCR ideal 1,52), dipanen malam hari saat udara sejuk.",
                    costScore = 90,
                    timeScore = 94,
                    qualityScore = 92,
                    riskScore = 90,
                    feedback = "Optimal! FCR terjaga efisien dan ayam tidak mengalami stres panas saat diangkut."
                ),
                SimulationOption(
                    id = "harvest_late",
                    title = "Tunda Panen Hingga Hari ke-42",
                    description = "Menunggu bobot lebih besar tanpa permintaan pasar khusus, pakan terus dihabiskan.",
                    costScore = 52,
                    timeScore = 55,
                    qualityScore = 72,
                    riskScore = 56,
                    feedback = "Pada umur >35 hari, pertambahan bobot melambat sementara konsumsi pakan tinggi (FCR membengkak)."
                ),
                SimulationOption(
                    id = "harvest_noon",
                    title = "Panen Siang Hari Terik Karena Armada Baru Ada",
                    description = "Menangkap dan memuat ayam pukul 13.00 WITA tanpa peneduh.",
                    costScore = 76,
                    timeScore = 72,
                    qualityScore = 60,
                    riskScore = 44,
                    feedback = "Panen siang hari meningkatkan risiko heat stroke, ayam memar, dan susut bobot tinggi."
                )
            )
        ),
        SimulationStep(
            id = "sim_handling",
            stepNumber = 6,
            stageTitle = "Penanganan Produk",
            prompt = "Setelah panen, bagaimana penanganan awal produk hasil ternak dilakukan?",
            options = listOf(
                SimulationOption(
                    id = "hand_rpa",
                    title = "Pemotongan di RPA Higienis + Chilling 0–4 °C",
                    description = "Karkas dicuci air bersih mengalir, didinginkan segera untuk menghambat bakteri.",
                    costScore = 74,
                    timeScore = 88,
                    qualityScore = 96,
                    riskScore = 94,
                    feedback = "Standar ASUH terpenuhi! Karkas segar lebih tahan simpan dan dipercaya pembeli."
                ),
                SimulationOption(
                    id = "hand_open",
                    title = "Pemotongan Tradisional Tanpa Pendinginan",
                    description = "Karkas diletakkan di meja terbuka suhu ruang lebih dari 4 jam sebelum dikirim.",
                    costScore = 88,
                    timeScore = 75,
                    qualityScore = 45,
                    riskScore = 36,
                    feedback = "Bakteri berkembang cepat pada suhu ruang, menurunkan kesegaran dan berisiko ditolak konsumen."
                )
            )
        ),
        SimulationStep(
            id = "sim_process",
            stepNumber = 7,
            stageTitle = "Pengolahan & Pengemasan",
            prompt = "Bagaimana bentuk produk yang akan kamu siapkan untuk pasar?",
            options = listOf(
                SimulationOption(
                    id = "proc_parting",
                    title = "Karkas Parting Vakum & Berlabel Tanggal",
                    description = "Dipotong sesuai kebutuhan (dada, paha, utuh), dikemas vakum food-grade dan diberi label halal.",
                    costScore = 76,
                    timeScore = 84,
                    qualityScore = 95,
                    riskScore = 90,
                    feedback = "Nilai tambah meningkat signifikan dan kemasan menjaga higienitas hingga ke dapur konsumen."
                ),
                SimulationOption(
                    id = "proc_bulk",
                    title = "Jual Ayam Hidup / Karkas Curah Tanpa Kemasan",
                    description = "Tanpa biaya kemasan tambahan, namun harga mudah ditekan pembeli dan cepat susut.",
                    costScore = 86,
                    timeScore = 90,
                    qualityScore = 64,
                    riskScore = 62,
                    feedback = "Perputaran cepat, tetapi margin keuntungan lebih tipis dan produk kurang terdiferensiasi."
                )
            )
        ),
        SimulationStep(
            id = "sim_dist",
            stepNumber = 8,
            stageTitle = "Distribusi",
            prompt = "Armada dan pola distribusi apa yang kamu pilih untuk mengantar produk?",
            options = listOf(
                SimulationOption(
                    id = "dist_cold",
                    title = "Mobil Box Pendingin + Rute Terjadwal Subuh",
                    description = "Suhu stabil sepanjang perjalanan dengan rute teroptimasi ke beberapa titik sekaligus.",
                    costScore = 76,
                    timeScore = 94,
                    qualityScore = 96,
                    riskScore = 94,
                    feedback = "Rantai dingin terjaga sempurna, produk tiba segar tepat waktu dengan susut nyaris nol."
                ),
                SimulationOption(
                    id = "dist_open",
                    title = "Bak Terbuka Tanpa Es/Pendingin",
                    description = "Biaya sewa kendaraan murah, namun produk terkena panas matahari dan debu jalan.",
                    costScore = 90,
                    timeScore = 70,
                    qualityScore = 42,
                    riskScore = 38,
                    feedback = "Menghemat ongkos angkut tetapi berisiko besar merusak kualitas daging di perjalanan."
                )
            )
        ),
        SimulationStep(
            id = "sim_market",
            stepNumber = 9,
            stageTitle = "Target Pasar",
            prompt = "Ke saluran pemasaran mana hasil usaha ayam pedagingmu akan dijual?",
            options = listOf(
                SimulationOption(
                    id = "mkt_direct",
                    title = "Kemitraan Langsung Restoran, Katering & Toko Pangan",
                    description = "Saluran pendek dengan kontrak pasokan mingguan dan harga lebih stabil.",
                    costScore = 88,
                    timeScore = 90,
                    qualityScore = 92,
                    riskScore = 90,
                    feedback = "Saluran pendek memberi margin lebih adil bagi peternak dan kepastian serapan panen."
                ),
                SimulationOption(
                    id = "mkt_long",
                    title = "Melalui Banyak Perantara ke Pasar Tradisional",
                    description = "Penyerapan cepat untuk volume besar, namun harga jual sangat tergantung pengepul.",
                    costScore = 70,
                    timeScore = 84,
                    qualityScore = 74,
                    riskScore = 64,
                    feedback = "Praktis tanpa mencari pembeli sendiri, tetapi posisi tawar peternak melemah."
                ),
                SimulationOption(
                    id = "mkt_hybrid",
                    title = "Kombinasi Mitra Kuliner + Pemasaran Digital Lokal",
                    description = "70% dipasok rutin ke rumah makan/katering, 30% kemasan ritel dipromosikan via WhatsApp & media sosial.",
                    costScore = 86,
                    timeScore = 88,
                    qualityScore = 94,
                    riskScore = 92,
                    feedback = "Strategi tangguh! Risiko pasar terbagi rata dan pendapatan lebih optimal."
                )
            )
        )
    )
}
