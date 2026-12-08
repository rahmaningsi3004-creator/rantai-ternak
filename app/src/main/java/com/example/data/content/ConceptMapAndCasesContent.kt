package com.example.data.content

import com.example.R
import com.example.data.model.CaseStudy
import com.example.data.model.SupplyChainStage

object ConceptMapAndCasesContent {

    val mainLearningObjective =
        "Murid mampu memahami, menganalisis, dan menjelaskan alur rantai pasok (supply chain) agribisnis ternak mulai dari penyediaan input produksi, proses produksi, hingga distribusi produk ternak sampai ke konsumen akhir, sebagai dasar pengelolaan usaha agribisnis ternak yang efisien."

    val learningIndicators: List<String> = listOf(
        "Mengidentifikasi pengertian rantai pasok agribisnis ternak.",
        "Mengidentifikasi komponen penyediaan input produksi (hulu).",
        "Menjelaskan tahapan proses produksi ternak di kandang (on-farm).",
        "Menjelaskan pengolahan dan penanganan hasil ternak.",
        "Mengidentifikasi pelaku distribusi dan pemasaran produk ternak.",
        "Menganalisis hubungan dan ketergantungan antarbagian rantai pasok.",
        "Menjelaskan cara meningkatkan efisiensi rantai pasok agribisnis ternak."
    )

    val usageGuideSteps: List<Pair<String, String>> = listOf(
        "1. Akses Terbuka Tanpa Login" to "Seluruh materi, kuis, simulasi, dan evaluasi dapat langsung dibuka tanpa akun, tanpa kata sandi, dan gratis bagi semua pengguna.",
        "2. Pahami Tujuan & Petunjuk" to "Mulai dengan membaca tujuan pembelajaran dan 7 indikator ketercapaian agar belajar lebih terarah.",
        "3. Pelajari 6 Bab Materi Inti" to "Buka menu Materi untuk membaca Bab 1–6 lengkap dengan ilustrasi, contoh nyata, rangkuman, dan latihan pemahaman. Tandai bab selesai untuk mencatat progres.",
        "4. Eksplorasi Peta Konsep & Video" to "Klik setiap tahap di Peta Konsep Interaktif untuk melihat peran pelaku, masalah, dan solusinya. Tonton video referensi sesuai komoditas.",
        "5. Praktik di Simulasi & Studi Kasus" to "Uji kemampuan manajerialmu di Simulasi Usaha Ayam Pedaging dan pecahkan 3 studi kasus nyata peternakan.",
        "6. Kerjakan Kuis, Evaluasi & Refleksi" to "Uji pemahaman dengan 15 soal Kuis Interaktif dan 20 soal Evaluasi Akhir, lalu tuliskan refleksi belajarmu.",
        "7. Unduh Sertifikat & Bagikan" to "Setelah menyelesaikan materi, isi nama secara sukarela untuk mencetak atau membagikan Sertifikat Penyelesaian PDF, lalu bagikan aplikasi ke temanmu!"
    )

    val supplyChainStages: List<SupplyChainStage> = listOf(
        SupplyChainStage(
            stepNumber = 1,
            id = "stage_input",
            title = "Penyediaan Input Produksi",
            shortLabel = "Input Hulu",
            definition = "Tahap awal di sektor hulu yang menyediakan seluruh kebutuhan dasar sebelum ternak dipelihara.",
            activities = listOf(
                "Pembibitan dan penetasan DOC/bibit ternak unggul",
                "Formulasi dan produksi pakan starter, grower, finisher",
                "Penyediaan vaksin, vitamin, obat, serta peralatan kandang"
            ),
            actors = listOf("Perusahaan pembibitan (breeder/hatchery)", "Pabrik pakan & toko sarana peternakan (poultry shop)", "Distributor obat hewan"),
            examples = listOf("Pengiriman 1.000 ekor DOC broiler grade A dan 60 sak pakan ke kandang mitra"),
            outputs = listOf("Bibit ternak sehat bersertifikat, pakan bernutrisi lengkap, peralatan kandang siap pakai"),
            commonProblems = listOf("Harga pakan naik mendadak, keterlambatan pasokan DOC, atau kualitas bibit tidak seragam"),
            solutions = listOf("Kontrak pasokan jangka menengah dengan pemasok terpercaya, pembelian kolektif koperasi, dan pemanfaatan bahan pakan lokal")
        ),
        SupplyChainStage(
            stepNumber = 2,
            id = "stage_production",
            title = "Proses Produksi Ternak",
            shortLabel = "Budidaya",
            definition = "Kegiatan pemeliharaan ternak di kandang (on-farm) untuk mencapai bobot panen atau produksi telur/susu optimal.",
            activities = listOf(
                "Persiapan kandang, pemanas brooding, dan biosekuriti",
                "Pemberian pakan dan air minum terukur setiap hari",
                "Vaksinasi, pengawasan kesehatan, dan pencatatan (recording)"
            ),
            actors = listOf("Peternak rakyat", "Peternak mitra inti-plasma", "Anak kandang dan tenaga medis veteriner"),
            examples = listOf("Pemeliharaan ayam pedaging selama 32 hari hingga bobot rata-rata 1,9 kg dengan FCR 1,55"),
            outputs = listOf("Ternak siap panen sehat, telur segar harian, atau susu segar hasil pemerahan"),
            commonProblems = listOf("Serangan penyakit (ND, AI, PMK), stres panas di kandang terbuka, dan FCR boros"),
            solutions = listOf("Penerapan biosekuriti ketat, pengaturan ventilasi/kepadatan kandang, dan recording harian yang disiplin")
        ),
        SupplyChainStage(
            stepNumber = 3,
            id = "stage_harvest",
            title = "Panen dan Penanganan Hasil",
            shortLabel = "Panen",
            definition = "Proses pemanenan ternak atau hasil ternak dari kandang disertai penanganan awal agar mutu tidak turun.",
            activities = listOf(
                "Penimbangan dan pemuatan ternak hidup ke keranjang/truk secara hati-hati",
                "Pengumpulan, pembersihan, dan pengelompokan ukuran (grading) telur",
                "Pendinginan awal susu segar segera setelah pemerahan"
            ),
            actors = listOf("Tim panen kandang", "Petugas sortasi dan penimbangan", "Pengepul awal"),
            examples = listOf("Panen ayam pada malam hari untuk menghindari stres panas, lalu telur disortir menggunakan egg tray"),
            outputs = listOf("Ternak hidup siap potong, telur terklasifikasi mutu A/B, dan susu segar bersuhu dingin"),
            commonProblems = listOf("Ternak memar atau mati saat penangkapan kasar, telur retak karena wadah tidak standar"),
            solutions = listOf("Pelatihan teknik panen ramah hewan (animal welfare), panen saat suhu sejuk, dan penggunaan wadah pelindung standar")
        ),
        SupplyChainStage(
            stepNumber = 4,
            id = "stage_processing",
            title = "Pengolahan dan Pengemasan",
            shortLabel = "Pengolahan",
            definition = "Tahap pemotongan higienis, pengolahan nilai tambah, dan pengemasan agar produk aman, awet, dan siap dipasarkan.",
            activities = listOf(
                "Pemotongan di RPH/RPA berstandar ASUH dan pencucian karkas",
                "Pemotongan bagian (parting), pembekuan, atau pengolahan (bakso, sosis, telur asin, pasteurisasi)",
                "Pengemasan vakum/food-grade lengkap dengan label tanggal dan sertifikasi halal"
            ),
            actors = listOf("Rumah Potong Hewan (RPH) / Rumah Potong Ayam (RPA)", "UMKM pengolah pangan ternak", "Unit pengemasan dan quality control"),
            examples = listOf("Karkas ayam dipotong parting, dikemas vakum 1 kg, dan disimpan pada suhu dingin 0–4 °C"),
            outputs = listOf("Daging/karkas higienis, produk olahan bernilai tambah, dan kemasan berlabel lengkap"),
            commonProblems = listOf("Kontaminasi silang akibat peralatan tidak higienis atau terputusnya pendinginan pasca potong"),
            solutions = listOf("Sanitasi alat rutin, penerapan sertifikat NKV/Halal, dan ruang dingin (chiller/freezer) memadai")
        ),
        SupplyChainStage(
            stepNumber = 5,
            id = "stage_distribution",
            title = "Distribusi dan Transportasi",
            shortLabel = "Distribusi",
            definition = "Pengiriman produk dari unit produksi atau pengolahan menuju wilayah pemasaran dengan menjaga ketepatan waktu dan suhu.",
            activities = listOf(
                "Perencanaan rute pengiriman dari sentra produksi ke kota tujuan",
                "Pengangkutan daging/susu menggunakan mobil box berpendingin (cold chain)",
                "Pengiriman ternak hidup dengan kendaraan berventilasi memadai"
            ),
            actors = listOf("Perusahaan logistik/ekspedisi ternak", "Sopir armada berpendingin", "Koordinator gudang distribusi"),
            examples = listOf("Pengiriman karkas beku dari sentra peternakan menuju pasar induk menggunakan truk berpendingin suhu -18 °C"),
            outputs = listOf("Produk tiba di titik penjualan dalam kondisi utuh, segar, dan tepat jadwal"),
            commonProblems = listOf("Keterlambatan di jalan, biaya BBM tinggi, atau suhu box pendingin naik saat perjalanan jauh"),
            solutions = listOf("Optimasi rute pengiriman, jadwal kirim malam/subuh, dan pemantauan suhu box berkala")
        ),
        SupplyChainStage(
            stepNumber = 6,
            id = "stage_retail",
            title = "Pedagang Besar dan Pengecer",
            shortLabel = "Pedagang",
            definition = "Jaringan perdagangan yang memecah volume besar menjadi ukuran eceran yang mudah dibeli masyarakat.",
            activities = listOf(
                "Penyimpanan stok sementara di gudang atau lemari pendingin toko",
                "Penentuan harga jual, penataan produk, dan promosi kepada pembeli",
                "Pelayanan penjualan partai besar (katering/restoran) maupun eceran harian"
            ),
            actors = listOf("Agen/pedagang besar", "Pedagang pasar tradisional", "Minimarket, supermarket, dan toko daging modern"),
            examples = listOf("Agen mendistribusikan 500 ikat telur ke warung sembako dan minimarket sekitar kecamatan"),
            outputs = listOf("Ketersediaan produk daging, telur, dan susu di berbagai titik belanja masyarakat"),
            commonProblems = listOf("Penumpukan stok tidak terjual, selisih harga terlalu tinggi akibat banyak perantara"),
            solutions = listOf("Pencatatan stok FIFO (First In First Out), pemesanan sesuai permintaan harian, dan kemitraan saluran pendek")
        ),
        SupplyChainStage(
            stepNumber = 7,
            id = "stage_consumer",
            title = "Konsumen Akhir",
            shortLabel = "Konsumen",
            definition = "Pengguna akhir yang membeli dan mengonsumsi produk hasil ternak untuk kebutuhan pangan keluarga maupun usaha kuliner.",
            activities = listOf(
                "Memilih produk berdasarkan kesegaran, label halal, harga, dan kemudahan akses",
                "Membeli daging, telur, susu, atau produk olahan untuk dikonsumsi",
                "Memberikan umpan balik berupa preferensi ukuran, rasa, dan kualitas kepada pasar"
            ),
            actors = listOf("Rumah tangga", "Warung makan, restoran, katering, dan hotel", "Industri kuliner dan toko kue"),
            examples = listOf("Keluarga membeli telur segar bersertifikat dan daging ayam potongan higienis untuk menu harian bergizi"),
            outputs = listOf("Kepuasan konsumen, pemenuhan gizi protein hewani, serta aliran pendapatan kembali ke seluruh rantai pasok"),
            commonProblems = listOf("Kekhawatiran terhadap kesegaran/keamanan produk atau kenaikan harga di hari raya"),
            solutions = listOf("Transparansi informasi produk pada kemasan, stabilisasi stok menjelang hari besar, dan edukasi pemilihan produk ASUH")
        )
    )

    val caseStudies: List<CaseStudy> = listOf(
        CaseStudy(
            id = "case_broiler",
            commodity = "Ayam Pedaging (Broiler)",
            title = "Anjloknya Harga Panen dan Keterlambatan Pakan pada Peternakan Ayam Pedaging",
            imageRes = R.drawable.img_poultry_supply,
            contextSummary = "Sebuah peternakan ayam pedaging berkapasitas 3.000 ekor mengalami keterlambatan pasokan pakan finisher selama 2 hari pada minggu keempat. Saat panen di hari ke-35, beberapa kandang di wilayah yang sama panen serentak sehingga pengepul menurunkan harga beli secara sepihak.",
            chainFlow = listOf(
                "Hatchery & Pabrik Pakan",
                "Peternak Broiler (3.000 ekor)",
                "Pengepul Ayam Hidup",
                "RPA / Pasar Tradisional",
                "Konsumen Akhir"
            ),
            problem = "Terjadinya penumpukan pasokan saat panen bersamaan dengan penurunan efisiensi bobot ayam akibat pakan sempat terlambat.",
            causes = listOf(
                "Pemesanan pakan dilakukan mendadak tanpa stok pengaman (buffer stock) minimal 3 hari.",
                "Tidak ada koordinasi jadwal chick-in antarpeternak di satu kecamatan.",
                "Peternak sepenuhnya bergantung pada satu pengepul ayam hidup tanpa memiliki alternatif penjualan karkas dingin."
            ),
            impacts = listOf(
                "Nilai FCR naik dari 1,55 menjadi 1,78 sehingga biaya pakan membengkak.",
                "Harga jual ayam hidup turun di bawah biaya pokok produksi (HPP).",
                "Jika panen ditunda lebih lama, biaya pakan terus berjalan dan risiko kematian akibat kepadatan meningkat."
            ),
            analysisQuestions = listOf(
                "Bagian rantai pasok mana saja yang mengalami gangguan pada kasus di atas?",
                "Mengapa keterlambatan pakan selama 2 hari dapat memengaruhi keuntungan peternak secara signifikan?",
                "Rumuskan minimal 3 solusi konkret untuk mencegah kerugian serupa pada siklus pemeliharaan berikutnya!"
            ),
            discussionGuide = "Peternak perlu menjaga stok pakan cadangan 3–5 hari, menyusun jadwal tanam bergilir dalam kelompok tani, dan bermitra dengan RPA agar sebagian hasil dapat dibekukan menjadi karkas tahan simpan."
        ),
        CaseStudy(
            id = "case_beef",
            commodity = "Sapi Potong",
            title = "Susut Bobot Sapi Potong dan Panjangnya Rantai Perantara Antardaerah",
            imageRes = R.drawable.img_cattle_goat,
            contextSummary = "Peternak sapi potong di daerah pedesaan menjual sapi siap potong melalui 3 tingkatan pedagang perantara sebelum sampai ke Rumah Potong Hewan (RPH) di kota. Perjalanan truk berlangsung pada siang hari selama 9 jam tanpa istirahat pakan dan minum.",
            chainFlow = listOf(
                "Peternak Sapi Rakyat",
                "Blantik / Pengepul Desa",
                "Pedagang Pengumpul Kabupaten",
                "Bandar Sapi Kota & RPH",
                "Pedagang Daging & Konsumen"
            ),
            problem = "Harga yang diterima peternak relatif rendah sementara harga daging di konsumen kota mahal, disertai susut bobot sapi sebesar 8% selama perjalanan.",
            causes = listOf(
                "Rantai distribusi terlalu panjang sehingga setiap perantara mengambil margin keuntungan dan biaya operasional.",
                "Pengangkutan dilakukan siang hari dalam kondisi panas tanpa pengaturan ventilasi dan waktu istirahat yang cukup.",
                "Peternak menjual sapi berdasarkan taksiran mata (tidak ditimbang menggunakan timbangan ternak)."
            ),
            impacts = listOf(
                "Pendapatan peternak kecil meskipun telah memelihara sapi berbulan-bulan.",
                "Stres transportasi menurunkan kualitas daging (berisiko daging gelap/DFD) dan menyusutkan bobot jual.",
                "Konsumen akhir membayar harga daging lebih tinggi."
            ),
            analysisQuestions = listOf(
                "Apa kerugian ekonomi yang timbul akibat panjangnya rantai perantara pada pemasaran sapi potong?",
                "Mengapa penjualan berdasarkan bobot timbang riil lebih adil daripada taksiran visual?",
                "Rancang model rantai pasok yang lebih efisien antara kelompok peternak desa dan RPH kota!"
            ),
            discussionGuide = "Penggunaan timbangan ternak kelompok, penjualan kolektif langsung ke RPH atau koperasi daging, serta pengiriman sapi pada malam hari dengan manajemen istirahat menurunkan susut bobot dan menaikkan margin peternak."
        ),
        CaseStudy(
            id = "case_egg",
            commodity = "Telur Ayam Ras",
            title = "Tingginya Kerusakan Telur saat Pengiriman ke Wilayah Kepulauan dan Kota",
            imageRes = R.drawable.img_processing_market,
            contextSummary = "Sebuah usaha ayam petelur memproduksi 150 kg telur setiap hari. Namun saat pengiriman jarak jauh menuju agen luar kota, sekitar 7% telur ditemukan retak atau pecah, dan sebagian telur yang disimpan di gudang lembap mengalami penurunan kesegaran sebelum terjual.",
            chainFlow = listOf(
                "Peternak Ayam Petelur",
                "Sortasi & Pengemasan Kandang",
                "Ekspedisi Truk Terbuka",
                "Agen & Toko Sembako",
                "Konsumen & Usaha Kue"
            ),
            problem = "Tingginya angka telur rusak (crack/pecah) dan penurunan mutu selama proses penyimpanan dan distribusi.",
            causes = listOf(
                "Penggunaan kemasan kardus bekas yang terlalu tipis dan tumpukan peti telur terlalu tinggi di bak truk.",
                "Tidak dilakukan pemisahan antara telur cangkang tipis/retak rambut dengan telur kualitas prima sebelum kirim.",
                "Gudang penyimpanan kurang berventilasi dan tidak menerapkan sistem keluar barang FIFO."
            ),
            impacts = listOf(
                "Kerugian langsung sebesar 7% dari omzet harian karena telur pecah tidak dapat dijual normal.",
                "Kepercayaan agen dan toko kue menurun karena kualitas telur tidak konsisten.",
                "Muncul komplain dari konsumen akhir akibat telur cepat encer atau busuk."
            ),
            analysisQuestions = listOf(
                "Tahapan mana saja yang menyebabkan mutu telur turun dalam studi kasus tersebut?",
                "Bagaimana strategi penanganan telur retak bersih agar tidak menjadi kerugian total?",
                "Susun standar operasional (SOP) pengemasan, gudang, dan pengiriman agar kerusakan telur turun di bawah 1%!"
            ),
            discussionGuide = "Lakukan grading ketat di kandang, gunakan egg tray kokoh atau peti kayu bersekat, batasi ketinggian tumpukan maksimal 6–7 ikat, terapkan prinsip FIFO di gudang sejuk, dan olah telur retak bersih menjadi telur asin atau bahan kue lokal."
        )
    )
}
