package com.example.data.content

import com.example.R
import com.example.data.model.ChapterCheckQuestion
import com.example.data.model.ChapterSection
import com.example.data.model.LearningChapter

object ChaptersContent {

    val chapters: List<LearningChapter> = listOf(
        LearningChapter(
            id = "bab_1",
            number = 1,
            title = "Pengenalan Rantai Pasok Agribisnis Ternak",
            subtitle = "Memahami alur terpadu dari penyediaan sarana produksi hingga meja konsumen.",
            durationMinutes = 12,
            imageRes = R.drawable.img_hero_farm,
            starterQuestion = "Pernahkah kamu berpikir dari mana telur atau daging ayam yang kita makan setiap hari berasal, dan siapa saja pihak yang terlibat sebelum sampai ke dapur?",
            sections = listOf(
                ChapterSection(
                    heading = "Apa Itu Rantai Pasok Agribisnis Ternak?",
                    body = "Rantai pasok (supply chain) agribisnis ternak adalah jaringan kerja sama yang menghubungkan seluruh pelaku usaha mulai dari penyedia sarana produksi di hulu, peternak di bagian budidaya, unit pengolahan, distributor, pedagang, hingga konsumen akhir di hilir. Tujuannya adalah memastikan produk hasil ternak seperti daging, telur, dan susu sampai ke konsumen dalam kondisi aman, segar, tepat waktu, serta menguntungkan semua pihak."
                ),
                ChapterSection(
                    heading = "Tiga Subsistem Utama Agribisnis Ternak",
                    body = "Dalam ilmu agribisnis peternakan, alur rantai pasok dibagi menjadi tiga bagian besar yang saling bergantung:",
                    bulletPoints = listOf(
                        "Subsistem Hulu (Input Produksi): penyediaan bibit unggul (DOC/bakalan), pakan, obat-obatan, vaksin, dan peralatan kandang.",
                        "Subsistem Budidaya (On-Farm): kegiatan pemeliharaan ternak di kandang hingga siap panen dengan bobot atau produksi optimal.",
                        "Subsistem Hilir (Pasca-Panen & Pemasaran): pemotongan, sortasi, pengemasan, pengolahan, distribusi berpendingin, hingga penjualan ke konsumen."
                    )
                ),
                ChapterSection(
                    heading = "Tiga Aliran Penting dalam Rantai Pasok",
                    body = "Agar rantai pasok berjalan lancar, ada tiga hal yang terus mengalir bolak-balik di antara para pelaku usaha:",
                    bulletPoints = listOf(
                        "Aliran Produk (Barang): mengalir dari hulu ke hilir (bibit dan pakan menjadi ternak hidup, lalu menjadi daging/telur/susu).",
                        "Aliran Keuangan (Uang): mengalir dari konsumen akhir kembali ke pengecer, distributor, peternak, dan pemasok input.",
                        "Aliran Informasi: mengalir dua arah, misalnya informasi permintaan pasar dari konsumen dan informasi ketersediaan stok dari peternak."
                    )
                )
            ),
            realExampleTitle = "Contoh Nyata: Rantai Pasok Ayam di Sulawesi Selatan",
            realExampleBody = "Di Kabupaten Bone dan sekitarnya, peternak mitra memesan bibit ayam (DOC) dan pakan komersial dari perusahaan pemasok input. Selama 30–35 hari ayam dipelihara hingga bobot ±1,8–2,0 kg, kemudian dipanen oleh pengepul atau rumah potong ayam (RPA), dikemas higienis, lalu didistribusikan ke pasar tradisional dan warung makan.",
            summaryPoints = listOf(
                "Rantai pasok menghubungkan pelaku hulu, budidaya (on-farm), dan hilir sampai konsumen akhir.",
                "Tiga aliran utama rantai pasok adalah aliran produk, aliran keuangan, dan aliran informasi.",
                "Gangguan pada satu mata rantai—misalnya pakan terlambat atau transportasi macet—akan memengaruhi seluruh usaha."
            ),
            checkQuestion = ChapterCheckQuestion(
                question = "Manakah yang termasuk ke dalam subsistem hulu dalam rantai pasok agribisnis ternak?",
                options = listOf(
                    "Penjualan daging ayam potong di pasar swalayan",
                    "Penyediaan bibit unggul (DOC), pakan, dan vaksin ternak",
                    "Pengolahan susu segar menjadi keju dan yogurt",
                    "Pengiriman karkas beku menggunakan truk berpendingin"
                ),
                correctIndex = 1,
                explanation = "Subsistem hulu berfokus pada penyediaan sarana produksi sebelum proses pemeliharaan dimulai, seperti bibit, pakan, obat, vaksin, dan peralatan kandang."
            )
        ),
        LearningChapter(
            id = "bab_2",
            number = 2,
            title = "Penyediaan Input Produksi",
            subtitle = "Menjamin kualitas bibit, pakan, obat-obatan, dan perlengkapan kandang di sektor hulu.",
            durationMinutes = 14,
            imageRes = R.drawable.img_poultry_supply,
            starterQuestion = "Mengapa peternak yang memelihara ternak dengan cara yang sama bisa memperoleh hasil panen yang berbeda jika bibit dan pakannya berbeda kualitas?",
            sections = listOf(
                ChapterSection(
                    heading = "Peran Strategis Sektor Hulu",
                    body = "Keberhasilan usaha peternakan sangat ditentukan oleh kualitas input produksi. Di bidang peternakan dikenal prinsip bahwa bibit unggul dan pakan bermutu adalah modal dasar efisiensi. Sekitar 60%–70% biaya produksi peternakan unggas berasal dari pakan."
                ),
                ChapterSection(
                    heading = "Komponen Utama Input Produksi Ternak",
                    body = "Setiap pengelola usaha ternak wajib memeriksa empat komponen input utama sebelum memulai siklus pemeliharaan:",
                    bulletPoints = listOf(
                        "Bibit Ternak Unggul: DOC (Day Old Chick) bersertifikat bebas penyakit, anak kambing/domba sehat, atau bakalan sapi dengan pertambahan bobot harian tinggi.",
                        "Pakan Ternak Seimbang: pakan konsentrat, hijauan segar (rumput gajah/odor, leguminosa), serta pakan starter, grower, dan finisher sesuai fase umur.",
                        "Obat, Vaksin, dan Vitamin: untuk mencegah penyakit menular seperti ND/Tetelo, AI, PMK, atau cacingan serta menjaga daya tahan ternak.",
                        "Sarana Kandang dan Air Bersih: tempat pakan, tempat minum otomatis, pemanas (brooder), tirai kandang, serta pasokan air bersih."
                    )
                ),
                ChapterSection(
                    heading = "Kriteria Memilih Pemasok Input yang Andal",
                    body = "Pemasok input tidak boleh dipilih hanya berdasarkan harga paling murah. Peternak SMK harus mengevaluasi ketepatan waktu pengiriman, sertifikat kesehatan/mutu, tanggal kedaluwarsa pakan, serta layanan pendampingan teknis."
                )
            ),
            realExampleTitle = "Contoh Nyata: Pengadaan Pakan Sapi Potong Berbasis Potensi Lokal",
            realExampleBody = "Kelompok peternak di daerah pertanian dapat menekan biaya input pakan sapi dengan memanfaatkan limbah pertanian lokal seperti jerami padi fermentasi, dedak padi, dan bungkil kelapa yang dipadukan dengan hijauan unggul, tanpa bergantung 100% pada pakan pabrikan mahal.",
            summaryPoints = listOf(
                "Input produksi meliputi bibit unggul, pakan seimbang, obat/vaksin, serta peralatan kandang.",
                "Pakan menyumbang proporsi biaya terbesar (60%–70%) dalam agribisnis ternak intensif.",
                "Pemilihan pemasok yang tepat menjaga kualitas produk sekaligus mencegah keterlambatan produksi."
            ),
            checkQuestion = ChapterCheckQuestion(
                question = "Komponen input yang biasanya menyerap biaya terbesar (60%–70%) dalam budidaya ayam pedaging adalah...",
                options = listOf(
                    "Listrik dan penerangan kandang",
                    "Pakan ternak",
                    "Kemasan plastik pasca panen",
                    "Biaya administrasi kantor"
                ),
                correctIndex = 1,
                explanation = "Pakan merupakan komponen biaya terbesar dalam agribisnis ternak (sekitar 60%–70% total biaya operasional), sehingga efisiensi pakan (FCR) sangat krusial."
            )
        ),
        LearningChapter(
            id = "bab_3",
            number = 3,
            title = "Proses Produksi Ternak",
            subtitle = "Mengelola pemeliharaan, kesehatan, biosekuriti, dan pencatatan di kandang.",
            durationMinutes = 15,
            imageRes = R.drawable.img_cattle_goat,
            starterQuestion = "Apa yang terjadi jika kandang ternak jarang dibersihkan, padat berlebihan, dan tidak memiliki jadwal pemberian pakan yang teratur?",
            sections = listOf(
                ChapterSection(
                    heading = "Inti Kegiatan Budidaya (On-Farm)",
                    body = "Proses produksi ternak adalah tahap mengubah input produksi (bibit, pakan, tenaga, manajemen) menjadi ternak siap panen atau produk primer (telur dan susu). Tahap ini menuntut kedisiplinan harian, pengamatan kondisi ternak, dan penerapan kesejahteraan hewan."
                ),
                ChapterSection(
                    heading = "Pilar Manajemen Proses Produksi",
                    body = "Agar pertumbuhan ternak optimal dan angka kematian (mortalitas) rendah, peternak menerapkan lima pilar berikut:",
                    bulletPoints = listOf(
                        "Manajemen Perkandangan: menjaga suhu, kelembapan, sirkulasi udara, dan kepadatan ideal agar ternak tidak stres panas.",
                        "Pemberian Pakan dan Minum Terjadwal: menyesuaikan dosis dan kandungan gizi dengan umur serta bobot badan ternak.",
                        "Biosekuriti Ketat: membatasi tamu masuk kandang, menyediakan bak celup alas kaki disinfektan, dan menjaga kebersihan litter/lantai.",
                        "Program Kesehatan dan Vaksinasi: vaksinasi tepat jadwal dan isolasi segera jika ada ternak yang menunjukkan gejala sakit.",
                        "Recording (Pencatatan Harian): mencatat konsumsi pakan, bobot mingguan, kematian, dan biaya untuk menghitung FCR (Feed Conversion Ratio)."
                    )
                ),
                ChapterSection(
                    heading = "Memahami Feed Conversion Ratio (FCR)",
                    body = "FCR adalah perbandingan antara jumlah pakan yang dihabiskan dengan pertambahan bobot badan ternak. Semakin kecil nilai FCR (misalnya ayam pedaging 1,5 dibanding 1,9), semakin hemat pakan dan semakin efisien proses produksinya."
                )
            ),
            realExampleTitle = "Contoh Nyata: Pengaturan Masa Brooding Ayam Pedaging",
            realExampleBody = "Pada umur 1–14 hari (fase brooding), anak ayam belum mampu mengatur suhu tubuhnya sendiri. Peternak memasang pemanas dan tirai kandang yang teratur serta memberikan air gula/vitamin saat DOC baru datang. Hasilnya, tingkat hidup mencapai di atas 97% dan pertumbuhan minggu pertama seragam.",
            summaryPoints = listOf(
                "Proses produksi mengubah bibit dan pakan menjadi ternak siap panen atau produk primer.",
                "Keberhasilan on-farm ditopang oleh manajemen kandang, pakan, biosekuriti, kesehatan, dan pencatatan (recording).",
                "Nilai FCR yang rendah menunjukkan pemanfaatan pakan yang sangat efisien."
            ),
            checkQuestion = ChapterCheckQuestion(
                question = "Tujuan utama penerapan biosekuriti di area kandang peternakan adalah...",
                options = listOf(
                    "Menaikkan harga jual pupuk kandang di pasar",
                    "Mencegah masuk dan menyebarnya bibit penyakit ke dalam populasi ternak",
                    "Mengurangi jumlah pekerja yang mencatat konsumsi pakan",
                    "Mempercepat pengemasan daging di supermarket"
                ),
                correctIndex = 1,
                explanation = "Biosekuriti adalah rangkaian tindakan pencegahan untuk melindungi ternak dari masuk dan menyebarnya agen penyakit menular."
            )
        ),
        LearningChapter(
            id = "bab_4",
            number = 4,
            title = "Pengolahan Hasil Ternak",
            subtitle = "Menjaga mutu, higienitas, pengemasan, dan nilai tambah produk pascapanen.",
            durationMinutes = 14,
            imageRes = R.drawable.img_processing_market,
            starterQuestion = "Mengapa susu segar yang dibiarkan di suhu ruang cepat basi, sedangkan susu pasteurisasi dalam botol tertutup bertahan lebih lama dan bernilai jual lebih tinggi?",
            sections = listOf(
                ChapterSection(
                    heading = "Karakteristik Produk Peternakan",
                    body = "Produk hasil ternak seperti daging, susu, dan telur kaya protein dan air, sehingga sangat mudah rusak (perishable) jika tidak segera ditangani dengan benar. Penanganan pascapanen dan pengolahan bertujuan mempertahankan mutu, memperpanjang daya simpan, menjamin keamanan pangan (ASUH: Aman, Sehat, Utuh, Halal), dan memberi nilai tambah ekonomi."
                ),
                ChapterSection(
                    heading = "Tahapan Penanganan dan Pengolahan",
                    body = "Dalam rantai pasok modern, pengolahan hasil ternak terbagi menjadi dua tingkat:",
                    bulletPoints = listOf(
                        "Penanganan Primer (Fresh Handling): pemotongan hewan di RPH/RPA berstandar higienis, pencucian dan sortasi ukuran telur (grading), serta pendinginan awal (chilling) pada suhu 0–4 °C.",
                        "Pengolahan Lanjutan (Value Added): pembuatan bakso, nugget, sosis, telur asin, susu pasteurisasi, yogurt, hingga daging potong beku dalam kemasan vakum.",
                        "Pengemasan dan Pelabelan: menggunakan kemasan food-grade yang melindungi produk dari kontaminasi debu/mikroba serta mencantumkan tanggal produksi, berat bersih, dan label halal."
                    )
                ),
                ChapterSection(
                    heading = "Prinsip Keamanan Pangan ASUH",
                    body = "Setiap unit pengolahan wajib memastikan produk memenuhi standar ASUH: Aman (bebas residu antibiotik dan bakteri berbahaya), Sehat (mengandung gizi utuh), Utuh (tidak tercampur bahan lain), dan Halal (disembelih dan diproses sesuai syariat)."
                )
            ),
            realExampleTitle = "Contoh Nyata: Nilai Tambah Telur Asin dan Pengemasan Ayam Parting",
            realExampleBody = "Daripada hanya menjual ayam utuh dengan harga fluktuatif, unit pengolahan skala SMK memotong ayam menjadi bagian dada, paha, dan sayap (parting), mengemasnya secara vakum berlabel higienis, serta mengolah telur retak bersih menjadi telur asin. Keuntungan bersih meningkat 20%–35%.",
            summaryPoints = listOf(
                "Produk ternak bersifat mudah rusak sehingga memerlukan penanganan higienis dan pengendalian suhu.",
                "Prinsip ASUH (Aman, Sehat, Utuh, Halal) adalah syarat mutlak produk pangan asal hewan.",
                "Pengolahan dan pengemasan yang baik memperpanjang umur simpan sekaligus meningkatkan nilai jual."
            ),
            checkQuestion = ChapterCheckQuestion(
                question = "Arti singkatan prinsip mutu produk pangan asal hewan 'ASUH' adalah...",
                options = listOf(
                    "Asli, Segar, Unggul, Hemat",
                    "Aman, Sehat, Utuh, Halal",
                    "Alami, Stabil, Unik, Higienis",
                    "Angkut, Simpan, Urus, Hidangkan"
                ),
                correctIndex = 1,
                explanation = "Standar resmi pangan asal hewan di Indonesia adalah ASUH: Aman, Sehat, Utuh, dan Halal."
            )
        ),
        LearningChapter(
            id = "bab_5",
            number = 5,
            title = "Distribusi dan Pemasaran",
            subtitle = "Menghubungkan produk dari kandang dan unit olahan menuju konsumen akhir.",
            durationMinutes = 13,
            imageRes = R.drawable.img_processing_market,
            starterQuestion = "Mengapa harga daging ayam atau telur di peternak bisa jauh berbeda dengan harga yang dibayar ibu rumah tangga di pasar atau minimarket?",
            sections = listOf(
                ChapterSection(
                    heading = "Fungsi Distribusi dan Pemasaran",
                    body = "Distribusi adalah kegiatan memindahkan dan menyalurkan produk dari produsen atau unit pengolahan hingga tersedia di tempat yang mudah dijangkau konsumen. Tanpa sistem distribusi yang baik, hasil ternak yang melimpah di sentra produksi akan menumpuk dan mengalami penurunan harga drastis."
                ),
                ChapterSection(
                    heading = "Pelaku Utama dalam Saluran Distribusi",
                    body = "Tergantung panjang pendeknya rantai, beberapa pelaku yang berperan antara lain:",
                    bulletPoints = listOf(
                        "Pedagang Pengumpul (Pengepul): membeli ternak hidup atau telur langsung dari kandang peternak.",
                        "Pedagang Besar / Distributor: memiliki gudang penyimpanan dingin (cold storage) dan armada angkut dalam volume besar.",
                        "Pengecer (Retailer): pedagang pasar tradisional, toko daging, minimarket, hingga penjual sayur keliling.",
                        "Pemasaran Digital / Kemitraan Langsung: koperasi peternak atau toko online yang menyalurkan produk langsung ke rumah makan, katering, dan konsumen akhir."
                    )
                ),
                ChapterSection(
                    heading = "Rantai Dingin (Cold Chain) dalam Transportasi",
                    body = "Pengangkutan daging segar, karkas beku, dan susu pasteurisasi wajib mempertahankan suhu dingin selama perjalanan. Untuk ternak hidup (sapi, kambing, ayam), pengangkutan harus dilakukan pada pagi/malam hari dengan ventilasi baik untuk mencegah susut bobot dan stres."
                )
            ),
            realExampleTitle = "Contoh Nyata: Saluran Pendek vs Saluran Panjang",
            realExampleBody = "Pada saluran panjang, telur melewati peternak -> pengepul desa -> agen kota -> pedagang pasar -> konsumen, sehingga margin terbagi ke banyak pihak. Pada saluran pendek, peternak bermitra langsung dengan koperasi sekolah, hotel, atau toko pangan lokal sehingga harga lebih stabil dan telur lebih segar.",
            summaryPoints = listOf(
                "Distribusi menjamin produk ternak tersedia tepat waktu, tepat lokasi, dan tetap segar.",
                "Pelaku distribusi mencakup pengepul, pedagang besar, pengecer, hingga mitra digital.",
                "Penerapan rantai dingin dan pemangkasan perantara berlebihan membantu menjaga mutu dan harga."
            ),
            checkQuestion = ChapterCheckQuestion(
                question = "Mengapa pengangkutan ternak hidup seperti sapi potong atau ayam pedaging sebaiknya dilakukan pada waktu pagi atau malam hari?",
                options = listOf(
                    "Karena harga bahan bakar kendaraan lebih murah di malam hari",
                    "Untuk mengurangi stres panas dan mencegah penyusutan bobot ternak selama perjalanan",
                    "Agar ternak tidak perlu diperiksa kesehatannya",
                    "Supaya sopir tidak perlu menggunakan kendaraan berventilasi"
                ),
                correctIndex = 1,
                explanation = "Suhu udara yang lebih sejuk pada pagi atau malam hari menurunkan risiko heat stress (stres panas), kematian, dan susut bobot selama transportasi."
            )
        ),
        LearningChapter(
            id = "bab_6",
            number = 6,
            title = "Efisiensi Rantai Pasok Agribisnis Ternak",
            subtitle = "Mengidentifikasi pemborosan, menganalisis kendala, dan membangun strategi rantai pasok yang tangguh.",
            durationMinutes = 15,
            imageRes = R.drawable.img_hero_farm,
            starterQuestion = "Bagaimana cara agar peternak tetap memperoleh keuntungan layak sementara konsumen tetap mampu membeli produk ternak dengan harga terjangkau?",
            sections = listOf(
                ChapterSection(
                    heading = "Konsep Efisiensi Rantai Pasok",
                    body = "Efisiensi rantai pasok berarti menghasilkan produk berkualitas tinggi dengan biaya serendah mungkin, waktu tunggu sesingkat mungkin, tingkat kerusakan sekecil mungkin, serta pembagian keuntungan yang adil di setiap mata rantai."
                ),
                ChapterSection(
                    heading = "Sumber Inefisiensi yang Sering Terjadi",
                    body = "Dalam praktik agribisnis ternak di Indonesia, pemborosan sering muncul akibat beberapa hal:",
                    bulletPoints = listOf(
                        "Ketidakseimbangan Pasokan dan Permintaan: panen serentak membuat harga anjlok, sementara kelangkaan bibit memicu lonjakan harga.",
                        "Kehilangan Pasca-Panen (Susut & Kerusakan): telur pecah karena kemasan rapuh atau daging rusak karena tidak ada pendinginan.",
                        "Rantai Distribusi Terlalu Panjang: terlalu banyak perantara menaikkan harga konsumen tetapi menekan harga di tingkat peternak.",
                        "Kurangnya Pencatatan dan Informasi Pasar: peternak memanen tanpa mengetahui kebutuhan ukuran pasar atau tidak mencatat FCR."
                    )
                ),
                ChapterSection(
                    heading = "Strategi Meningkatkan Efisiensi Rantai Pasok",
                    body = "Siswa agribisnis ternak dapat merancang solusi efisiensi melalui langkah nyata berikut:",
                    bulletPoints = listOf(
                        "Kemitraan & Koperasi Peternak: membeli pakan dan bibit secara kolektif agar harga input lebih murah dan posisi tawar lebih kuat.",
                        "Perencanaan Jadwal Produksi (Scheduling): mengatur masa tanam/chick-in agar panen berkesinambungan sesuai permintaan pasar.",
                        "Standardisasi Mutu & Kemasan: penggunaan egg tray kokoh, RPA higienis, dan rantai dingin untuk menekan kerusakan.",
                        "Digitalisasi Informasi Pasar: memanfaatkan grup informasi harga, pencatatan digital, dan pemesanan langsung dari restoran atau rumah tangga."
                    )
                )
            ),
            realExampleTitle = "Contoh Nyata: Koperasi Peternak Ayam Petelur Terpadu",
            realExampleBody = "Sebuah kelompok peternak menggabungkan pembelian jagung langsung dari petani saat panen raya, mengolah pakan mandiri terstandar, menggunakan rak telur plastik standar, dan memasok langsung ke jaringan toko roti dan pasar lokal. Biaya pakan turun 12% dan telur pecah turun dari 5% menjadi di bawah 1%.",
            summaryPoints = listOf(
                "Efisiensi rantai pasok menekan biaya, mempercepat aliran barang, dan mengurangi susut kerusakan.",
                "Pemborosan sering berasal dari FCR tinggi, rantai terlalu panjang, dan buruknya penanganan pascapanen.",
                "Kemitraan kolektif, perencanaan jadwal panen, rantai dingin, dan informasi pasar digital adalah kunci efisiensi."
            ),
            checkQuestion = ChapterCheckQuestion(
                question = "Langkah paling efektif untuk menekan tingginya biaya input pakan bagi peternak skala kecil adalah...",
                options = listOf(
                    "Mengurangi jatah pakan harian ternak secara drastis",
                    "Membentuk kelompok/koperasi untuk pembelian bahan baku pakan secara kolektif dan terstandar",
                    "Menunda waktu panen selama dua minggu tanpa pencatatan",
                    "Menambah jumlah pedagang perantara di pasar"
                ),
                correctIndex = 1,
                explanation = "Pembelian kolektif melalui kelompok atau koperasi memberi harga grosir lebih rendah serta memastikan mutu bahan baku pakan tetap terjaga."
            )
        )
    )
}
