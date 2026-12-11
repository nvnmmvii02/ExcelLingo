package com.example.data

import androidx.compose.ui.graphics.Color
import com.example.model.CurriculumUnit
import com.example.model.ExcelValue
import com.example.model.ExcelValue.Num
import com.example.model.ExcelValue.Text
import com.example.model.LessonCard
import com.example.model.LessonLevel
import com.example.model.McqOption
import com.example.model.Question

internal object CurriculumUnits7To12 {
    val list: List<CurriculumUnit> = listOf(
        // ================= UNIT 7 =================
        CurriculumUnit(
            unitId = 7,
            title = "Unit 7: Pengolahan & Pembersih Teks",
            subtitle = "Ekstrak kode, rapikan kapital, dan bersihkan data berantakan",
            headerColor = Color(0xFFEC4899),
            borderColor = Color(0xFFDB2777),
            levels = listOf(
                LessonLevel(
                    id = "7-1",
                    unitId = 7,
                    title = "LEFT, RIGHT & MID — Potong Teks",
                    icon = "✂️",
                    xpReward = 25,
                    lessonCard = LessonCard(
                        badge = "Ekstraksi Kode",
                        heading = "Mengambil Sebagian Karakter Teks",
                        points = listOf(
                            "LEFT(teks, jumlah): Mengambil karakter dari kiri.",
                            "RIGHT(teks, jumlah): Mengambil karakter dari kanan.",
                            "MID(teks, mulai_ke, jumlah): Mengambil karakter dari tengah."
                        ),
                        exampleCode = "=LEFT(\"JKT-2026\", 3)  →  \"JKT\"   |   =MID(\"JKT-2026\", 5, 4)  →  \"2026\""
                    ),
                    questions = listOf(
                        Question.FormulaBuilder(
                            prompt = "Ambil 3 huruf kode kota paling depan dari \"JKT-2026-01\" di sel A2 menggunakan LEFT!",
                            tip = "Gunakan =LEFT(A2, 3)",
                            grid = listOf(
                                listOf(Text("Kode Cabang"), Text("Kota")),
                                listOf(Text("JKT-2026-01"), Text("?"))
                            ),
                            targetCell = "B2",
                            expectedValue = Text("JKT"),
                            mustContain = listOf("LEFT", "A2", "3"),
                            chips = listOf("=", "LEFT(", "RIGHT(", "MID(", "A2", ",", "3", ")"),
                            explanation = "Mantap! =LEFT(A2, 3) mengambil 3 huruf dari kiri yaitu \"JKT\"."
                        ),
                        Question.FormulaBuilder(
                            prompt = "Ambil 2 digit nomor urut paling belakang dari \"JKT-2026-01\" di sel A2 menggunakan RIGHT!",
                            tip = "Gunakan =RIGHT(A2, 2)",
                            grid = listOf(
                                listOf(Text("Kode Cabang"), Text("No Urut")),
                                listOf(Text("JKT-2026-01"), Text("?"))
                            ),
                            targetCell = "B2",
                            expectedValue = Text("01"),
                            mustContain = listOf("RIGHT", "A2", "2"),
                            chips = listOf("=", "RIGHT(", "LEFT(", "A2", ",", "2", ")"),
                            explanation = "Tepat sekali! =RIGHT(A2, 2) mengambil \"01\" dari kanan."
                        )
                    )
                ),
                LessonLevel(
                    id = "7-2",
                    unitId = 7,
                    title = "LEN & FIND — Panjang & Posisi Huruf",
                    icon = "📏",
                    xpReward = 30,
                    lessonCard = LessonCard(
                        badge = "Detektif Teks",
                        heading = "LEN(teks) & FIND(cari, di_teks)",
                        points = listOf(
                            "LEN menghitung total jumlah karakter (termasuk spasi).",
                            "FIND mencari berada di urutan ke berapa suatu karakter (misal mencari posisi simbol @ pada alamat email)."
                        ),
                        exampleCode = "=FIND(\"@\", \"budi@gmail.com\")  →  5"
                    ),
                    questions = listOf(
                        Question.FormulaBuilder(
                            prompt = "Hitung panjang karakter NIK di sel A2 menggunakan fungsi LEN di sel B2!",
                            tip = "Gunakan =LEN(A2)",
                            grid = listOf(
                                listOf(Text("NIK"), Text("Jumlah Digit")),
                                listOf(Text("3573012345678901"), Text("?"))
                            ),
                            targetCell = "B2",
                            expectedValue = Num(16.0),
                            mustContain = listOf("LEN", "A2"),
                            chips = listOf("=", "LEN(", "FIND(", "A2", ")"),
                            explanation = "Cerdas! LEN sangat berguna untuk memvalidasi apakah NIK sudah pas 16 digit."
                        )
                    )
                ),
                LessonLevel(
                    id = "7-3",
                    unitId = 7,
                    title = "UPPER, LOWER & PROPER",
                    icon = "🔠",
                    xpReward = 25,
                    lessonCard = LessonCard(
                        badge = "Merapikan Nama",
                        heading = "Mengubah Ukuran Huruf Kapital",
                        points = listOf(
                            "UPPER(teks): Mengubah semua menjadi HURUF BESAR.",
                            "LOWER(teks): Mengubah semua menjadi huruf kecil.",
                            "PROPER(teks): Mengubah huruf awal setiap kata menjadi kapital (Budi Santoso)."
                        ),
                        exampleCode = "=PROPER(\"bUDI sANTOSO\")  →  \"Budi Santoso\""
                    ),
                    questions = listOf(
                        Question.FormulaBuilder(
                            prompt = "Rapikan penulisan nama berantakan di sel A2 (\"sITI aMINAH\") agar setiap awal kata huruf besar di sel B2!",
                            tip = "Gunakan =PROPER(A2)",
                            grid = listOf(
                                listOf(Text("Input Kasar"), Text("Nama Rapi")),
                                listOf(Text("sITI aMINAH"), Text("?"))
                            ),
                            targetCell = "B2",
                            expectedValue = Text("Siti Aminah"),
                            mustContain = listOf("PROPER", "A2"),
                            chips = listOf("=", "PROPER(", "UPPER(", "LOWER(", "A2", ")"),
                            explanation = "Sempurna! PROPER langsung mengubahnya menjadi \"Siti Aminah\"."
                        )
                    )
                ),
                LessonLevel(
                    id = "7-4",
                    unitId = 7,
                    title = "TRIM — Pembersih Spasi Berlebih",
                    icon = "🧹",
                    xpReward = 25,
                    lessonCard = LessonCard(
                        badge = "Penyelamat VLOOKUP!",
                        heading = "TRIM(teks)",
                        points = listOf(
                            "Seringkali rumus gagal mencari nama karena ada spasi tersembunyi di belakang kata (\"Andi \" berbeda dengan \"Andi\"!).",
                            "TRIM menghapus semua spasi di awal, akhir, maupun spasi ganda di tengah teks."
                        ),
                        exampleCode = "=TRIM(\"   Malang   Kota  \")  →  \"Malang Kota\""
                    ),
                    questions = listOf(
                        Question.FormulaBuilder(
                            prompt = "Bersihkan spasi berantakan di sel A2 pada sel B2 menggunakan TRIM!",
                            tip = "Gunakan =TRIM(A2)",
                            grid = listOf(
                                listOf(Text("Data Kotor"), Text("Data Bersih")),
                                listOf(Text("   Kopi   Arabika  "), Text("?"))
                            ),
                            targetCell = "B2",
                            expectedValue = Text("Kopi Arabika"),
                            mustContain = listOf("TRIM", "A2"),
                            chips = listOf("=", "TRIM(", "LEN(", "A2", ")"),
                            explanation = "Mantap! Semua spasi ekstra langsung hilang."
                        )
                    )
                ),
                LessonLevel(
                    id = "7-5",
                    unitId = 7,
                    title = "CONCAT (&) & TEXTJOIN",
                    icon = "🧵",
                    xpReward = 30,
                    lessonCard = LessonCard(
                        badge = "Menggabungkan Sel",
                        heading = "Simbol & vs TEXTJOIN",
                        points = listOf(
                            "Gunakan tanda & untuk menggabungkan teks antar sel (jangan lupa tambahkan \" \" untuk spasi).",
                            "TEXTJOIN(pemisah, abaikan_kosong, range) menggabungkan banyak sel sekaligus dengan pemisah otomatis."
                        ),
                        exampleCode = "=A2&\" \"&B2   atau   =TEXTJOIN(\", \", TRUE, A2:C2)"
                    ),
                    questions = listOf(
                        Question.FormulaBuilder(
                            prompt = "Gabungkan Nama Depan (A2) dan Nama Belakang (B2) dipisah spasi menggunakan simbol & di sel C2!",
                            tip = "Gunakan =A2&\" \"&B2",
                            grid = listOf(
                                listOf(Text("Depan"), Text("Belakang"), Text("Nama Lengkap")),
                                listOf(Text("Raka"), Text("Pratama"), Text("?"))
                            ),
                            targetCell = "C2",
                            expectedValue = Text("Raka Pratama"),
                            mustContain = listOf("A2", "B2", "&"),
                            chips = listOf("=", "A2", "B2", "&", "\" \""),
                            explanation = "Tepat sekali! =A2&\" \"&B2 menggabungkan keduanya menjadi \"Raka Pratama\"."
                        )
                    )
                )
            )
        ),

        // ================= UNIT 8 =================
        CurriculumUnit(
            unitId = 8,
            title = "Unit 8: Tanggal, Masa Kerja & Jatuh Tempo",
            subtitle = "Olah data kalender, umur, dan hari kerja bisnis",
            headerColor = Color(0xFF14B8A6),
            borderColor = Color(0xFF0D9488),
            levels = listOf(
                LessonLevel(
                    id = "8-1",
                    unitId = 8,
                    title = "TODAY & NOW — Waktu Real-Time",
                    icon = "📅",
                    xpReward = 25,
                    lessonCard = LessonCard(
                        badge = "Tanpa Argumen",
                        heading = "=TODAY() dan =NOW()",
                        points = listOf(
                            "=TODAY() menampilkan tanggal hari ini secara otomatis setiap kali file Excel dibuka.",
                            "=NOW() menampilkan tanggal sekaligus jam saat ini.",
                            "Keduanya tetap memakai tanda kurung buka-tutup kosong ()."
                        ),
                        exampleCode = "=TODAY()   |   =NOW()"
                    ),
                    questions = listOf(
                        Question.MultipleChoice(
                            prompt = "Rumus apa yang digunakan untuk menampilkan tanggal hari ini secara dinamis di sel Excel?",
                            tip = "Tidak perlu mengisi apapun di dalam tanda kurungnya.",
                            options = listOf(
                                McqOption("=TODAY()", true),
                                McqOption("=DATE_NOW", false),
                                McqOption("=HARI_INI()", false),
                                McqOption("=DAY()", false)
                            ),
                            explanation = "Benar! =TODAY() otomatis memperbarui tanggal sesuai kalender sistem setiap hari."
                        )
                    )
                ),
                LessonLevel(
                    id = "8-2",
                    unitId = 8,
                    title = "DAY, MONTH, YEAR & DATE",
                    icon = "🗓️",
                    xpReward = 30,
                    lessonCard = LessonCard(
                        badge = "Memecah & Merakit Tanggal",
                        heading = "Ekstrak Hari, Bulan, dan Tahun",
                        points = listOf(
                            "DAY(tanggal) mengambil angka tanggal (1-31).",
                            "MONTH(tanggal) mengambil angka bulan (1-12).",
                            "YEAR(tanggal) mengambil 4 digit tahun.",
                            "DATE(tahun, bulan, hari) menggabungkan ketiganya menjadi tanggal valid."
                        ),
                        exampleCode = "=YEAR(A2)  →  2026"
                    ),
                    questions = listOf(
                        Question.MultipleChoice(
                            prompt = "Jika sel A2 berisi tanggal 17/08/1945, fungsi =MONTH(A2) akan menghasilkan angka...",
                            tip = "MONTH mengekstrak urutan bulannya.",
                            options = listOf(
                                McqOption("8", true),
                                McqOption("17", false),
                                McqOption("1945", false),
                                McqOption("Agustus", false)
                            ),
                            explanation = "Tepat! MONTH mengembalikan angka bulan 1 sampai 12, yaitu 8."
                        )
                    )
                ),
                LessonLevel(
                    id = "8-3",
                    unitId = 8,
                    title = "DATEDIF — Hitung Umur & Masa Kerja",
                    icon = "🎂",
                    xpReward = 35,
                    lessonCard = LessonCard(
                        badge = "Rumus HRD Wajib!",
                        heading = "DATEDIF(tgl_mulai, tgl_akhir, \"satuan\")",
                        points = listOf(
                            "DATEDIF menghitung selisih antara dua tanggal.",
                            "Gunakan satuan \"Y\" untuk tahun penuh (umur/masa kerja), \"M\" untuk bulan, atau \"D\" untuk hari."
                        ),
                        exampleCode = "=DATEDIF(A2, TODAY(), \"Y\")  →  Umur dalam tahun"
                    ),
                    questions = listOf(
                        Question.MultipleChoice(
                            prompt = "Pada rumus =DATEDIF(A2, B2, \"Y\"), huruf \"Y\" berfungsi untuk menghitung selisih dalam satuan...",
                            tip = "Singkatan dari Year.",
                            options = listOf(
                                McqOption("Tahun penuh (Years)", true),
                                McqOption("Hari kerja saja", false),
                                McqOption("Minggu (Weeks)", false),
                                McqOption("Jam (Hours)", false)
                            ),
                            explanation = "Betul! \"Y\" = Years (Tahun), \"M\" = Months (Bulan), dan \"D\" = Days (Hari)."
                        )
                    )
                ),
                LessonLevel(
                    id = "8-4",
                    unitId = 8,
                    title = "NETWORKDAYS & EDATE",
                    icon = "💼",
                    xpReward = 35,
                    lessonCard = LessonCard(
                        badge = "Kalender Kerja Profesional",
                        heading = "Hari Kerja Efektif & Jatuh Tempo Kontrak",
                        points = listOf(
                            "NETWORKDAYS(tgl_awal, tgl_akhir, [libur]) menghitung jumlah hari kerja saja (otomatis melewati Sabtu & Minggu!).",
                            "EDATE(tgl_awal, jumlah_bulan) menghitung tanggal jatuh tempo beberapa bulan ke depan."
                        ),
                        exampleCode = "=EDATE(A2, 6)  →  Tanggal 6 bulan setelah A2"
                    ),
                    questions = listOf(
                        Question.MultipleChoice(
                            prompt = "Karyawan mulai kontrak tanggal 1 Januari (sel A2) selama 12 bulan. Rumus untuk mencari tanggal habis kontraknya adalah...",
                            tip = "Gunakan fungsi EDATE.",
                            options = listOf(
                                McqOption("=EDATE(A2, 12)", true),
                                McqOption("=TODAY(A2, 12)", false),
                                McqOption("=MONTH(A2)+12", false),
                                McqOption("=NETWORKDAYS(A2, 12)", false)
                            ),
                            explanation = "Sempurna! =EDATE(A2, 12) otomatis menambahkan tepat 12 bulan pada tanggal mulai."
                        )
                    )
                )
            )
        ),

        // ================= UNIT 9 =================
        CurriculumUnit(
            unitId = 9,
            title = "Unit 9: Pencarian Klasik (VLOOKUP & HLOOKUP)",
            subtitle = "Hubungkan tabel transaksi dengan master data secara otomatis",
            headerColor = Color(0xFF6366F1),
            borderColor = Color(0xFF4F46E5),
            levels = listOf(
                LessonLevel(
                    id = "9-1",
                    unitId = 9,
                    title = "Konsep Kunci Pencarian (Lookup)",
                    icon = "🔑",
                    xpReward = 30,
                    lessonCard = LessonCard(
                        badge = "Pintu Masuk Analis Data",
                        heading = "Bagaimana Excel Mencari Data di Tabel Lain?",
                        points = listOf(
                            "Bayangkan kamu punya Kode Barang (P02) dan ingin memunculkan Nama & Harganya otomatis dari tabel daftar harga.",
                            "Syarat mutlak VLOOKUP: Kolom kunci pencarian (Kode) wajib berada di kolom paling kiri tabel referensi!"
                        ),
                        exampleCode = "Kunci (P02) → Cari di kolom 1 tabel referensi → Ambil kolom ke-2"
                    ),
                    questions = listOf(
                        Question.MultipleChoice(
                            prompt = "Apa syarat wajib posisi kolom kunci pencarian pada tabel referensi saat menggunakan VLOOKUP?",
                            tip = "VLOOKUP hanya bisa membaca dari kiri ke kanan.",
                            options = listOf(
                                McqOption("Harus berada di kolom PALING KIRI dari rentang tabel referensi", true),
                                McqOption("Harus berada di kolom paling kanan", false),
                                McqOption("Harus selalu berada di baris paling bawah", false),
                                McqOption("Boleh di mana saja tanpa aturan", false)
                            ),
                            explanation = "Tepat sekali! VLOOKUP selalu mencari kunci di kolom pertama (paling kiri) dari table_array."
                        )
                    )
                ),
                LessonLevel(
                    id = "9-2",
                    unitId = 9,
                    title = "VLOOKUP Exact Match (FALSE)",
                    icon = "🔍",
                    xpReward = 35,
                    lessonCard = LessonCard(
                        badge = "Rumus Paling Dicari Saat Tes Kerja!",
                        heading = "VLOOKUP(kunci, tabel_referensi, nomor_kolom, FALSE)",
                        points = listOf(
                            "kunci: Sel yang ingin dicari (misal A2).",
                            "tabel_referensi: Blok tabel master, jangan lupa kunci dengan \$ (misal \$A\$5:\$B\$7).",
                            "nomor_kolom: Urutan kolom hasil (dihitung 1, 2, 3 dari kiri tabel referensi).",
                            "FALSE (atau 0): Wajib diisi agar mencari yang persis sama!"
                        ),
                        exampleCode = "=VLOOKUP(A2, \$A\$5:\$B\$7, 2, FALSE)"
                    ),
                    questions = listOf(
                        Question.FormulaBuilder(
                            prompt = "Cari Nama Produk untuk kode \"P02\" (sel A2) dari tabel referensi \$A\$5:\$B\$7 kolom ke-2!",
                            tip = "Gunakan =VLOOKUP(A2, \$A\$5:\$B\$7, 2, FALSE)",
                            grid = listOf(
                                listOf(Text("Kode"), Text("Produk")),
                                listOf(Text("P02"), Text("?")),
                                listOf(Text(""), Text("")),
                                listOf(Text("Kode"), Text("Produk")),
                                listOf(Text("P01"), Text("Keyboard")),
                                listOf(Text("P02"), Text("Monitor")),
                                listOf(Text("P03"), Text("Webcam"))
                            ),
                            targetCell = "B2",
                            expectedValue = Text("Monitor"),
                            mustContain = listOf("VLOOKUP", "A2", "2", "FALSE"),
                            chips = listOf("=", "VLOOKUP(", "A2", "\$A\$5:\$B\$7", ",", "2", "FALSE", ")"),
                            explanation = "Brilian! VLOOKUP menemukan P02 dan mengambil isi kolom ke-2 yaitu \"Monitor\"."
                        )
                    )
                ),
                LessonLevel(
                    id = "9-3",
                    unitId = 9,
                    title = "VLOOKUP + IFERROR (Anti #N/A)",
                    icon = "🛠️",
                    xpReward = 35,
                    lessonCard = LessonCard(
                        badge = "Kombinasi Andalan",
                        heading = "Mengganti #N/A Saat Kode Tidak Ditemukan",
                        points = listOf(
                            "Jika kode barang tidak ada di tabel master, VLOOKUP memunculkan #N/A.",
                            "Gabungkan =IFERROR(VLOOKUP(...), \"Tidak Ada\") agar laporan tetap bersih."
                        ),
                        exampleCode = "=IFERROR(VLOOKUP(A2, A5:B6, 2, FALSE), \"Tidak Ada\")"
                    ),
                    questions = listOf(
                        Question.FormulaBuilder(
                            prompt = "Bungkus VLOOKUP di sel B2 dengan IFERROR agar kode \"P99\" memunculkan teks \"Tidak Ada\"!",
                            tip = "Gunakan =IFERROR(VLOOKUP(A2,A5:B6,2,FALSE), \"Tidak Ada\")",
                            grid = listOf(
                                listOf(Text("Kode"), Text("Hasil")),
                                listOf(Text("P99"), Text("?")),
                                listOf(Text(""), Text("")),
                                listOf(Text("Kode"), Text("Produk")),
                                listOf(Text("P01"), Text("Keyboard")),
                                listOf(Text("P02"), Text("Monitor"))
                            ),
                            targetCell = "B2",
                            expectedValue = Text("Tidak Ada"),
                            mustContain = listOf("IFERROR", "VLOOKUP", "\"Tidak Ada\""),
                            chips = listOf("=", "IFERROR(", "VLOOKUP(A2,A5:B6,2,FALSE)", ",", "\"Tidak Ada\"", ")"),
                            explanation = "Hebat! Laporanmu kini bebas dari tulisan #N/A."
                        )
                    )
                ),
                LessonLevel(
                    id = "9-4",
                    unitId = 9,
                    title = "HLOOKUP — Pencarian Mendatar",
                    icon = "↔️",
                    xpReward = 35,
                    lessonCard = LessonCard(
                        badge = "Saudara Kembar VLOOKUP",
                        heading = "HLOOKUP(kunci, tabel, nomor_baris, FALSE)",
                        points = listOf(
                            "V pada VLOOKUP adalah Vertical (tabel memanjang ke bawah).",
                            "H pada HLOOKUP adalah Horizontal (judul tabel menyamping ke kanan, sehingga yang dihitung adalah nomor baris ke-2, ke-3, dst)."
                        ),
                        exampleCode = "=HLOOKUP(A2, \$A\$4:\$C\$5, 2, FALSE)"
                    ),
                    questions = listOf(
                        Question.FormulaBuilder(
                            prompt = "Gunakan HLOOKUP di sel B2 untuk mengambil tarif diskon baris ke-2 berdasarkan kode \"VIP\" (A2) pada tabel horizontal A4:C5!",
                            tip = "Gunakan =HLOOKUP(A2, A4:C5, 2, FALSE)",
                            grid = listOf(
                                listOf(Text("Member"), Text("Diskon"), Text("")),
                                listOf(Text("VIP"), Text("?"), Text("")),
                                listOf(Text(""), Text(""), Text("")),
                                listOf(Text("REG"), Text("VIP"), Text("VVIP")),
                                listOf(Num(0.05), Num(0.15), Num(0.25))
                            ),
                            targetCell = "B2",
                            expectedValue = Num(0.15),
                            mustContain = listOf("HLOOKUP", "A2", "A4:C5", "2", "FALSE"),
                            chips = listOf("=", "HLOOKUP(", "A2", "A4:C5", ",", "2", "FALSE", ")"),
                            explanation = "Sempurna! HLOOKUP mencari VIP ke kanan dan mengambil baris ke-2 yaitu 0.15 (15%)."
                        )
                    )
                )
            )
        ),

        // ================= UNIT 10 =================
        CurriculumUnit(
            unitId = 10,
            title = "Unit 10: Pencarian Modern (INDEX, MATCH & XLOOKUP)",
            subtitle = "Tinggalkan keterbatasan VLOOKUP dengan teknik analis senior",
            headerColor = Color(0xFF8B5CF6),
            borderColor = Color(0xFF7C3AED),
            levels = listOf(
                LessonLevel(
                    id = "10-1",
                    unitId = 10,
                    title = "MATCH — Pencari Nomor Posisi",
                    icon = "📍",
                    xpReward = 35,
                    lessonCard = LessonCard(
                        badge = "Komponen Pertama",
                        heading = "MATCH(yang_dicari, rentang_1_kolom, 0)",
                        points = listOf(
                            "MATCH tidak mengembalikan isi datanya, melainkan nomor urutan posisinya (baris ke berapa).",
                            "Argumen ke-3 diisi 0 untuk pencarian persis sama."
                        ),
                        exampleCode = "=MATCH(\"Malang\", A2:A5, 0)  →  2"
                    ),
                    questions = listOf(
                        Question.FormulaBuilder(
                            prompt = "Cari berada di urutan ke berapa kota \"Malang\" pada A2:A5 di sel B6 menggunakan MATCH!",
                            tip = "Gunakan =MATCH(\"Malang\", A2:A5, 0)",
                            grid = listOf(
                                listOf(Text("Kota"), Text("Kode")),
                                listOf(Text("Surabaya"), Text("SBY")),
                                listOf(Text("Malang"), Text("MLG")),
                                listOf(Text("Bandung"), Text("BDG")),
                                listOf(Text("Jakarta"), Text("JKT")),
                                listOf(Text("Posisi Malang"), Text("?"))
                            ),
                            targetCell = "B6",
                            expectedValue = Num(2.0),
                            mustContain = listOf("MATCH", "\"Malang\"", "A2:A5", "0"),
                            chips = listOf("=", "MATCH(", "\"Malang\"", "A2:A5", ",", "0", ")"),
                            explanation = "Tepat! \"Malang\" ada di urutan ke-2 dalam daftar tersebut."
                        )
                    )
                ),
                LessonLevel(
                    id = "10-2",
                    unitId = 10,
                    title = "INDEX — Pengambil Nilai Koordinat",
                    icon = "🎯",
                    xpReward = 35,
                    lessonCard = LessonCard(
                        badge = "Komponen Kedua",
                        heading = "INDEX(kolom_hasil, nomor_baris)",
                        points = listOf(
                            "INDEX mengambil nilai dari sebuah daftar berdasarkan nomor baris yang diberikan.",
                            "Jika dikombinasikan: =INDEX(kolom_hasil, MATCH(kunci, kolom_cari, 0)) — inilah duet maut pengganti VLOOKUP!"
                        ),
                        exampleCode = "=INDEX(A2:A5, 3)  →  Mengambil data urutan ke-3"
                    ),
                    questions = listOf(
                        Question.FormulaBuilder(
                            prompt = "Ambil data urutan ke-3 dari daftar kota A2:A5 pada sel B6 menggunakan INDEX!",
                            tip = "Gunakan =INDEX(A2:A5, 3)",
                            grid = listOf(
                                listOf(Text("Kota"), Text("Kode")),
                                listOf(Text("Surabaya"), Text("SBY")),
                                listOf(Text("Malang"), Text("MLG")),
                                listOf(Text("Bandung"), Text("BDG")),
                                listOf(Text("Jakarta"), Text("JKT")),
                                listOf(Text("Kota ke-3"), Text("?"))
                            ),
                            targetCell = "B6",
                            expectedValue = Text("Bandung"),
                            mustContain = listOf("INDEX", "A2:A5", "3"),
                            chips = listOf("=", "INDEX(", "A2:A5", ",", "3", ")"),
                            explanation = "Mantap! Urutan ke-3 dari A2:A5 adalah \"Bandung\"."
                        )
                    )
                ),
                LessonLevel(
                    id = "10-3",
                    unitId = 10,
                    title = "Duet INDEX + MATCH (Cari ke Kiri!)",
                    icon = "⚡",
                    xpReward = 45,
                    lessonCard = LessonCard(
                        badge = "Keunggulan Utama",
                        heading = "Bebas Mencari ke Kiri Maupun ke Kanan",
                        points = listOf(
                            "Tidak peduli kolom hasil ada di sebelah kiri kolom pencarian, INDEX + MATCH tetap bekerja mulus!",
                            "Selain itu, rumus tidak akan rusak meski ada kolom baru disisipkan di tengah tabel."
                        ),
                        exampleCode = "=INDEX(A2:A4, MATCH(D2, B2:B4, 0))"
                    ),
                    questions = listOf(
                        Question.FormulaBuilder(
                            prompt = "Gunakan INDEX + MATCH di sel E2 untuk mencari Gaji (A2:A4 — di sebelah KIRI!) milik \"Nadia\" (D2) dari kolom Nama (B2:B4)!",
                            tip = "Gunakan =INDEX(A2:A4, MATCH(D2, B2:B4, 0))",
                            grid = listOf(
                                listOf(Text("Gaji"), Text("Nama"), Text(""), Text("Cari"), Text("Hasil Gaji")),
                                listOf(Num(8000000.0), Text("Rizky"), Text(""), Text("Nadia"), Text("?")),
                                listOf(Num(9500000.0), Text("Nadia"), Text(""), Text(""), Text("")),
                                listOf(Num(7500000.0), Text("Bagas"), Text(""), Text(""), Text(""))
                            ),
                            targetCell = "E2",
                            expectedValue = Num(9500000.0),
                            mustContain = listOf("INDEX", "A2:A4", "MATCH", "D2", "B2:B4"),
                            chips = listOf("=", "INDEX(", "A2:A4", "MATCH(", "D2", "B2:B4", ",", "0", ")"),
                            explanation = "Luar biasa! Kamu berhasil menaklukkan kombinasi legend INDEX + MATCH!"
                        )
                    )
                ),
                LessonLevel(
                    id = "10-4",
                    unitId = 10,
                    title = "XLOOKUP — Raja Lookup Modern",
                    icon = "🚀",
                    xpReward = 45,
                    lessonCard = LessonCard(
                        badge = "Excel 365 / 2021+",
                        heading = "XLOOKUP(kunci, kolom_cari, kolom_hasil, [jika_tdk_ada])",
                        points = listOf(
                            "XLOOKUP menyederhanakan segalanya: cukup pilih kolom pencarian dan kolom hasilnya saja.",
                            "Otomatis mencari persis sama, bisa mencari ke kiri, dan sudah punya fitur anti-error bawaan di argumen ke-4!"
                        ),
                        exampleCode = "=XLOOKUP(D2, B2:B4, A2:A4, \"Tidak Ada\")"
                    ),
                    questions = listOf(
                        Question.FormulaBuilder(
                            prompt = "Gunakan XLOOKUP di sel E2 untuk mencari Gaji (A2:A4) milik \"Nadia\" (D2) berdasarkan Nama (B2:B4)!",
                            tip = "Gunakan =XLOOKUP(D2, B2:B4, A2:A4)",
                            grid = listOf(
                                listOf(Text("Gaji"), Text("Nama"), Text(""), Text("Cari"), Text("Hasil Gaji")),
                                listOf(Num(8000000.0), Text("Rizky"), Text(""), Text("Nadia"), Text("?")),
                                listOf(Num(9500000.0), Text("Nadia"), Text(""), Text(""), Text("")),
                                listOf(Num(7500000.0), Text("Bagas"), Text(""), Text(""), Text(""))
                            ),
                            targetCell = "E2",
                            expectedValue = Num(9500000.0),
                            mustContain = listOf("XLOOKUP", "D2", "B2:B4", "A2:A4"),
                            chips = listOf("=", "XLOOKUP(", "D2", "B2:B4", "A2:A4", ",", ")"),
                            explanation = "Sempurna! XLOOKUP jauh lebih ringkas dan anti ribet dibanding VLOOKUP."
                        )
                    )
                )
            )
        ),

        // ================= UNIT 11 =================
        CurriculumUnit(
            unitId = 11,
            title = "Unit 11: Keuangan, Filter & Array Dinamis",
            subtitle = "Rumus bisnis modern yang memukau rekan kerja",
            headerColor = Color(0xFF0EA5E9),
            borderColor = Color(0xFF0284C7),
            levels = listOf(
                LessonLevel(
                    id = "11-1",
                    unitId = 11,
                    title = "PMT — Simulasi Cicilan Kredit",
                    icon = "🏦",
                    xpReward = 35,
                    lessonCard = LessonCard(
                        badge = "Rumus Keuangan",
                        heading = "PMT(bunga_per_bulan, jumlah_bulan, pokok_pinjaman)",
                        points = listOf(
                            "PMT menghitung cicilan tetap bulanan untuk pinjaman/KPR.",
                            "Jika bunga tertulis per tahun (misal 12%/tahun), bagi 12 dulu (12%/12) dan ubah tahun ke bulan (tahun*12)."
                        ),
                        exampleCode = "=PMT(0.01, 12, 12000000)"
                    ),
                    questions = listOf(
                        Question.MultipleChoice(
                            prompt = "Pinjaman memiliki bunga 12% per tahun selama 2 tahun. Pada rumus PMT, berapa nilai bunga per bulan dan jumlah periode bulannya?",
                            tip = "1 tahun = 12 bulan.",
                            options = listOf(
                                McqOption("Bunga = 12%/12 (1%) dan Periode = 2*12 (24 bulan)", true),
                                McqOption("Bunga = 12% dan Periode = 2", false),
                                McqOption("Bunga = 12%*12 dan Periode = 24", false),
                                McqOption("Bunga = 1% dan Periode = 2", false)
                            ),
                            explanation = "Cerdas! Satuan bunga dan periode harus konsisten (sama-sama bulanan)."
                        )
                    )
                ),
                LessonLevel(
                    id = "11-2",
                    unitId = 11,
                    title = "SUBTOTAL — Hitung Data Terfilter",
                    icon = "🔽",
                    xpReward = 35,
                    lessonCard = LessonCard(
                        badge = "Rahasia Laporan Filter",
                        heading = "SUBTOTAL(9, range)",
                        points = listOf(
                            "Jika tabel difilter, rumus SUM biasa tetap menjumlahkan baris yang tersembunyi!",
                            "Gunakan =SUBTOTAL(9, B2:B100) (kode 9 berarti SUM) agar hanya menjumlahkan baris yang tampak setelah difilter."
                        ),
                        exampleCode = "=SUBTOTAL(9, B2:B50)"
                    ),
                    questions = listOf(
                        Question.MultipleChoice(
                            prompt = "Mengapa =SUBTOTAL(9, B2:B50) lebih unggul daripada =SUM(B2:B50) saat kamu menggunakan fitur Filter pada tabel?",
                            tip = "Pikirkan baris-baris yang disembunyikan oleh Filter.",
                            options = listOf(
                                McqOption("SUBTOTAL hanya menghitung baris yang terlihat setelah difilter", true),
                                McqOption("SUBTOTAL mengubah warna sel otomatis", false),
                                McqOption("SUM tidak bisa digunakan di atas 20 baris", false),
                                McqOption("SUBTOTAL menghapus baris yang disembunyikan", false)
                            ),
                            explanation = "Tepat sekali! Kode 9 pada SUBTOTAL adalah SUM dinamis yang mengikuti filter aktif."
                        )
                    )
                ),
                LessonLevel(
                    id = "11-3",
                    unitId = 11,
                    title = "UNIQUE & SORT — Daftar Unik Otomatis",
                    icon = "✨",
                    xpReward = 40,
                    lessonCard = LessonCard(
                        badge = "Dynamic Array Formula",
                        heading = "=UNIQUE(range) & =SORT(range)",
                        points = listOf(
                            "=UNIQUE(A2:A100) otomatis mengekstrak daftar nama kota/produk tanpa duplikat.",
                            "=SORT(UNIQUE(A2:A100)) sekaligus mengurutkannya dari A sampai Z!"
                        ),
                        exampleCode = "=SORT(UNIQUE(A2:A50))"
                    ),
                    questions = listOf(
                        Question.MultipleChoice(
                            prompt = "Kamu memiliki 500 baris transaksi dan ingin memunculkan daftar nama cabang tanpa ada nama ganda (duplikat) menggunakan rumus. Fungsi apa yang dipakai?",
                            tip = "Berarti 'unik' dalam bahasa Inggris.",
                            options = listOf(
                                McqOption("=UNIQUE(range)", true),
                                McqOption("=SINGLE(range)", false),
                                McqOption("=DISTINCT(range)", false),
                                McqOption("=CLEAN(range)", false)
                            ),
                            explanation = "Betul! UNIQUE adalah rumus modern yang sangat mempermudah pembuatan daftar ringkasan dinamis."
                        )
                    )
                ),
                LessonLevel(
                    id = "11-4",
                    unitId = 11,
                    title = "FILTER — Tarik Banyak Baris Otomatis",
                    icon = "🧲",
                    xpReward = 40,
                    lessonCard = LessonCard(
                        badge = "Rumus Tercanggih Excel",
                        heading = "FILTER(tabel_data, syarat_kolom, [jika_kosong])",
                        points = listOf(
                            "Berbeda dengan VLOOKUP yang hanya mengambil 1 baris pertama, FILTER menarik SELURUH baris yang memenuhi syarat secara dinamis!"
                        ),
                        exampleCode = "=FILTER(A2:C20, B2:B20=\"Lunas\", \"Kosong\")"
                    ),
                    questions = listOf(
                        Question.MultipleChoice(
                            prompt = "Apa kelebihan utama fungsi =FILTER() dibandingkan VLOOKUP?",
                            tip = "Bagaimana jika ada 15 transaksi untuk nama pelanggan yang sama?",
                            options = listOf(
                                McqOption("FILTER mampu menarik seluruh baris yang cocok sekaligus, bukan hanya 1 baris pertama", true),
                                McqOption("FILTER hanya bisa digunakan di Excel 2007", false),
                                McqOption("FILTER tidak membutuhkan syarat sama sekali", false),
                                McqOption("FILTER hanya bekerja untuk angka nol", false)
                            ),
                            explanation = "Luar biasa! FILTER adalah senjata pamungkas untuk membuat laporan dinamis tanpa klik manual."
                        )
                    )
                )
            )
        ),

        // ================= UNIT 12: MASTER PIVOT TABLE =================
        CurriculumUnit(
            unitId = 12,
            title = "Unit 12: Master Pivot Table & Dashboard",
            subtitle = "Rangkum puluhan ribu baris data dalam 5 detik tanpa menulis rumus!",
            headerColor = Color(0xFF9333EA),
            borderColor = Color(0xFF7E22CE),
            levels = listOf(
                LessonLevel(
                    id = "12-1",
                    unitId = 12,
                    title = "Syarat Tabel Sumber & Buat Pivot",
                    icon = "🔮",
                    xpReward = 40,
                    lessonCard = LessonCard(
                        badge = "Langkah 1 Pivot Table",
                        heading = "Menyiapkan Tabel Sumber yang Sehat",
                        points = listOf(
                            "Pivot Table merangkum ribuan baris data secara interaktif cukup dengan drag-and-drop.",
                            "3 Syarat Wajib Tabel Sumber: (1) Setiap kolom punya 1 baris judul (Header), (2) Tidak ada sel header yang di-Merge, (3) Tidak ada baris/kolom kosong total di tengah tabel.",
                            "Cara membuat: Klik sel di dalam tabel → tab Insert → PivotTable."
                        ),
                        exampleCode = "Insert → PivotTable → New Worksheet"
                    ),
                    questions = listOf(
                        Question.MultipleChoice(
                            prompt = "Mengapa judul kolom (Header) tabel sumber TIDAK BOLEH digabung (Merge Cells) sebelum membuat Pivot Table?",
                            tip = "Pivot Table membaca nama kolom sebagai nama Field.",
                            options = listOf(
                                McqOption("Karena setiap kolom wajib memiliki 1 nama field unik agar bisa dibaca Pivot Table", true),
                                McqOption("Karena Merge Cells membuat ukuran file jadi 10 GB", false),
                                McqOption("Karena Pivot Table tidak bisa dipakai di komputer", false),
                                McqOption("Boleh saja di-merge semua", false)
                            ),
                            explanation = "Tepat sekali! Tabel sumber yang rapi (Tabular Data) adalah kunci utama suksesnya Pivot Table."
                        )
                    )
                ),
                LessonLevel(
                    id = "12-2",
                    unitId = 12,
                    title = "4 Area Sakti PivotTable Fields",
                    icon = "🧩",
                    xpReward = 45,
                    lessonCard = LessonCard(
                        badge = "Menguasai Panel Pivot",
                        heading = "Rows, Columns, Values, dan Filters",
                        points = listOf(
                            "Rows (Baris): Menampilkan kategori memanjang ke bawah.",
                            "Columns (Kolom): Menampilkan kategori menyamping ke kanan.",
                            "Values (Σ Nilai): Tempat field angka yang akan dihitung (Sum, Count, Average).",
                            "Filters (Saringan): Menyaring keseluruhan laporan berdasarkan kriteria tertentu."
                        ),
                        exampleCode = "Rows: Kota  |  Values: Sum of Omzet"
                    ),
                    questions = listOf(
                        Question.PivotBuilder(
                            prompt = "TUGAS 1: Susun Pivot Table untuk melihat Total Omzet per Kota! (Rows: Kota, Values: Omzet)",
                            tip = "Pilih 'Kota' pada ROWS dan 'Omzet' pada VALUES.",
                            dataset = listOf(
                                mapOf("Kota" to Text("Malang"), "Kategori" to Text("Kopi"), "Omzet" to Num(150000.0)),
                                mapOf("Kota" to Text("Surabaya"), "Kategori" to Text("Kopi"), "Omzet" to Num(250000.0)),
                                mapOf("Kota" to Text("Malang"), "Kategori" to Text("Roti"), "Omzet" to Num(100000.0)),
                                mapOf("Kota" to Text("Jakarta"), "Kategori" to Text("Kopi"), "Omzet" to Num(400000.0)),
                                mapOf("Kota" to Text("Surabaya"), "Kategori" to Text("Roti"), "Omzet" to Num(150000.0))
                            ),
                            availableFields = listOf("Kota", "Kategori", "Omzet"),
                            targetRows = "Kota",
                            targetColumns = "",
                            targetValues = "Omzet",
                            explanation = "Hebat! Kamu baru saja membangun Pivot Table pertamamu dalam sekejap!"
                        )
                    )
                ),
                LessonLevel(
                    id = "12-3",
                    unitId = 12,
                    title = "Matriks 2 Dimensi (Rows + Columns)",
                    icon = "🎛️",
                    xpReward = 50,
                    lessonCard = LessonCard(
                        badge = "Cross-Tabulation",
                        heading = "Membandingkan Dua Kategori Sekaligus",
                        points = listOf(
                            "Dengan mengisi Rows sekaligus Columns, kamu mendapatkan tabel matriks 2 arah lengkap dengan total baris dan Grand Total.",
                            "Kamu juga bisa klik kanan angka di Values → Summarize Values By (untuk ubah Sum ke Count/Average) atau Show Values As → % of Grand Total."
                        ),
                        exampleCode = "Rows: Kategori  |  Columns: Kota  |  Values: Sum of Omzet"
                    ),
                    questions = listOf(
                        Question.PivotBuilder(
                            prompt = "TUGAS 2: Buat tabel perbandingan Omzet tiap Kategori (Rows) terhadap masing-masing Kota (Columns)!",
                            tip = "Atur Rows = Kategori, Columns = Kota, Values = Omzet.",
                            dataset = listOf(
                                mapOf("Kota" to Text("Malang"), "Kategori" to Text("Kopi"), "Omzet" to Num(150000.0)),
                                mapOf("Kota" to Text("Surabaya"), "Kategori" to Text("Kopi"), "Omzet" to Num(250000.0)),
                                mapOf("Kota" to Text("Malang"), "Kategori" to Text("Roti"), "Omzet" to Num(100000.0)),
                                mapOf("Kota" to Text("Jakarta"), "Kategori" to Text("Kopi"), "Omzet" to Num(400000.0)),
                                mapOf("Kota" to Text("Surabaya"), "Kategori" to Text("Roti"), "Omzet" to Num(150000.0))
                            ),
                            availableFields = listOf("Kota", "Kategori", "Omzet"),
                            targetRows = "Kategori",
                            targetColumns = "Kota",
                            targetValues = "Omzet",
                            explanation = "Sempurna! Inilah laporan matriks 2 dimensi yang sangat disukai manajemen."
                        )
                    )
                ),
                LessonLevel(
                    id = "12-4",
                    unitId = 12,
                    title = "Slicer, Grouping Tanggal & Refresh",
                    icon = "🖱️",
                    xpReward = 55,
                    lessonCard = LessonCard(
                        badge = "Dashboard Interaktif",
                        heading = "Tombol Filter Visual & Pembaruan Data",
                        points = listOf(
                            "Insert Slicer: Membuat tombol-tombol filter visual cantik yang bisa diklik seperti aplikasi dashboard.",
                            "Group Date: Klik kanan tanggal di Pivot → Group untuk mengelompokkan otomatis per Bulan, Kuartal, atau Tahun.",
                            "Refresh (Alt + F5): Wajib diklik setiap kali data sumber diedit agar Pivot Table terbarui!"
                        ),
                        exampleCode = "PivotTable Analyze → Insert Slicer / Refresh"
                    ),
                    questions = listOf(
                        Question.MultipleChoice(
                            prompt = "Setelah kamu mengubah beberapa angka pada tabel sumber asli, mengapa angka di Pivot Table tidak langsung berubah dan apa yang harus dilakukan?",
                            tip = "Pivot Table menyimpan salinan cache agar ringan.",
                            options = listOf(
                                McqOption("Klik kanan pada Pivot Table lalu pilih 'Refresh' (atau tekan Alt + F5)", true),
                                McqOption("Hapus Pivot Table lalu buat ulang dari awal", false),
                                McqOption("Ketik ulang semua angka secara manual di Pivot Table", false),
                                McqOption("Ubah semua rumus menjadi huruf kecil", false)
                            ),
                            explanation = "Tepat sekali! Selalu lakukan 'Refresh' agar cache Pivot Table menyinkronkan data terbaru."
                        )
                    )
                ),
                LessonLevel(
                    id = "12-5",
                    unitId = 12,
                    title = "Ujian Akhir Grandmaster Excel!",
                    icon = "👑",
                    xpReward = 100,
                    lessonCard = LessonCard(
                        badge = "Tantangan Terakhir",
                        heading = "Studi Kasus Laporan Penjualan Direktur",
                        points = listOf(
                            "Kamu telah menempuh perjalanan dari tidak tahu apa-apa hingga menguasai puluhan rumus dan Pivot Table.",
                            "Selesaikan tantangan terakhir ini untuk menyandang gelar Grandmaster Excel & Pivot Table!"
                        ),
                        exampleCode = "Rows: Sales  |  Columns: Wilayah  |  Values: Sum of Penjualan"
                    ),
                    questions = listOf(
                        Question.PivotBuilder(
                            prompt = "UJIAN AKHIR: Direktur meminta matriks kinerja Sales (Rows: Sales) di tiap Wilayah (Columns: Wilayah) berdasarkan total Penjualan (Values: Penjualan)!",
                            tip = "Atur Rows = Sales, Columns = Wilayah, Values = Penjualan.",
                            dataset = listOf(
                                mapOf("Sales" to Text("Andi"), "Wilayah" to Text("Barat"), "Penjualan" to Num(3000000.0)),
                                mapOf("Sales" to Text("Bela"), "Wilayah" to Text("Timur"), "Penjualan" to Num(4500000.0)),
                                mapOf("Sales" to Text("Andi"), "Wilayah" to Text("Timur"), "Penjualan" to Num(2000000.0)),
                                mapOf("Sales" to Text("Cakra"), "Wilayah" to Text("Barat"), "Penjualan" to Num(5000000.0))
                            ),
                            availableFields = listOf("Sales", "Wilayah", "Penjualan"),
                            targetRows = "Sales",
                            targetColumns = "Wilayah",
                            targetValues = "Penjualan",
                            explanation = "SELAMAT! Kamu telah menaklukkan seluruh 12 Unit & 49 Level kurikulum Excel dari nol mutlak sampai Mahir Pivot Table!"
                        )
                    )
                )
            )
        )
    )
}
