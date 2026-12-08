package com.example.data.content

import com.example.data.model.MultipleChoiceQuestion
import com.example.data.model.QuestionDifficulty
import com.example.data.model.ReflectionPrompt

object AssessmentContent {

    val quizQuestions: List<MultipleChoiceQuestion> = listOf(
        MultipleChoiceQuestion(
            id = "q_1",
            question = "Pengertian paling tepat dari rantai pasok (supply chain) agribisnis ternak adalah...",
            options = listOf(
                "Kegiatan memberi makan ternak di dalam kandang saja",
                "Jaringan terpadu dari penyediaan input produksi, budidaya, pengolahan, distribusi hingga konsumen akhir",
                "Proses menjual daging hanya melalui media sosial",
                "Pembuatan kandang ternak berbahan baja ringan"
            ),
            correctIndex = 1,
            explanation = "Rantai pasok agribisnis ternak mencakup seluruh mata rantai dari sektor hulu (input), on-farm (budidaya), hingga hilir (pengolahan, distribusi, konsumen).",
            topicTag = "Bab 1"
        ),
        MultipleChoiceQuestion(
            id = "q_2",
            question = "Tiga aliran utama yang selalu bergerak dalam rantai pasok agribisnis ternak adalah...",
            options = listOf(
                "Aliran air, aliran udara, dan aliran listrik",
                "Aliran produk, aliran keuangan, dan aliran informasi",
                "Aliran pupuk, aliran bibit, dan aliran pakan",
                "Aliran pekerja, aliran truk, dan aliran gudang"
            ),
            correctIndex = 1,
            explanation = "Dalam manajemen rantai pasok, terdapat aliran barang/produk (hulu ke hilir), aliran uang (hilir ke hulu), serta aliran informasi dua arah.",
            topicTag = "Bab 1"
        ),
        MultipleChoiceQuestion(
            id = "q_3",
            question = "Dalam struktur agribisnis ternak, pabrik pakan dan perusahaan pembibitan (hatchery) termasuk dalam subsistem...",
            options = listOf(
                "Subsistem Hulu (Input Produksi)",
                "Subsistem Budidaya (On-Farm)",
                "Subsistem Pemasaran Akhir",
                "Subsistem Konsumsi"
            ),
            correctIndex = 0,
            explanation = "Subsistem hulu bertugas menyediakan sarana produksi sebelum ternak dipelihara, meliputi bibit, pakan, obat, dan alat kandang.",
            topicTag = "Bab 2"
        ),
        MultipleChoiceQuestion(
            id = "q_4",
            question = "Persentase biaya pakan terhadap total biaya operasional usaha ayam pedaging umumnya berkisar...",
            options = listOf(
                "10% – 15%",
                "25% – 30%",
                "60% – 70%",
                "90% – 95%"
            ),
            correctIndex = 2,
            explanation = "Pakan menyerap sekitar 60%–70% biaya produksi peternakan intensif sehingga manajemen pakan sangat menentukan keuntungan.",
            topicTag = "Bab 2"
        ),
        MultipleChoiceQuestion(
            id = "q_5",
            question = "Apa singkatan dari DOC dalam agribisnis peternakan unggas?",
            options = listOf(
                "Data Operasional Cerdas",
                "Day Old Chick (anak ayam umur satu hari)",
                "Daftar Obat Cacing",
                "Distribusi Olahan Cepat"
            ),
            correctIndex = 1,
            explanation = "DOC adalah Day Old Chick, yaitu bibit anak ayam berumur satu hari yang baru menetas dari mesin penetas.",
            topicTag = "Bab 2"
        ),
        MultipleChoiceQuestion(
            id = "q_6",
            question = "Angka FCR (Feed Conversion Ratio) sebesar 1,50 pada ayam pedaging berarti...",
            options = listOf(
                "Dibutuhkan 1,50 kg pakan untuk menghasilkan 1 kg bobot badan ayam",
                "Setiap hari ayam hanya makan 1,50 gram pakan",
                "Keuntungan peternak sebesar 1,50 juta rupiah per hari",
                "Jumlah ayam mati mencapai 1,50% setiap jam"
            ),
            correctIndex = 0,
            explanation = "FCR menunjukkan efisiensi pakan: rasio jumlah pakan yang dikonsumsi (kg) dibagi bobot badan yang dihasilkan (kg). Semakin kecil FCR semakin hemat.",
            topicTag = "Bab 3"
        ),
        MultipleChoiceQuestion(
            id = "q_7",
            question = "Tindakan menyediakan bak celup disinfektan di pintu kandang dan membatasi tamu masuk merupakan penerapan...",
            options = listOf(
                "Pengolahan primer",
                "Biosekuriti kandang",
                "Saluran pemasaran panjang",
                "Grading hasil panen"
            ),
            correctIndex = 1,
            explanation = "Biosekuriti bertujuan mencegah bibit penyakit terbawa dari luar ke dalam lingkungan kandang.",
            topicTag = "Bab 3"
        ),
        MultipleChoiceQuestion(
            id = "q_8",
            question = "Kegiatan pencatatan harian di kandang meliputi konsumsi pakan, bobot ternak, dan mortalitas disebut...",
            options = listOf(
                "Brooding",
                "Recording",
                "Pasteurisasi",
                "Chilling"
            ),
            correctIndex = 1,
            explanation = "Recording adalah pencatatan data teknis dan keuangan harian di kandang untuk bahan evaluasi efisiensi.",
            topicTag = "Bab 3"
        ),
        MultipleChoiceQuestion(
            id = "q_9",
            question = "Produk daging, telur, dan susu tergolong komoditas perishable, artinya...",
            options = listOf(
                "Dapat disimpan bertahun-tahun tanpa pendingin",
                "Mudah rusak jika tidak ditangani secara higienis dan terkendali suhunya",
                "Hanya bisa dijual di luar negeri",
                "Tidak memerlukan kemasan saat didistribusikan"
            ),
            correctIndex = 1,
            explanation = "Produk asal hewan kaya protein dan air sehingga sangat mudah mengalami kerusakan mikrobiologis jika dibiarkan di suhu ruang.",
            topicTag = "Bab 4"
        ),
        MultipleChoiceQuestion(
            id = "q_10",
            question = "Suhu penyimpanan dingin (chilling) yang direkomendasikan untuk menjaga kesegaran karkas ayam segar adalah...",
            options = listOf(
                "0 °C – 4 °C",
                "15 °C – 20 °C",
                "28 °C – 32 °C",
                "45 °C – 50 °C"
            ),
            correctIndex = 0,
            explanation = "Suhu chilling 0–4 °C menghambat pertumbuhan bakteri pembusuk tanpa membekukan jaringan daging secara keras.",
            topicTag = "Bab 4"
        ),
        MultipleChoiceQuestion(
            id = "q_11",
            question = "Pengelompokan telur berdasarkan ukuran, berat, dan kebersihan cangkang disebut...",
            options = listOf(
                "Hatching",
                "Grading",
                "Brooding",
                "Feeding"
            ),
            correctIndex = 1,
            explanation = "Grading adalah penyortiran produk menurut standar mutu dan ukuran agar harga jual sesuai kualitas.",
            topicTag = "Bab 4"
        ),
        MultipleChoiceQuestion(
            id = "q_12",
            question = "Sistem distribusi produk hewani yang menjaga suhu rendah secara konsisten dari tempat pengolahan hingga konsumen disebut...",
            options = listOf(
                "Open House System",
                "Cold Chain (Rantai Dingin)",
                "Inti-Plasma",
                "Feedlot System"
            ),
            correctIndex = 1,
            explanation = "Cold chain menjaga produk segar/beku tetap berada pada suhu dingin aman sepanjang perjalanan distribusi dan penyimpanan.",
            topicTag = "Bab 5"
        ),
        MultipleChoiceQuestion(
            id = "q_13",
            question = "Mengapa saluran distribusi yang terlalu panjang sering merugikan peternak sekaligus konsumen?",
            options = listOf(
                "Karena ternak tumbuh terlalu cepat",
                "Karena margin keuntungan terbagi ke banyak perantara sehingga harga beli di peternak tertekan dan harga konsumen tinggi",
                "Karena konsumen tidak suka membeli daging segar",
                "Karena pabrik pakan berhenti berproduksi"
            ),
            correctIndex = 1,
            explanation = "Setiap perantara mengambil margin dan biaya transportasi, membuat selisih harga kandang dan pasar semakin lebar.",
            topicTag = "Bab 5"
        ),
        MultipleChoiceQuestion(
            id = "q_14",
            question = "Prinsip pengelolaan stok barang di gudang dengan mengeluarkan produk yang lebih dulu masuk disebut...",
            options = listOf(
                "FIFO (First In, First Out)",
                "FCR (Feed Conversion Ratio)",
                "DOC (Day Old Chick)",
                "ASUH (Aman, Sehat, Utuh, Halal)"
            ),
            correctIndex = 0,
            explanation = "FIFO memastikan produk yang datang lebih awal dijual lebih dulu agar tidak kedaluwarsa atau menurun kesegarannya.",
            topicTag = "Bab 6"
        ),
        MultipleChoiceQuestion(
            id = "q_15",
            question = "Upaya paling tepat bagi kelompok peternak untuk menghindari anjloknya harga akibat panen serentak adalah...",
            options = listOf(
                "Menghentikan pemberian minum ternak",
                "Mengatur jadwal chick-in bergilir dan bekerja sama dengan RPA/cold storage",
                "Menjual ternak tanpa menimbang bobotnya",
                "Membuang kelebihan hasil panen"
            ),
            correctIndex = 1,
            explanation = "Penjadwalan produksi bergilir dan penyimpanan beku melalui RPA menjaga pasokan pasar tetap seimbang.",
            topicTag = "Bab 6"
        )
    )

    // 20 soal Evaluasi Akhir: Mudah 30% (6 soal), Sedang 40% (8 soal), Sulit 30% (6 soal)
    val evaluationQuestions: List<MultipleChoiceQuestion> = listOf(
        // MUDAH (6 soal)
        MultipleChoiceQuestion(
            id = "ev_1",
            question = "Pihak yang menggunakan atau mengonsumsi produk daging, telur, dan susu di ujung akhir rantai pasok disebut...",
            options = listOf("Pemasok input", "Distributor", "Konsumen akhir", "Pengepul desa"),
            correctIndex = 2,
            explanation = "Konsumen akhir berada di posisi hilir paling ujung yang membeli produk untuk dikonsumsi atau diolah rumah tangga/kuliner.",
            difficulty = QuestionDifficulty.MUDAH,
            topicTag = "Bab 1"
        ),
        MultipleChoiceQuestion(
            id = "ev_2",
            question = "Berikut ini yang merupakan contoh input produksi pada usaha penggemukan sapi potong adalah...",
            options = listOf(
                "Sapi bakalan, hijauan rumput, dan konsentrat",
                "Daging sapi kemasan di supermarket",
                "Bakso sapi siap saji",
                "Mobil pengantar daging ke restoran"
            ),
            correctIndex = 0,
            explanation = "Bakalan, hijauan, dan konsentrat adalah sarana produksi yang dibutuhkan pada awal/proses budidaya.",
            difficulty = QuestionDifficulty.MUDAH,
            topicTag = "Bab 2"
        ),
        MultipleChoiceQuestion(
            id = "ev_3",
            question = "Tempat pemotongan ternak unggas yang menerapkan standar kebersihan dan kehalalan disebut...",
            options = listOf("Poultry Shop", "Rumah Potong Ayam (RPA)", "Hatchery", "Gudang Pakan"),
            correctIndex = 1,
            explanation = "RPA adalah fasilitas khusus untuk pemotongan ayam secara higienis dan halal.",
            difficulty = QuestionDifficulty.MUDAH,
            topicTag = "Bab 4"
        ),
        MultipleChoiceQuestion(
            id = "ev_4",
            question = "Salah satu contoh pengolahan nilai tambah dari telur ayam adalah...",
            options = listOf(
                "Menjual telur kotor tanpa dibersihkan",
                "Mengolah menjadi telur asin atau tepung telur",
                "Menumpuk telur di bak truk tanpa sekat",
                "Membiarkan telur di suhu panas"
            ),
            correctIndex = 1,
            explanation = "Pengolahan menjadi telur asin memperpanjang masa simpan sekaligus meningkatkan harga jual.",
            difficulty = QuestionDifficulty.MUDAH,
            topicTag = "Bab 4"
        ),
        MultipleChoiceQuestion(
            id = "ev_5",
            question = "Huruf 'U' pada prinsip keamanan pangan asal hewan ASUH berarti...",
            options = listOf("Unggul", "Utuh", "Unik", "Utama"),
            correctIndex = 1,
            explanation = "ASUH berarti Aman, Sehat, Utuh (tidak dipalsukan/dicampur bahan lain), dan Halal.",
            difficulty = QuestionDifficulty.MUDAH,
            topicTag = "Bab 4"
        ),
        MultipleChoiceQuestion(
            id = "ev_6",
            question = "Pelaku usaha yang membeli hasil panen langsung dari peternak dalam jumlah tertentu untuk disalurkan ke agen disebut...",
            options = listOf("Pedagang pengumpul (pengepul)", "Dokter hewan", "Produsen pakan", "Konsumen rumah tangga"),
            correctIndex = 0,
            explanation = "Pengepul mengumpulkan hasil ternak dari kandang peternak sebelum diteruskan ke pasar atau pedagang besar.",
            difficulty = QuestionDifficulty.MUDAH,
            topicTag = "Bab 5"
        ),

        // SEDANG (8 soal)
        MultipleChoiceQuestion(
            id = "ev_7",
            question = "Mengapa aliran informasi dalam rantai pasok harus berjalan dua arah antara peternak dan pasar?",
            options = listOf(
                "Agar peternak mengetahui kebutuhan ukuran/jumlah pasar dan pasar mengetahui kesiapan jadwal panen",
                "Supaya harga pakan bisa disembunyikan dari peternak",
                "Agar konsumen datang langsung menangkap ayam di kandang",
                "Untuk menambah panjang rantai distribusi"
            ),
            correctIndex = 0,
            explanation = "Aliran informasi dua arah menyelaraskan jadwal produksi di kandang dengan volume serta spesifikasi yang dibutuhkan pasar.",
            difficulty = QuestionDifficulty.SEDANG,
            topicTag = "Bab 1"
        ),
        MultipleChoiceQuestion(
            id = "ev_8",
            question = "Jika peternak membeli DOC dari pemasok yang tidak bersertifikat hanya karena harga murah, risiko paling langsung yang muncul pada minggu pertama adalah...",
            options = listOf(
                "Kematian awal tinggi dan pertumbuhan bobot ayam tidak seragam",
                "Telur yang dihasilkan langsung berwarna keemasan",
                "Biaya listrik kandang menjadi nol",
                "Harga daging di pasar otomatis naik"
            ),
            correctIndex = 0,
            explanation = "DOC berkualitas rendah rentan membawa penyakit bawaan dan memiliki daya hidup lemah pada fase brooding.",
            difficulty = QuestionDifficulty.SEDANG,
            topicTag = "Bab 2"
        ),
        MultipleChoiceQuestion(
            id = "ev_9",
            question = "Pada fase brooding (umur 1–14 hari), hal paling krusial yang harus diperhatikan pengelola kandang adalah...",
            options = listOf(
                "Pemanas (suhu kandang stabil), akses air minum & pakan starter yang mudah dijangkau",
                "Pemberian pakan finisher berbutir kasar",
                "Pemotongan di RPH",
                "Pemasangan label harga ritel"
            ),
            correctIndex = 0,
            explanation = "Anak ayam fase brooding belum mampu mengatur suhu tubuhnya sendiri sehingga suhu brooder dan akses pakan/air sangat menentukan.",
            difficulty = QuestionDifficulty.SEDANG,
            topicTag = "Bab 3"
        ),
        MultipleChoiceQuestion(
            id = "ev_10",
            question = "Apa dampak langsung dari tidak adanya pencatatan (recording) harian selama pemeliharaan ternak?",
            options = listOf(
                "Peternak sulit menghitung FCR, biaya pokok produksi, dan terlambat mendeteksi pemborosan pakan",
                "Ternak menjadi lebih kebal terhadap penyakit",
                "Proses pengiriman ke kota menjadi lebih cepat",
                "Kualitas daging otomatis memenuhi standar ekspor"
            ),
            correctIndex = 0,
            explanation = "Tanpa recording, peternak tidak memiliki data akurat untuk mengukur efisiensi usaha maupun mengevaluasi penyebab kerugian.",
            difficulty = QuestionDifficulty.SEDANG,
            topicTag = "Bab 3"
        ),
        MultipleChoiceQuestion(
            id = "ev_11",
            question = "Kelebihan penggunaan kemasan vakum (kedap udara) pada daging olahan atau karkas beku adalah...",
            options = listOf(
                "Menghambat oksidasi dan pertumbuhan bakteri aerob sehingga daya simpan jauh lebih lama",
                "Membuat daging tidak perlu disimpan di lemari pendingin selamanya",
                "Mengubah daging ayam menjadi daging sapi",
                "Menghilangkan kebutuhan label halal"
            ),
            correctIndex = 0,
            explanation = "Kemasan vakum mengeluarkan udara sehingga memperlambat oksidasi lemak dan pertumbuhan mikroba pembusuk.",
            difficulty = QuestionDifficulty.SEDANG,
            topicTag = "Bab 4"
        ),
        MultipleChoiceQuestion(
            id = "ev_12",
            question = "Dalam distribusi telur ayam antar-kabupaten, tindakan yang paling tepat untuk menekan angka telur pecah adalah...",
            options = listOf(
                "Menggunakan egg tray kokoh, menyortir telur retak sebelumnya, dan membatasi tinggi tumpukan",
                "Menumpuk telur setinggi mungkin agar muatan penuh",
                "Mencampur telur langsung dalam karung plastik",
                "Mengirim hanya pada tengah hari saat jalanan panas"
            ),
            correctIndex = 0,
            explanation = "Wadah bersekat standar dan pembatasan beban tumpukan melindungi cangkang telur dari guncangan selama perjalanan.",
            difficulty = QuestionDifficulty.SEDANG,
            topicTag = "Bab 5"
        ),
        MultipleChoiceQuestion(
            id = "ev_13",
            question = "Kemitraan langsung antara kelompok peternak dengan usaha katering atau restoran lokal tergolong strategi...",
            options = listOf(
                "Pemendekan saluran distribusi (short supply chain)",
                "Penambahan rantai tengkulak",
                "Pengabaian mutu produk",
                "Pemborosan biaya transportasi"
            ),
            correctIndex = 0,
            explanation = "Saluran distribusi pendek menghubungkan produsen langsung ke pembeli bisnis/akhir sehingga margin lebih efisien.",
            difficulty = QuestionDifficulty.SEDANG,
            topicTag = "Bab 5"
        ),
        MultipleChoiceQuestion(
            id = "ev_14",
            question = "Tujuan utama koperasi peternak melakukan pembelian bahan baku pakan secara kolektif saat panen raya jagung adalah...",
            options = listOf(
                "Memperoleh harga bahan baku lebih murah dan menjamin ketersediaan stok pakan jangka menengah",
                "Mengurangi kualitas gizi pakan ternak",
                "Memperlambat waktu panen ayam",
                "Menambah jumlah pedagang perantara"
            ),
            correctIndex = 0,
            explanation = "Pembelian kolektif memberi daya tawar harga grosir sekaligus mengamankan pasokan pakan bagi anggota.",
            difficulty = QuestionDifficulty.SEDANG,
            topicTag = "Bab 6"
        ),

        // SULIT (6 soal)
        MultipleChoiceQuestion(
            id = "ev_15",
            question = "Sebuah kandang broiler menghasilkan 3.600 kg ayam hidup dengan total konsumsi pakan 5.760 kg. Berapakah nilai FCR usaha tersebut dan bagaimana evaluasinya?",
            options = listOf(
                "FCR = 1,60; masih tergolong cukup baik namun bisa dioptimalkan menuju 1,50 melalui kontrol pakan",
                "FCR = 0,62; sangat boros pakan",
                "FCR = 2,16; sangat efisien",
                "FCR = 1,20; ternak kekurangan makan"
            ),
            correctIndex = 0,
            explanation = "FCR = Total Pakan / Total Bobot Panen = 5.760 / 3.600 = 1,60. Nilai ini cukup baik dan masih dapat ditingkatkan dengan manajemen pakan dan suhu kandang.",
            difficulty = QuestionDifficulty.SULIT,
            topicTag = "Bab 3"
        ),
        MultipleChoiceQuestion(
            id = "ev_16",
            question = "Seekor sapi potong seberat 400 kg diangkut selama 10 jam pada siang hari tanpa istirahat sehingga mengalami susut bobot 7%. Berapa bobot sapi saat tiba di RPH dan apa solusi rantai pasoknya?",
            options = listOf(
                "372 kg; solusi terbaik adalah pengangkutan malam/pagi hari dengan ventilasi baik dan istirahat terjadwal",
                "393 kg; solusi terbaik adalah menunda pengiriman hingga 3 hari tanpa minum",
                "360 kg; solusi terbaik adalah menambah kepadatan sapi dalam truk",
                "380 kg; solusi terbaik adalah menaksir harga tanpa timbangan"
            ),
            correctIndex = 0,
            explanation = "Susut 7% x 400 kg = 28 kg, sehingga bobot tiba = 372 kg. Transportasi pada waktu sejuk dan manajemen animal welfare menekan penyusutan secara drastis.",
            difficulty = QuestionDifficulty.SULIT,
            topicTag = "Bab 5"
        ),
        MultipleChoiceQuestion(
            id = "ev_17",
            question = "Apabila terjadi keterlambatan pasokan pakan selama 3 hari di minggu ke-4 pemeliharaan broiler, bagaimana dampak berantai (domino effect) terhadap subsistem hilir?",
            options = listOf(
                "Bobot panen tidak tercapai tepat waktu, jadwal pemotongan di RPA tertunda, dan stok di pengecer terganggu",
                "Harga daging di pasar otomatis menjadi jauh lebih murah karena ayam lebih besar",
                "Kualitas karkas meningkat karena ayam berpuasa lama",
                "Tidak ada pengaruh apa pun pada subsistem hilir"
            ),
            correctIndex = 0,
            explanation = "Dalam rantai pasok yang terintegrasi, gangguan di hulu (pakan) langsung memengaruhi bobot/waktu panen on-farm dan mengganggu pasokan RPA serta pasar di hilir.",
            difficulty = QuestionDifficulty.SULIT,
            topicTag = "Bab 1"
        ),
        MultipleChoiceQuestion(
            id = "ev_18",
            question = "Peternak A menjual ayam hidup ke pengepul seharga Rp20.000/kg. Peternak B bermitra dengan RPA lokal, mengolah menjadi karkas parting vakum dan menjual langsung ke katering. Analisis manakah yang paling tepat?",
            options = listOf(
                "Peternak B menciptakan nilai tambah produk dan memangkas perantara sehingga margin lebih tinggi, namun membutuhkan standar higienitas & rantai dingin",
                "Peternak B pasti rugi karena tidak menggunakan jasa banyak pengepul",
                "Peternak A memiliki rantai nilai tambah paling lengkap dari hulu hingga hilir",
                "Pengemasan vakum tidak berpengaruh terhadap daya simpan daging"
            ),
            correctIndex = 0,
            explanation = "Integrasi pengolahan dan distribusi langsung memberi nilai tambah dan margin lebih tinggi, dengan syarat standar ASUH dan cold chain dipenuhi.",
            difficulty = QuestionDifficulty.SULIT,
            topicTag = "Bab 6"
        ),
        MultipleChoiceQuestion(
            id = "ev_19",
            question = "Dalam audit rantai pasok susu sapi perah segar, susu memiliki total bakteri tinggi setibanya di koperasi pengolah meskipun sapi sehat. Titik kritis manakah yang paling mungkin bermasalah?",
            options = listOf(
                "Sanitasi alat pemerahan, kebersihan ambing, atau keterlambatan pendinginan awal (cooling unit) setelah diperah",
                "Warna seragam peternak saat memerah",
                "Bentuk botol iklan di televisi",
                "Jarak kandang dari jalan tol beraspal"
            ),
            correctIndex = 0,
            explanation = "Susu segar sangat rentan kontaminasi bakteri segera setelah pemerahan jika alat tidak steril dan tidak segera didinginkan di bawah 4 °C.",
            difficulty = QuestionDifficulty.SULIT,
            topicTag = "Bab 4"
        ),
        MultipleChoiceQuestion(
            id = "ev_20",
            question = "Jika suatu daerah sentra ayam petelur mengalami kelebihan produksi saat musim sepi pembeli, kombinasi strategi efisiensi rantai pasok mana yang paling berkelanjutan?",
            options = listOf(
                "Grading ketat, pengolahan sebagian telur menjadi produk awet (telur asin/pasta telur), perluasan distribusi antarwilayah, serta penyesuaian jadwal peremajaan pullet",
                "Membuang telur yang tidak laku agar harga naik sementara",
                "Menghentikan vaksinasi ayam untuk memangkas semua biaya",
                "Menyimpan semua telur di ruang lembap tanpa ventilasi selama 2 bulan"
            ),
            correctIndex = 0,
            explanation = "Kombinasi pengolahan nilai tambah (memperpanjang umur simpan), perluasan pasar, dan pengaturan jadwal produksi menjaga stabilitas usaha jangka panjang.",
            difficulty = QuestionDifficulty.SULIT,
            topicTag = "Bab 6"
        )
    )

    val reflectionPrompts: List<ReflectionPrompt> = listOf(
        ReflectionPrompt(
            id = "ref_1",
            question = "1. Apa pemahaman baru paling penting yang kamu peroleh setelah mempelajari alur rantai pasok agribisnis ternak dari hulu ke hilir?",
            hint = "Tuliskan ringkasan dengan bahasamu sendiri..."
        ),
        ReflectionPrompt(
            id = "ref_2",
            question = "2. Menurutmu, tahap mana dalam rantai pasok peternakan di daerahmu yang masih sering menghadapi masalah, dan apa ide solusimu?",
            hint = "Misalnya masalah harga pakan, susut transportasi, atau kurangnya rantai dingin..."
        ),
        ReflectionPrompt(
            id = "ref_3",
            question = "3. Jika kelak kamu mengelola usaha agribisnis ternak, strategi efisiensi apa yang akan kamu terapkan sejak hari pertama?",
            hint = "Contoh: pencatatan FCR, kemitraan koperasi, atau kemasan higienis ASUH..."
        )
    )
}
