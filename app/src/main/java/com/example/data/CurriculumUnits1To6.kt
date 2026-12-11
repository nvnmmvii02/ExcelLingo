package com.example.data

import androidx.compose.ui.graphics.Color
import com.example.model.CurriculumUnit
import com.example.model.ExcelValue
import com.example.model.ExcelValue.Bool
import com.example.model.ExcelValue.Num
import com.example.model.ExcelValue.Text
import com.example.model.LessonCard
import com.example.model.LessonLevel
import com.example.model.McqOption
import com.example.model.Question

internal object CurriculumUnits1To6 {
    val list: List<CurriculumUnit> = listOf(
        // ================= UNIT 1 =================
        CurriculumUnit(
            unitId = 1,
            title = "Unit 1: Nol Besar — Rumah Kerja Excel",
            subtitle = "Kenali grid, alamat sel, dan cara input data dari nol mutlak",
            headerColor = Color(0xFF107C41),
            borderColor = Color(0xFF0B5A2F),
            levels = listOf(
                LessonLevel(
                    id = "1-1",
                    unitId = 1,
                    title = "Workbook, Kolom, Baris & Sel",
                    icon = "🏠",
                    xpReward = 15,
                    lessonCard = LessonCard(
                        badge = "Konsep Dasar #1",
                        heading = "Mengenal Kertas Kerja Excel",
                        points = listOf(
                            "Workbook adalah keseluruhan file Excel (.xlsx), sedangkan Worksheet (Sheet) adalah lembaran tab di dalamnya.",
                            "Kolom (Column) memanjang vertikal dan ditandai dengan huruf: A, B, C, D...",
                            "Baris (Row) memanjang horizontal dan ditandai dengan angka: 1, 2, 3, 4...",
                            "Kotak pertemuan antara Kolom dan Baris disebut Sel (Cell)."
                        ),
                        exampleCode = "Kolom C + Baris 4 = Sel C4"
                    ),
                    questions = listOf(
                        Question.MultipleChoice(
                            prompt = "Dalam Microsoft Excel, bagian yang ditandai dengan huruf A, B, C, D secara vertikal disebut...",
                            tip = "Huruf berada di bagian atas layar dan memanjang dari atas ke bawah.",
                            options = listOf(
                                McqOption("Kolom (Column)", true),
                                McqOption("Baris (Row)", false),
                                McqOption("Formula Bar", false),
                                McqOption("Workbook", false)
                            ),
                            explanation = "Tepat! Kolom ditandai huruf (A, B, C...), sedangkan Baris ditandai angka (1, 2, 3...)."
                        ),
                        Question.MultipleChoice(
                            prompt = "Pertemuan antara Kolom D dan Baris 7 disebut apa?",
                            tip = "Sebutkan huruf kolom lebih dulu, baru nomor baris.",
                            options = listOf(
                                McqOption("Sel D7", true),
                                McqOption("Sel 7D", false),
                                McqOption("Range D:7", false),
                                McqOption("Sheet D7", false)
                            ),
                            explanation = "Benar sekali! Alamat sel selalu ditulis Kolom dulu lalu Baris (D7)."
                        )
                    )
                ),
                LessonLevel(
                    id = "1-2",
                    unitId = 1,
                    title = "Membaca Sel & Range (A1:C5)",
                    icon = "📐",
                    xpReward = 15,
                    lessonCard = LessonCard(
                        badge = "Konsep Dasar #2",
                        heading = "Satu Sel vs Sekumpulan Sel (Range)",
                        points = listOf(
                            "Jika kamu memilih 1 kotak saja, itu disebut Sel (misal: B2).",
                            "Jika kamu memblok banyak kotak sekaligus dari pojok kiri atas ke pojok kanan bawah, itu disebut Range.",
                            "Excel memakai tanda titik dua (:) yang artinya 'sampai dengan'."
                        ),
                        exampleCode = "B2:D6  →  Semua sel dari B2 sampai D6"
                    ),
                    questions = listOf(
                        Question.CellSelect(
                            prompt = "Ketuk sel yang berisi harga 'Kopi Susu' pada tabel kasir di bawah ini!",
                            tip = "Lihat baris 'Kopi Susu', lalu geser ke kolom 'Harga'.",
                            grid = listOf(
                                listOf(Text("Menu"), Text("Harga"), Text("Stok")),
                                listOf(Text("Teh Manis"), Num(5000.0), Num(20.0)),
                                listOf(Text("Kopi Susu"), Num(12000.0), Num(15.0)),
                                listOf(Text("Roti Bakar"), Num(15000.0), Num(8.0))
                            ),
                            targetCell = "B3",
                            explanation = "Hebat! 'Kopi Susu' ada di baris 3 dan 'Harga' ada di kolom B, jadi lokasinya adalah B3."
                        ),
                        Question.MultipleChoice(
                            prompt = "Penulisan Range yang mencakup kotak dari A1 sampai C10 adalah...",
                            tip = "Gunakan simbol titik dua (:) di tengahnya.",
                            options = listOf(
                                McqOption("A1:C10", true),
                                McqOption("A1-C10", false),
                                McqOption("A1;C10", false),
                                McqOption("A1..C10", false)
                            ),
                            explanation = "Sempurna! Tanda titik dua (:) menandakan rentang dari sel awal hingga sel akhir."
                        )
                    )
                ),
                LessonLevel(
                    id = "1-3",
                    unitId = 1,
                    title = "Teks vs Angka & Format Rupiah",
                    icon = "💰",
                    xpReward = 20,
                    lessonCard = LessonCard(
                        badge = "Jebakan Pemula!",
                        heading = "Jangan Pernah Ketik 'Rp' Secara Manual!",
                        points = listOf(
                            "Secara bawaan, Teks rata kiri, sedangkan Angka otomatis rata kanan.",
                            "Jika kamu mengetik Rp 50.000 secara manual, Excel menganggapnya TEKS dan tidak bisa dijumlahkan!",
                            "Solusinya: Ketik angkanya saja (50000), lalu ubah tampilan lewat menu Number Format → Currency / Accounting."
                        ),
                        exampleCode = "Ketik: 50000  →  Format Currency: Rp50.000"
                    ),
                    questions = listOf(
                        Question.CellSelect(
                            prompt = "Ketuk sel yang salah input (berupa teks karena diketik 'Rp' manual) sehingga tidak bisa dihitung!",
                            tip = "Cari sel yang mengandung huruf 'Rp'.",
                            grid = listOf(
                                listOf(Text("Item"), Text("Biaya")),
                                listOf(Text("Listrik"), Num(250000.0)),
                                listOf(Text("Internet"), Text("Rp 350.000")),
                                listOf(Text("Air"), Num(100000.0))
                            ),
                            targetCell = "B3",
                            explanation = "Jeli sekali! Sel B3 berisi teks 'Rp 350.000' sehingga akan diabaikan oleh rumus penjumlahan."
                        ),
                        Question.MultipleChoice(
                            prompt = "Bagaimana cara yang benar menuliskan harga sepuluh ribu rupiah agar bisa dihitung Excel?",
                            tip = "Ketik angkanya saja tanpa huruf atau titik pemisah ribuan manual.",
                            options = listOf(
                                McqOption("Ketik 10000 lalu gunakan format Currency/Accounting", true),
                                McqOption("Ketik Rp 10.000 langsung di dalam sel", false),
                                McqOption("Ketik '10000 memakai tanda petik satu", false),
                                McqOption("Ketik 10rb di dalam sel", false)
                            ),
                            explanation = "Betul! Biarkan isinya murni angka 10000 dan biarkan fitur Formatting yang memberi simbol mata uang."
                        )
                    )
                ),
                LessonLevel(
                    id = "1-4",
                    unitId = 1,
                    title = "Fill Handle (Tarik Otomatis) & Freeze",
                    icon = "🪄",
                    xpReward = 20,
                    lessonCard = LessonCard(
                        badge = "Fitur Hemat Waktu",
                        heading = "Tarik Rumus & Bekukan Judul Tabel",
                        points = listOf(
                            "Fill Handle adalah kotak hijau kecil di pojok kanan bawah sel aktif. Jika ditarik ke bawah, Excel otomatis menyalin rumus atau melanjutkan pola angka/tanggal!",
                            "Freeze Panes (di tab View) berfungsi membekukan baris judul paling atas agar tidak ikut hilang saat tabel digulir (scroll) ke bawah."
                        ),
                        exampleCode = "Pojok kanan bawah sel (+) → Tarik ke bawah = Auto-Copy Rumus"
                    ),
                    questions = listOf(
                        Question.MultipleChoice(
                            prompt = "Kamu memiliki 1.000 baris data dan tidak ingin baris judul (Header) di baris 1 hilang saat scroll ke bawah. Fitur apa yang digunakan?",
                            tip = "Ada di menu View → Freeze Panes.",
                            options = listOf(
                                McqOption("Freeze Top Row (Freeze Panes)", true),
                                McqOption("Merge & Center", false),
                                McqOption("Wrap Text", false),
                                McqOption("Delete Row", false)
                            ),
                            explanation = "Tepat! Freeze Top Row mengunci baris pertama agar selalu terlihat saat kamu menggulir ribuan baris data."
                        ),
                        Question.MultipleChoice(
                            prompt = "Titik kotak kecil di pojok kanan bawah sel yang bisa ditarik untuk menyalin rumus ke baris-baris bawahnya disebut...",
                            tip = "Saat kursor diarahkan ke sana, kursor berubah menjadi tanda tambah hitam (+).",
                            options = listOf(
                                McqOption("Fill Handle", true),
                                McqOption("Pivot Handle", false),
                                McqOption("Status Bar", false),
                                McqOption("Ribbon Tab", false)
                            ),
                            explanation = "Benar! Fill Handle membuatmu cukup menulis rumus 1 kali saja di baris atas, lalu tarik ke bawah untuk 1.000 baris!"
                        )
                    )
                )
            )
        ),

        // ================= UNIT 2 =================
        CurriculumUnit(
            unitId = 2,
            title = "Unit 2: Matematika & Kunci Sel ($)",
            subtitle = "Mulai menulis rumus pertama dan menguasai referensi sel",
            headerColor = Color(0xFF16A34A),
            borderColor = Color(0xFF15803D),
            levels = listOf(
                LessonLevel(
                    id = "2-1",
                    unitId = 2,
                    title = "Tanda Wajib (=), Tambah & Kurang",
                    icon = "➕",
                    xpReward = 20,
                    lessonCard = LessonCard(
                        badge = "Rumus Pertamamu!",
                        heading = "Aturan Emas Setiap Rumus Excel",
                        points = listOf(
                            "Setiap rumus Excel WAJIB diawali tanda sama dengan (=).",
                            "Gunakan alamat sel (seperti B2), bukan mengetik angkanya manual, agar hasil otomatis berubah jika data diedit.",
                            "Penjumlahan memakai + dan pengurangan memakai -."
                        ),
                        exampleCode = "=B2-B3   (Mengurangi isi sel B2 dengan sel B3)"
                    ),
                    questions = listOf(
                        Question.MultipleChoice(
                            prompt = "Jika kamu mengetik B2+B3 tanpa tanda sama dengan (=) di depannya, apa yang terjadi?",
                            tip = "Excel tidak tahu itu adalah perintah hitung.",
                            options = listOf(
                                McqOption("Excel menampilkannya sebagai tulisan teks biasa 'B2+B3'", true),
                                McqOption("Excel tetap menghitungnya otomatis", false),
                                McqOption("Komputer langsung mati", false),
                                McqOption("Sel berubah menjadi merah", false)
                            ),
                            explanation = "Betul! Tanpa tanda (=), Excel menganggap ketikanmu hanyalah catatan teks biasa."
                        ),
                        Question.FormulaBuilder(
                            prompt = "Hitung Sisa Saldo di sel B4 dengan mengurangi Pemasukan (B2) dengan Pengeluaran (B3)!",
                            tip = "Awali dengan = lalu ketik B2-B3.",
                            grid = listOf(
                                listOf(Text("Keterangan"), Text("Nominal")),
                                listOf(Text("Pemasukan"), Num(500000.0)),
                                listOf(Text("Pengeluaran"), Num(175000.0)),
                                listOf(Text("Sisa Saldo"), Text("?"))
                            ),
                            targetCell = "B4",
                            expectedValue = Num(325000.0),
                            mustContain = listOf("B2", "B3", "-"),
                            chips = listOf("=", "B2", "B3", "-", "+", "500000"),
                            explanation = "Mantap! Rumus =B2-B3 menghasilkan 325000."
                        )
                    )
                ),
                LessonLevel(
                    id = "2-2",
                    unitId = 2,
                    title = "Kali (*), Bagi (/), Pangkat (^) & Kurung",
                    icon = "✖️",
                    xpReward = 20,
                    lessonCard = LessonCard(
                        badge = "Operator Matematika",
                        heading = "Simbol Hitung di Keyboard Excel",
                        points = listOf(
                            "Perkalian memakai tanda bintang * (Shift + 8).",
                            "Pembagian memakai garis miring /.",
                            "Perpangkatan memakai tanda topi ^ (Shift + 6).",
                            "Gunakan tanda kurung ( ) untuk menentukan bagian mana yang harus dihitung lebih dulu!"
                        ),
                        exampleCode = "=(B2+C2)*D2   (Jumlahkan dulu B2+C2, baru dikali D2)"
                    ),
                    questions = listOf(
                        Question.FormulaBuilder(
                            prompt = "Hitung Total Harga di sel D2 dengan mengalikan Harga (B2) dan Jumlah Beli (C2)!",
                            tip = "Gunakan simbol bintang (*) untuk perkalian.",
                            grid = listOf(
                                listOf(Text("Barang"), Text("Harga"), Text("Qty"), Text("Total")),
                                listOf(Text("Pulpen"), Num(4000.0), Num(3.0), Text("?"))
                            ),
                            targetCell = "D2",
                            expectedValue = Num(12000.0),
                            mustContain = listOf("B2", "C2", "*"),
                            chips = listOf("=", "B2", "C2", "*", "+", "/", "(", ")"),
                            explanation = "Sempurna! =B2*C2 mengalikan 4000 dengan 3 menghasilkan 12000."
                        ),
                        Question.MultipleChoice(
                            prompt = "Berapa hasil dari rumus Excel =10+2*5 ?",
                            tip = "Excel mengikuti urutan matematika standar (Kali/Bagi dikerjakan sebelum Tambah/Kurang).",
                            options = listOf(
                                McqOption("20 (karena 2*5 dihitung dulu, lalu +10)", true),
                                McqOption("60", false),
                                McqOption("17", false),
                                McqOption("#ERROR!", false)
                            ),
                            explanation = "Cerdas! Perkalian dikerjakan lebih dulu (2*5=10), baru ditambah 10 menjadi 20. Jika ingin 10+2 dulu, tulis =(10+2)*5."
                        )
                    )
                ),
                LessonLevel(
                    id = "2-3",
                    unitId = 2,
                    title = "Kunci Sel Absolut (\$A\$1 / F4)",
                    icon = "🔒",
                    xpReward = 25,
                    lessonCard = LessonCard(
                        badge = "Skill Wajib Dunia Kerja",
                        heading = "Mengunci Sel dengan Tanda Dolar ($)",
                        points = listOf(
                            "Saat rumus ditarik ke bawah, referensi sel otomatis ikut turun (B3 jadi B4, dst). Ini disebut Referensi Relatif.",
                            "Jika kamu mengalikan semua harga dengan 1 sel tarif pajak di \$B\$1, sel B1 tidak boleh ikut turun!",
                            "Tambahkan tanda \$ di depan huruf dan angka (\$B\$1) atau tekan tombol F4 di keyboard untuk menguncinya."
                        ),
                        exampleCode = "=B3*\$B\$1   (B3 ikut turun saat ditarik, \$B\$1 tetap terkunci)"
                    ),
                    questions = listOf(
                        Question.FormulaBuilder(
                            prompt = "Hitung PPN 11% untuk Laptop di sel C3 dengan mengalikan Harga (B3) dengan Tarif PPN terkunci (\$B\$1)!",
                            tip = "Gunakan referensi terkunci \$B\$1 agar aman saat rumus ditarik ke baris bawah.",
                            grid = listOf(
                                listOf(Text("Tarif PPN"), Num(0.11), Text("")),
                                listOf(Text("Produk"), Text("Harga"), Text("PPN")),
                                listOf(Text("Laptop"), Num(10000000.0), Text("?")),
                                listOf(Text("Mouse"), Num(200000.0), Text(""))
                            ),
                            targetCell = "C3",
                            expectedValue = Num(1100000.0),
                            mustContain = listOf("B3", "\$B\$1", "*"),
                            chips = listOf("=", "B3", "\$B\$1", "B1", "*"),
                            explanation = "Brilian! Dengan =B3*\$B\$1, saat ditarik ke C4, B3 berubah jadi B4 sementara \$B\$1 tetap terkunci."
                        ),
                        Question.MultipleChoice(
                            prompt = "Tombol pintas (shortcut) pada keyboard Windows untuk menambahkan tanda dolar ($) secara otomatis pada sel adalah...",
                            tip = "Terletak di deretan tombol fungsi paling atas keyboard.",
                            options = listOf(
                                McqOption("F4", true),
                                McqOption("F1", false),
                                McqOption("Ctrl + Z", false),
                                McqOption("Alt + Tab", false)
                            ),
                            explanation = "Tepat! Menekan F4 akan mengubah B1 menjadi \$B\$1 secara instan."
                        )
                    )
                ),
                LessonLevel(
                    id = "2-4",
                    unitId = 2,
                    title = "Menghitung Persentase & Diskon",
                    icon = "🏷️",
                    xpReward = 25,
                    lessonCard = LessonCard(
                        badge = "Aplikasi Kasir & Bisnis",
                        heading = "Rumus Persentase & Harga Setelah Diskon",
                        points = listOf(
                            "Di Excel, 20% sama nilainya dengan 0.2.",
                            "Untuk menghitung potongan diskon: =Harga * Persen_Diskon.",
                            "Untuk menghitung harga bayar setelah diskon: =Harga * (1 - Persen_Diskon)."
                        ),
                        exampleCode = "=B2*(1-C2)   (Harga 100.000 diskon 20% = 80.000)"
                    ),
                    questions = listOf(
                        Question.FormulaBuilder(
                            prompt = "Hitung Harga Akhir setelah diskon di sel D2! Harga Awal ada di B2 (100.000) dan Diskon ada di C2 (0.2).",
                            tip = "Gunakan rumus =B2*(1-C2)",
                            grid = listOf(
                                listOf(Text("Produk"), Text("Harga Awal"), Text("Diskon"), Text("Harga Akhir")),
                                listOf(Text("Jaket"), Num(100000.0), Num(0.2), Text("?"))
                            ),
                            targetCell = "D2",
                            expectedValue = Num(80000.0),
                            mustContain = listOf("B2", "C2", "*"),
                            chips = listOf("=", "B2", "C2", "*", "-", "1", "(", ")"),
                            explanation = "Hebat! =B2*(1-C2) langsung menghitung harga bersih setelah diskon yaitu 80.000."
                        )
                    )
                )
            )
        ),

        // ================= UNIT 3 =================
        CurriculumUnit(
            unitId = 3,
            title = "Unit 3: Jurus Statistik & Agregasi",
            subtitle = "Kuasai 8 fungsi statistik paling sering dipakai di kantor",
            headerColor = Color(0xFF1CB0F6),
            borderColor = Color(0xFF1899D6),
            levels = listOf(
                LessonLevel(
                    id = "3-1",
                    unitId = 3,
                    title = "SUM — Menjumlahkan Sekaligus",
                    icon = "∑",
                    xpReward = 20,
                    lessonCard = LessonCard(
                        badge = "Fungsi #1 Paling Populer",
                        heading = "SUM(sel_awal:sel_akhir)",
                        points = listOf(
                            "Daripada menulis =B2+B3+B4+B5 satu per satu, gunakan fungsi SUM.",
                            "SUM menjumlahkan seluruh angka dalam sebuah rentang (Range) dan otomatis mengabaikan sel teks."
                        ),
                        exampleCode = "=SUM(B2:B5)"
                    ),
                    questions = listOf(
                        Question.FormulaBuilder(
                            prompt = "Jumlahkan seluruh Omzet dari B2 sampai B5 pada sel B6 menggunakan SUM!",
                            tip = "Ketik =SUM(B2:B5)",
                            grid = listOf(
                                listOf(Text("Hari"), Text("Omzet")),
                                listOf(Text("Senin"), Num(150000.0)),
                                listOf(Text("Selasa"), Num(200000.0)),
                                listOf(Text("Rabu"), Num(175000.0)),
                                listOf(Text("Kamis"), Num(225000.0)),
                                listOf(Text("Total"), Text("?"))
                            ),
                            targetCell = "B6",
                            expectedValue = Num(750000.0),
                            mustContain = listOf("SUM", "B2:B5"),
                            chips = listOf("=", "SUM(", "B2:B5", ")"),
                            explanation = "Sempurna! =SUM(B2:B5) menghasilkan 750000."
                        )
                    )
                ),
                LessonLevel(
                    id = "3-2",
                    unitId = 3,
                    title = "AVERAGE — Menghitung Rata-Rata",
                    icon = "📊",
                    xpReward = 20,
                    lessonCard = LessonCard(
                        badge = "Fungsi Statistik",
                        heading = "AVERAGE(sel_awal:sel_akhir)",
                        points = listOf(
                            "AVERAGE menghitung nilai rata-rata (total dibagi banyaknya data angka).",
                            "Sel yang benar-benar kosong tidak ikut dihitung sebagai pembagi, berbeda dengan sel berisi angka 0."
                        ),
                        exampleCode = "=AVERAGE(B2:B5)"
                    ),
                    questions = listOf(
                        Question.FormulaBuilder(
                            prompt = "Hitung nilai RATA-RATA ujian siswa (B2:B5) pada sel B6!",
                            tip = "Gunakan =AVERAGE(B2:B5)",
                            grid = listOf(
                                listOf(Text("Nama"), Text("Nilai")),
                                listOf(Text("Andi"), Num(80.0)),
                                listOf(Text("Budi"), Num(90.0)),
                                listOf(Text("Citra"), Num(70.0)),
                                listOf(Text("Dina"), Num(100.0)),
                                listOf(Text("Rata-rata"), Text("?"))
                            ),
                            targetCell = "B6",
                            expectedValue = Num(85.0),
                            mustContain = listOf("AVERAGE", "B2:B5"),
                            chips = listOf("=", "AVERAGE(", "SUM(", "B2:B5", ")"),
                            explanation = "Tepat! Rata-rata dari keempat siswa tersebut adalah 85."
                        )
                    )
                ),
                LessonLevel(
                    id = "3-3",
                    unitId = 3,
                    title = "MAX & MIN — Tertinggi & Terendah",
                    icon = "🏔️",
                    xpReward = 25,
                    lessonCard = LessonCard(
                        badge = "Pencari Ekstrem",
                        heading = "MAX(range) & MIN(range)",
                        points = listOf(
                            "MAX mencari angka paling besar/tinggi dalam suatu rentang.",
                            "MIN mencari angka paling kecil/rendah dalam suatu rentang."
                        ),
                        exampleCode = "=MAX(B2:B5)   dan   =MIN(B2:B5)"
                    ),
                    questions = listOf(
                        Question.FormulaBuilder(
                            prompt = "Cari skor TERTINGGI dari rentang B2:B5 di sel B6!",
                            tip = "Gunakan fungsi MAX.",
                            grid = listOf(
                                listOf(Text("Tim"), Text("Skor")),
                                listOf(Text("Garuda"), Num(42.0)),
                                listOf(Text("Elang"), Num(58.0)),
                                listOf(Text("Rajawali"), Num(51.0)),
                                listOf(Text("Merpati"), Num(39.0)),
                                listOf(Text("Tertinggi"), Text("?"))
                            ),
                            targetCell = "B6",
                            expectedValue = Num(58.0),
                            mustContain = listOf("MAX", "B2:B5"),
                            chips = listOf("=", "MAX(", "MIN(", "B2:B5", ")"),
                            explanation = "Mantap! Nilai tertinggi adalah 58."
                        ),
                        Question.FormulaBuilder(
                            prompt = "Sekarang cari skor TERENDAH dari rentang B2:B5 di sel B6!",
                            tip = "Gunakan fungsi MIN.",
                            grid = listOf(
                                listOf(Text("Tim"), Text("Skor")),
                                listOf(Text("Garuda"), Num(42.0)),
                                listOf(Text("Elang"), Num(58.0)),
                                listOf(Text("Rajawali"), Num(51.0)),
                                listOf(Text("Merpati"), Num(39.0)),
                                listOf(Text("Terendah"), Text("?"))
                            ),
                            targetCell = "B6",
                            expectedValue = Num(39.0),
                            mustContain = listOf("MIN", "B2:B5"),
                            chips = listOf("=", "MIN(", "MAX(", "B2:B5", ")"),
                            explanation = "Tepat sekali! =MIN(B2:B5) menemukan nilai terendah yaitu 39."
                        )
                    )
                ),
                LessonLevel(
                    id = "3-4",
                    unitId = 3,
                    title = "COUNT, COUNTA & COUNTBLANK",
                    icon = "🔢",
                    xpReward = 25,
                    lessonCard = LessonCard(
                        badge = "Trio Penghitung Data",
                        heading = "Beda COUNT, COUNTA, dan COUNTBLANK",
                        points = listOf(
                            "COUNT(range): Menghitung banyaknya sel yang berisi ANGKA saja.",
                            "COUNTA(range): Menghitung banyaknya sel yang TIDAK KOSONG (baik angka maupun teks).",
                            "COUNTBLANK(range): Menghitung banyaknya sel yang KOSONG."
                        ),
                        exampleCode = "=COUNTA(B2:B6)  →  Menghitung semua sel terisi"
                    ),
                    questions = listOf(
                        Question.FormulaBuilder(
                            prompt = "Hitung jumlah karyawan yang SUDAH absen (sel terisi teks 'Hadir' di B2:B6) pada sel B7!",
                            tip = "Karena isinya teks, gunakan COUNTA(B2:B6).",
                            grid = listOf(
                                listOf(Text("Karyawan"), Text("Status")),
                                listOf(Text("Rina"), Text("Hadir")),
                                listOf(Text("Bima"), Text("")),
                                listOf(Text("Sari"), Text("Hadir")),
                                listOf(Text("Tono"), Text("Hadir")),
                                listOf(Text("Dedi"), Text("")),
                                listOf(Text("Sudah Hadir"), Text("?"))
                            ),
                            targetCell = "B7",
                            expectedValue = Num(3.0),
                            mustContain = listOf("COUNTA", "B2:B6"),
                            chips = listOf("=", "COUNTA(", "COUNT(", "COUNTBLANK(", "B2:B6", ")"),
                            explanation = "Cerdas! COUNTA menghitung sel yang terisi teks maupun angka."
                        ),
                        Question.FormulaBuilder(
                            prompt = "Hitung berapa karyawan yang BELUM absen (sel kosong di B2:B6) pada sel B7!",
                            tip = "Gunakan COUNTBLANK(B2:B6).",
                            grid = listOf(
                                listOf(Text("Karyawan"), Text("Status")),
                                listOf(Text("Rina"), Text("Hadir")),
                                listOf(Text("Bima"), Text("")),
                                listOf(Text("Sari"), Text("Hadir")),
                                listOf(Text("Tono"), Text("Hadir")),
                                listOf(Text("Dedi"), Text("")),
                                listOf(Text("Belum Absen"), Text("?"))
                            ),
                            targetCell = "B7",
                            expectedValue = Num(2.0),
                            mustContain = listOf("COUNTBLANK", "B2:B6"),
                            chips = listOf("=", "COUNTBLANK(", "COUNTA(", "B2:B6", ")"),
                            explanation = "Tepat! COUNTBLANK menemukan 2 sel kosong."
                        )
                    )
                ),
                LessonLevel(
                    id = "3-5",
                    unitId = 3,
                    title = "LARGE & SMALL — Juara ke-2 & ke-3",
                    icon = "🥈",
                    xpReward = 30,
                    lessonCard = LessonCard(
                        badge = "Naik Tingkat!",
                        heading = "Mencari Nilai Terbesar/Terkecil ke-N",
                        points = listOf(
                            "MAX hanya mencari juara 1. Bagaimana jika ingin mencari juara ke-2 atau ke-3?",
                            "Gunakan LARGE(range, k) untuk mencari nilai terbesar urutan ke-k.",
                            "Gunakan SMALL(range, k) untuk mencari nilai terkecil urutan ke-k."
                        ),
                        exampleCode = "=LARGE(B2:B5, 2)  →  Nilai terbesar ke-2"
                    ),
                    questions = listOf(
                        Question.FormulaBuilder(
                            prompt = "Cari nilai terbesar KE-2 (Runner-Up) dari daftar nilai di B2:B5 pada sel B6!",
                            tip = "Gunakan =LARGE(B2:B5, 2)",
                            grid = listOf(
                                listOf(Text("Peserta"), Text("Skor")),
                                listOf(Text("Ayu"), Num(95.0)),
                                listOf(Text("Beni"), Num(88.0)),
                                listOf(Text("Caca"), Num(91.0)),
                                listOf(Text("Dodi"), Num(79.0)),
                                listOf(Text("Juara 2"), Text("?"))
                            ),
                            targetCell = "B6",
                            expectedValue = Num(91.0),
                            mustContain = listOf("LARGE", "B2:B5", "2"),
                            chips = listOf("=", "LARGE(", "SMALL(", "B2:B5", ",", "2", "1", ")"),
                            explanation = "Luar biasa! Juara 1 adalah 95, dan =LARGE(B2:B5, 2) menemukan juara 2 yaitu 91."
                        )
                    )
                )
            )
        ),

        // ================= UNIT 4 =================
        CurriculumUnit(
            unitId = 4,
            title = "Unit 4: Pembulatan & Matematika Lanjut",
            subtitle = "Rapikan angka desimal dan hitung perkalian massal",
            headerColor = Color(0xFF0284C7),
            borderColor = Color(0xFF0369A1),
            levels = listOf(
                LessonLevel(
                    id = "4-1",
                    unitId = 4,
                    title = "ROUND — Pembulatan Standar",
                    icon = "🎯",
                    xpReward = 25,
                    lessonCard = LessonCard(
                        badge = "Kerapian Laporan Keuangan",
                        heading = "ROUND(angka, jumlah_digit_desimal)",
                        points = listOf(
                            "ROUND membulatkan angka sesuai aturan matematika (5 ke atas dibulatkan naik).",
                            "Argumen kedua adalah jumlah angka di belakang koma: isi 0 untuk bilangan bulat, atau 2 untuk 2 desimal."
                        ),
                        exampleCode = "=ROUND(15.678, 1)  →  Hasilnya 15.7"
                    ),
                    questions = listOf(
                        Question.FormulaBuilder(
                            prompt = "Bulatkan angka di sel A2 (3450.75) menjadi bilangan bulat (0 desimal) di sel B2!",
                            tip = "Gunakan =ROUND(A2, 0)",
                            grid = listOf(
                                listOf(Text("Angka Asli"), Text("Dibulatkan")),
                                listOf(Num(3450.75), Text("?"))
                            ),
                            targetCell = "B2",
                            expectedValue = Num(3451.0),
                            mustContain = listOf("ROUND", "A2", "0"),
                            chips = listOf("=", "ROUND(", "A2", ",", "0", "2", ")"),
                            explanation = "Tepat! =ROUND(A2, 0) membulatkan 3450.75 menjadi 3451."
                        )
                    )
                ),
                LessonLevel(
                    id = "4-2",
                    unitId = 4,
                    title = "ROUNDUP & ROUNDDOWN",
                    icon = "↕️",
                    xpReward = 25,
                    lessonCard = LessonCard(
                        badge = "Pembulatan Paksa",
                        heading = "Selalu Naik vs Selalu Turun",
                        points = listOf(
                            "ROUNDUP(angka, digit): Selalu membulatkan KE ATAS (cocok untuk menghitung kebutuhan bahan/kemasan).",
                            "ROUNDDOWN(angka, digit): Selalu membulatkan KE BAWAH (membuang sisa desimal)."
                        ),
                        exampleCode = "=ROUNDUP(4.1, 0)  →  5   |   =ROUNDDOWN(4.9, 0)  →  4"
                    ),
                    questions = listOf(
                        Question.FormulaBuilder(
                            prompt = "Butuh 4.2 dus keramik. Bulatkan KE ATAS (0 desimal) di sel B2 agar tidak kekurangan stok!",
                            tip = "Gunakan =ROUNDUP(A2, 0)",
                            grid = listOf(
                                listOf(Text("Kebutuhan"), Text("Order Dus")),
                                listOf(Num(4.2), Text("?"))
                            ),
                            targetCell = "B2",
                            expectedValue = Num(5.0),
                            mustContain = listOf("ROUNDUP", "A2", "0"),
                            chips = listOf("=", "ROUNDUP(", "ROUNDDOWN(", "A2", ",", "0", ")"),
                            explanation = "Cerdas! Meskipun komanya .2, ROUNDUP memaksa naik menjadi 5 dus."
                        )
                    )
                ),
                LessonLevel(
                    id = "4-3",
                    unitId = 4,
                    title = "MOD & ABS — Sisa Bagi & Nilai Mutlak",
                    icon = "➗",
                    xpReward = 30,
                    lessonCard = LessonCard(
                        badge = "Rumus Cerdas Logistik",
                        heading = "MOD(angka, pembagi) & ABS(angka)",
                        points = listOf(
                            "MOD menghasilkan sisa pembagian. Sangat berguna untuk mengecek bilangan ganjil/genap atau sisa barang di luar kardus.",
                            "ABS mengubah angka negatif menjadi positif (nilai mutlak)."
                        ),
                        exampleCode = "=MOD(10, 3)  →  1   |   =ABS(-50)  →  50"
                    ),
                    questions = listOf(
                        Question.FormulaBuilder(
                            prompt = "Ada 25 kue (A2) dimasukkan ke kotak isi 6 (B2). Hitung SISA kue di sel C2 menggunakan MOD!",
                            tip = "Gunakan =MOD(A2, B2)",
                            grid = listOf(
                                listOf(Text("Total Kue"), Text("Isi/Kotak"), Text("Sisa Kue")),
                                listOf(Num(25.0), Num(6.0), Text("?"))
                            ),
                            targetCell = "C2",
                            expectedValue = Num(1.0),
                            mustContain = listOf("MOD", "A2", "B2"),
                            chips = listOf("=", "MOD(", "ABS(", "A2", "B2", ",", ")"),
                            explanation = "Hebat! 25 dibagi 6 dapat 4 kotak dengan sisa 1 kue (=MOD(A2,B2))."
                        )
                    )
                ),
                LessonLevel(
                    id = "4-4",
                    unitId = 4,
                    title = "SUMPRODUCT — Kali & Jumlah Sekaligus",
                    icon = "⚡",
                    xpReward = 35,
                    lessonCard = LessonCard(
                        badge = "Jurus Hemat Kolom",
                        heading = "SUMPRODUCT(kolom1, kolom2)",
                        points = listOf(
                            "Biasanya kamu harus membuat kolom 'Subtotal' dulu baru menjumlahkannya.",
                            "SUMPRODUCT langsung mengalikan baris demi baris antara dua kolom lalu menjumlahkan semuanya dalam 1 rumus!"
                        ),
                        exampleCode = "=SUMPRODUCT(B2:B4, C2:C4)"
                    ),
                    questions = listOf(
                        Question.FormulaBuilder(
                            prompt = "Hitung Total Belanja langsung di sel B5 tanpa kolom bantuan menggunakan SUMPRODUCT(B2:B4, C2:C4)!",
                            tip = "Ketik =SUMPRODUCT(B2:B4, C2:C4)",
                            grid = listOf(
                                listOf(Text("Item"), Text("Harga"), Text("Qty")),
                                listOf(Text("Buku"), Num(10000.0), Num(2.0)),
                                listOf(Text("Pena"), Num(5000.0), Num(4.0)),
                                listOf(Text("Tas"), Num(50000.0), Num(1.0)),
                                listOf(Text("Total"), Text("?"))
                            ),
                            targetCell = "B5",
                            expectedValue = Num(90000.0),
                            mustContain = listOf("SUMPRODUCT", "B2:B4", "C2:C4"),
                            chips = listOf("=", "SUMPRODUCT(", "B2:B4", "C2:C4", ",", ")"),
                            explanation = "Luar biasa! (10000*2) + (5000*4) + (50000*1) = 90.000 dalam satu langkah!"
                        )
                    )
                )
            )
        ),

        // ================= UNIT 5 =================
        CurriculumUnit(
            unitId = 5,
            title = "Unit 5: Logika Keputusan (IF & Friends)",
            subtitle = "Ajari Excel mengambil keputusan otomatis berdasarkan syarat",
            headerColor = Color(0xFFFF9600),
            borderColor = Color(0xFFE08000),
            levels = listOf(
                LessonLevel(
                    id = "5-1",
                    unitId = 5,
                    title = "Operator Logika (=, >, <, >=, <=, <>)",
                    icon = "⚖️",
                    xpReward = 25,
                    lessonCard = LessonCard(
                        badge = "Bahasa Perbandingan Excel",
                        heading = "6 Simbol Perbandingan Wajib",
                        points = listOf(
                            "= (sama dengan), > (lebih besar), < (lebih kecil).",
                            ">= (lebih besar atau sama dengan), <= (lebih kecil atau sama dengan).",
                            "<> artinya TIDAK SAMA DENGAN."
                        ),
                        exampleCode = "B2<>0   (Artinya: isi sel B2 tidak sama dengan nol)"
                    ),
                    questions = listOf(
                        Question.MultipleChoice(
                            prompt = "Simbol apa yang digunakan di Excel untuk menyatakan 'TIDAK SAMA DENGAN'?",
                            tip = "Gabungan tanda lebih kecil dan lebih besar yang saling berhadapan.",
                            options = listOf(
                                McqOption("<>", true),
                                McqOption("!=", false),
                                McqOption("=/=", false),
                                McqOption("NOT=", false)
                            ),
                            explanation = "Tepat! Di Excel, 'tidak sama dengan' ditulis <> (contoh: A2<>\"Lunas\")."
                        )
                    )
                ),
                LessonLevel(
                    id = "5-2",
                    unitId = 5,
                    title = "IF Tunggal — Jika Benar vs Salah",
                    icon = "🧠",
                    xpReward = 30,
                    lessonCard = LessonCard(
                        badge = "Otak Pengambil Keputusan",
                        heading = "IF(syarat, jika_benar, jika_salah)",
                        points = listOf(
                            "Argumen 1: Syarat yang diuji (misal B2>=75).",
                            "Argumen 2: Hasil jika syarat terpenuhi.",
                            "Argumen 3: Hasil jika syarat tidak terpenuhi.",
                            "Setiap kata/teks di dalam rumus wajib diapit tanda kutip ganda \"...\"."
                        ),
                        exampleCode = "=IF(B2>=75, \"Lulus\", \"Remedial\")"
                    ),
                    questions = listOf(
                        Question.FormulaBuilder(
                            prompt = "Isi Status di C2: Jika Nilai (B2) >= 75 tampilkan \"Lulus\", selain itu \"Remedial\".",
                            tip = "Pastikan teks diapit tanda kutip ganda.",
                            grid = listOf(
                                listOf(Text("Siswa"), Text("Nilai"), Text("Status")),
                                listOf(Text("Fajar"), Num(82.0), Text("?")),
                                listOf(Text("Gita"), Num(68.0), Text(""))
                            ),
                            targetCell = "C2",
                            expectedValue = Text("Lulus"),
                            mustContain = listOf("IF", "B2>=75", "\"Lulus\"", "\"Remedial\""),
                            chips = listOf("=", "IF(", "B2>=75", ",", "\"Lulus\"", "\"Remedial\"", ")"),
                            explanation = "Hebat! Karena 82 >= 75 bernilai benar, hasilnya adalah \"Lulus\"."
                        )
                    )
                ),
                LessonLevel(
                    id = "5-3",
                    unitId = 5,
                    title = "AND & OR — Banyak Syarat Sekaligus",
                    icon = "🔗",
                    xpReward = 30,
                    lessonCard = LessonCard(
                        badge = "Syarat Ganda",
                        heading = "AND(syarat1, syarat2) vs OR(syarat1, syarat2)",
                        points = listOf(
                            "AND menghasilkan TRUE hanya jika SEMUA syarat terpenuhi.",
                            "OR menghasilkan TRUE jika SALAH SATU syarat saja terpenuhi.",
                            "Keduanya sering digabung ke dalam rumus IF(AND(...), ...)."
                        ),
                        exampleCode = "=AND(B2>100, C2=100)"
                    ),
                    questions = listOf(
                        Question.FormulaBuilder(
                            prompt = "Uji kelayakan bonus di D2: Penjualan (B2) > 100 DAN Absensi (C2) = 100 menggunakan AND!",
                            tip = "Gunakan =AND(B2>100, C2=100)",
                            grid = listOf(
                                listOf(Text("Nama"), Text("Penjualan"), Text("Absensi"), Text("Layak?")),
                                listOf(Text("Hendra"), Num(120.0), Num(100.0), Text("?"))
                            ),
                            targetCell = "D2",
                            expectedValue = Bool(true),
                            mustContain = listOf("AND", "B2>100", "C2=100"),
                            chips = listOf("=", "AND(", "OR(", "B2>100", "C2=100", ",", ")"),
                            explanation = "Sempurna! Kedua syarat terpenuhi sehingga menghasilkan TRUE."
                        )
                    )
                ),
                LessonLevel(
                    id = "5-4",
                    unitId = 5,
                    title = "IFS — Banyak Cabang Tanpa Ribet",
                    icon = "🌿",
                    xpReward = 35,
                    lessonCard = LessonCard(
                        badge = "Pengganti IF Bertingkat",
                        heading = "IFS(syarat1, hasil1, syarat2, hasil2, ...)",
                        points = listOf(
                            "Jika punya banyak tingkatan (misal Grade A, B, C), kamu tidak perlu menumpuk banyak kurung IF(IF(IF(...))).",
                            "Gunakan IFS secara berpasangan: syarat 1 lalu hasil 1, syarat 2 lalu hasil 2."
                        ),
                        exampleCode = "=IFS(B2>=90, \"A\", B2>=80, \"B\", B2<80, \"C\")"
                    ),
                    questions = listOf(
                        Question.FormulaBuilder(
                            prompt = "Tentukan Grade di C2 dengan IFS: Jika B2>=90 maka \"A\", jika B2>=80 maka \"B\"!",
                            tip = "Gunakan =IFS(B2>=90, \"A\", B2>=80, \"B\")",
                            grid = listOf(
                                listOf(Text("Nama"), Text("Nilai"), Text("Grade")),
                                listOf(Text("Nadia"), Num(85.0), Text("?"))
                            ),
                            targetCell = "C2",
                            expectedValue = Text("B"),
                            mustContain = listOf("IFS", "B2>=90", "\"A\"", "B2>=80", "\"B\""),
                            chips = listOf("=", "IFS(", "B2>=90", "\"A\"", "B2>=80", "\"B\"", ",", ")"),
                            explanation = "Mantap! 85 tidak >=90, tetapi >=80 sehingga IFS mengembalikan \"B\"."
                        )
                    )
                ),
                LessonLevel(
                    id = "5-5",
                    unitId = 5,
                    title = "IFERROR — Anti Error di Laporan",
                    icon = "🛡️",
                    xpReward = 35,
                    lessonCard = LessonCard(
                        badge = "Tampilan Profesional",
                        heading = "IFERROR(rumus_utama, nilai_jika_error)",
                        points = listOf(
                            "Pembagian dengan nol menghasilkan error #DIV/0!, sedangkan data tidak ketemu menghasilkan #N/A.",
                            "Bungkus rumusmu dengan IFERROR agar jika error diganti angka 0 atau teks rapi."
                        ),
                        exampleCode = "=IFERROR(A2/B2, 0)"
                    ),
                    questions = listOf(
                        Question.FormulaBuilder(
                            prompt = "Bungkus pembagian A2/B2 dengan IFERROR di sel C2 agar jika B2 bernilai 0, hasilnya menjadi 0 (bukan #DIV/0!)!",
                            tip = "Ketik =IFERROR(A2/B2, 0)",
                            grid = listOf(
                                listOf(Text("Total"), Text("Pembagi"), Text("Hasil")),
                                listOf(Num(500.0), Num(0.0), Text("?"))
                            ),
                            targetCell = "C2",
                            expectedValue = Num(0.0),
                            mustContain = listOf("IFERROR", "A2/B2", "0"),
                            chips = listOf("=", "IFERROR(", "A2/B2", ",", "0", ")"),
                            explanation = "Sangat rapi! Error #DIV/0! berhasil ditangani menjadi angka 0."
                        )
                    )
                )
            )
        ),

        // ================= UNIT 6 =================
        CurriculumUnit(
            unitId = 6,
            title = "Unit 6: Hitung & Jumlah Bersyarat",
            subtitle = "Rekap laporan berdasarkan kriteria tertentu secara otomatis",
            headerColor = Color(0xFFF59E0B),
            borderColor = Color(0xFFD97706),
            levels = listOf(
                LessonLevel(
                    id = "6-1",
                    unitId = 6,
                    title = "COUNTIF — Hitung 1 Kriteria",
                    icon = "🎯",
                    xpReward = 30,
                    lessonCard = LessonCard(
                        badge = "Rekap Otomatis",
                        heading = "COUNTIF(rentang_kriteria, kriteria)",
                        points = listOf(
                            "COUNTIF menghitung berapa banyak sel di dalam rentang yang cocok dengan kriteria yang kamu tentukan.",
                            "Kriteria teks atau operator perbandingan (seperti \">100\") wajib diapit tanda kutip."
                        ),
                        exampleCode = "=COUNTIF(A2:A5, \"Elektronik\")"
                    ),
                    questions = listOf(
                        Question.FormulaBuilder(
                            prompt = "Hitung berapa kali kategori \"Elektronik\" muncul pada A2:A5 di sel B6!",
                            tip = "Gunakan =COUNTIF(A2:A5, \"Elektronik\")",
                            grid = listOf(
                                listOf(Text("Kategori"), Text("Omzet")),
                                listOf(Text("Elektronik"), Num(5000000.0)),
                                listOf(Text("Fashion"), Num(300000.0)),
                                listOf(Text("Elektronik"), Num(2500000.0)),
                                listOf(Text("Kuliner"), Num(150000.0)),
                                listOf(Text("Jml Elektronik"), Text("?"))
                            ),
                            targetCell = "B6",
                            expectedValue = Num(2.0),
                            mustContain = listOf("COUNTIF", "A2:A5", "\"Elektronik\""),
                            chips = listOf("=", "COUNTIF(", "A2:A5", ",", "\"Elektronik\"", ")"),
                            explanation = "Tepat! Ada 2 transaksi berkategori Elektronik."
                        )
                    )
                ),
                LessonLevel(
                    id = "6-2",
                    unitId = 6,
                    title = "COUNTIFS — Hitung Banyak Kriteria",
                    icon = "🎛️",
                    xpReward = 35,
                    lessonCard = LessonCard(
                        badge = "Multi-Kriteria",
                        heading = "COUNTIFS(rentang1, kriteria1, rentang2, kriteria2)",
                        points = listOf(
                            "Gunakan COUNTIFS (dengan huruf S di belakang) jika syaratnya lebih dari satu!",
                            "Contoh: Menghitung transaksi di kota Jakarta yang statusnya Lunas."
                        ),
                        exampleCode = "=COUNTIFS(A2:A5, \"Jakarta\", B2:B5, \"Lunas\")"
                    ),
                    questions = listOf(
                        Question.FormulaBuilder(
                            prompt = "Hitung berapa transaksi di \"Jakarta\" (A2:A5) yang berstatus \"Lunas\" (B2:B5) di sel B6!",
                            tip = "Gunakan =COUNTIFS(A2:A5, \"Jakarta\", B2:B5, \"Lunas\")",
                            grid = listOf(
                                listOf(Text("Kota"), Text("Status")),
                                listOf(Text("Jakarta"), Text("Lunas")),
                                listOf(Text("Jakarta"), Text("Pending")),
                                listOf(Text("Bandung"), Text("Lunas")),
                                listOf(Text("Jakarta"), Text("Lunas")),
                                listOf(Text("Jakarta Lunas"), Text("?"))
                            ),
                            targetCell = "B6",
                            expectedValue = Num(2.0),
                            mustContain = listOf("COUNTIFS", "A2:A5", "\"Jakarta\"", "B2:B5", "\"Lunas\""),
                            chips = listOf("=", "COUNTIFS(", "A2:A5", "B2:B5", "\"Jakarta\"", "\"Lunas\"", ",", ")"),
                            explanation = "Hebat! Ada 2 baris yang memenuhi kedua syarat sekaligus."
                        )
                    )
                ),
                LessonLevel(
                    id = "6-3",
                    unitId = 6,
                    title = "SUMIF — Jumlahkan 1 Kriteria",
                    icon = "💵",
                    xpReward = 35,
                    lessonCard = LessonCard(
                        badge = "Favorit Akuntan & Admin",
                        heading = "SUMIF(rentang_kriteria, kriteria, rentang_angka)",
                        points = listOf(
                            "SUMIF menjumlahkan angka hanya pada baris yang memenuhi kriteria tertentu.",
                            "Ingat urutannya: 1. Kolom syarat → 2. Syaratnya → 3. Kolom angka yang dijumlah."
                        ),
                        exampleCode = "=SUMIF(A2:A5, \"Elektronik\", B2:B5)"
                    ),
                    questions = listOf(
                        Question.FormulaBuilder(
                            prompt = "Jumlahkan TOTAL OMZET (B2:B5) khusus kategori \"Elektronik\" (A2:A5) di sel B6!",
                            tip = "Gunakan =SUMIF(A2:A5, \"Elektronik\", B2:B5)",
                            grid = listOf(
                                listOf(Text("Kategori"), Text("Omzet")),
                                listOf(Text("Elektronik"), Num(5000000.0)),
                                listOf(Text("Fashion"), Num(300000.0)),
                                listOf(Text("Elektronik"), Num(2500000.0)),
                                listOf(Text("Kuliner"), Num(150000.0)),
                                listOf(Text("Omzet Elektronik"), Text("?"))
                            ),
                            targetCell = "B6",
                            expectedValue = Num(7500000.0),
                            mustContain = listOf("SUMIF", "A2:A5", "\"Elektronik\"", "B2:B5"),
                            chips = listOf("=", "SUMIF(", "A2:A5", "B2:B5", ",", "\"Elektronik\"", ")"),
                            explanation = "Luar biasa! SUMIF menjumlahkan 5.000.000 + 2.500.000 = 7.500.000."
                        )
                    )
                ),
                LessonLevel(
                    id = "6-4",
                    unitId = 6,
                    title = "SUMIFS & AVERAGEIF",
                    icon = "📈",
                    xpReward = 40,
                    lessonCard = LessonCard(
                        badge = "Perhatikan Urutan Argumen!",
                        heading = "SUMIFS(kolom_jumlah, kolom_syarat1, syarat1, ...)",
                        points = listOf(
                            "Berbeda dari SUMIF, pada SUMIFS kolom angka yang dijumlah diletakkan PALING DEPAN!",
                            "Sedangkan AVERAGEIF menghitung rata-rata dengan 1 kriteria."
                        ),
                        exampleCode = "=SUMIFS(C2:C5, A2:A5, \"Kopi\", B2:B5, \"Malang\")"
                    ),
                    questions = listOf(
                        Question.FormulaBuilder(
                            prompt = "Jumlahkan Omzet (C2:C5) khusus produk \"Kopi\" (A2:A5) di kota \"Malang\" (B2:B5) pada sel C6!",
                            tip = "Pada SUMIFS, rentang jumlah (C2:C5) ditaruh paling awal!",
                            grid = listOf(
                                listOf(Text("Produk"), Text("Kota"), Text("Omzet")),
                                listOf(Text("Kopi"), Text("Malang"), Num(200000.0)),
                                listOf(Text("Kopi"), Text("Surabaya"), Num(300000.0)),
                                listOf(Text("Teh"), Text("Malang"), Num(100000.0)),
                                listOf(Text("Kopi"), Text("Malang"), Num(250000.0)),
                                listOf(Text("Hasil"), Text(""), Text("?"))
                            ),
                            targetCell = "C6",
                            expectedValue = Num(450000.0),
                            mustContain = listOf("SUMIFS", "C2:C5", "A2:A5", "\"Kopi\"", "B2:B5", "\"Malang\""),
                            chips = listOf("=", "SUMIFS(", "C2:C5", "A2:A5", "B2:B5", "\"Kopi\"", "\"Malang\"", ",", ")"),
                            explanation = "Sempurna! Total omzet Kopi di Malang adalah 200.000 + 250.000 = 450.000."
                        )
                    )
                )
            )
        )
    )
}
