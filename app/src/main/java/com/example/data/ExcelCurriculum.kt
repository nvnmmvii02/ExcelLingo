package com.example.data

import com.example.model.CurriculumUnit
import com.example.model.ExcelValue
import com.example.model.FormulaDictionaryEntry
import com.example.model.LessonLevel

object ExcelCurriculum {
    val units: List<CurriculumUnit> = CurriculumUnits1To6.list + CurriculumUnits7To12.list

    val allLevelsFlat: List<LessonLevel> = units.flatMap { it.levels }

    val defaultSandboxGrid: List<List<ExcelValue>> = listOf(
        listOf(ExcelValue.Text("Produk"), ExcelValue.Text("Harga"), ExcelValue.Text("Qty"), ExcelValue.Text("Total")),
        listOf(ExcelValue.Text("Kopi Arabika"), ExcelValue.Num(45000.0), ExcelValue.Num(3.0), ExcelValue.Text("=B2*C2")),
        listOf(ExcelValue.Text("Teh Matcha"), ExcelValue.Num(30000.0), ExcelValue.Num(4.0), ExcelValue.Text("=B3*C3")),
        listOf(ExcelValue.Text("Cokelat Bubuk"), ExcelValue.Num(35000.0), ExcelValue.Num(2.0), ExcelValue.Text("=B4*C4")),
        listOf(ExcelValue.Text("Total Omzet"), ExcelValue.Text(""), ExcelValue.Text(""), ExcelValue.Text("=SUM(D2:D4)"))
    )

    val sandboxPivotDataset: List<Map<String, ExcelValue>> = listOf(
        mapOf("Wilayah" to ExcelValue.Text("Barat"), "Kategori" to ExcelValue.Text("Kopi"), "Omzet" to ExcelValue.Num(450000.0)),
        mapOf("Wilayah" to ExcelValue.Text("Timur"), "Kategori" to ExcelValue.Text("Kopi"), "Omzet" to ExcelValue.Num(600000.0)),
        mapOf("Wilayah" to ExcelValue.Text("Barat"), "Kategori" to ExcelValue.Text("Snack"), "Omzet" to ExcelValue.Num(250000.0)),
        mapOf("Wilayah" to ExcelValue.Text("Tengah"), "Kategori" to ExcelValue.Text("Kopi"), "Omzet" to ExcelValue.Num(500000.0)),
        mapOf("Wilayah" to ExcelValue.Text("Timur"), "Kategori" to ExcelValue.Text("Snack"), "Omzet" to ExcelValue.Num(300000.0))
    )

    val formulaDictionary: List<FormulaDictionaryEntry> = listOf(
        FormulaDictionaryEntry("SUM", "Matematika", "=SUM(number1, [number2])", "Menjumlahkan seluruh angka dalam sel atau rentang.", "=SUM(B2:B10)"),
        FormulaDictionaryEntry("AVERAGE", "Statistik", "=AVERAGE(number1, [number2])", "Menghitung nilai rata-rata dari sekumpulan angka.", "=AVERAGE(C2:C20)"),
        FormulaDictionaryEntry("MAX / MIN", "Statistik", "=MAX(range) / =MIN(range)", "Mencari nilai terbesar (MAX) atau terkecil (MIN).", "=MAX(D2:D50)"),
        FormulaDictionaryEntry("COUNT", "Statistik", "=COUNT(range)", "Menghitung banyaknya sel yang berisi ANGKA saja.", "=COUNT(B2:B15)"),
        FormulaDictionaryEntry("COUNTA", "Statistik", "=COUNTA(range)", "Menghitung banyaknya sel yang TIDAK KOSONG (teks maupun angka).", "=COUNTA(A2:A15)"),
        FormulaDictionaryEntry("COUNTBLANK", "Statistik", "=COUNTBLANK(range)", "Menghitung banyaknya sel yang benar-benar kosong.", "=COUNTBLANK(B2:B15)"),
        FormulaDictionaryEntry("LARGE / SMALL", "Statistik", "=LARGE(range, k) / =SMALL(range, k)", "Mencari nilai terbesar atau terkecil urutan ke-k (misal juara 2).", "=LARGE(B2:B10, 2)"),
        FormulaDictionaryEntry("ROUND", "Pembulatan", "=ROUND(angka, jumlah_digit)", "Membulatkan angka ke jumlah desimal tertentu sesuai aturan standar.", "=ROUND(A2, 0)"),
        FormulaDictionaryEntry("ROUNDUP / ROUNDDOWN", "Pembulatan", "=ROUNDUP(angka, digit)", "Memaksa pembulatan selalu ke atas (UP) atau selalu ke bawah (DOWN).", "=ROUNDUP(4.1, 0)"),
        FormulaDictionaryEntry("MOD", "Matematika", "=MOD(angka, pembagi)", "Mengembalikan sisa hasil pembagian.", "=MOD(25, 6)"),
        FormulaDictionaryEntry("ABS", "Matematika", "=ABS(angka)", "Mengubah angka negatif menjadi nilai mutlak (positif).", "=ABS(-150)"),
        FormulaDictionaryEntry("SUMPRODUCT", "Matematika", "=SUMPRODUCT(array1, array2)", "Mengalikan elemen antar rentang lalu menjumlahkan semuanya sekaligus.", "=SUMPRODUCT(B2:B5, C2:C5)"),
        FormulaDictionaryEntry("IF", "Logika", "=IF(syarat, jika_benar, jika_salah)", "Menguji suatu kondisi dan mengembalikan hasil berbeda sesuai kebenarannya.", "=IF(B2>=75, \"Lulus\", \"Ulang\")"),
        FormulaDictionaryEntry("AND / OR", "Logika", "=AND(syarat1, syarat2) / =OR(...)", "AND benar jika semua syarat terpenuhi; OR benar jika salah satu terpenuhi.", "=AND(B2>100, C2=100)"),
        FormulaDictionaryEntry("IFS", "Logika", "=IFS(syarat1, hasil1, syarat2, hasil2)", "Menguji banyak kondisi berurutan tanpa menumpuk banyak IF.", "=IFS(B2>=90,\"A\", B2>=80,\"B\")"),
        FormulaDictionaryEntry("IFERROR", "Logika", "=IFERROR(rumus, nilai_jika_error)", "Menangkap pesan error (#N/A, #DIV/0!) dan menggantinya dengan pesan rapi.", "=IFERROR(A2/B2, 0)"),
        FormulaDictionaryEntry("COUNTIF", "Kriteria", "=COUNTIF(range, kriteria)", "Menghitung jumlah sel yang memenuhi 1 kriteria tertentu.", "=COUNTIF(B2:B20, \"Hadir\")"),
        FormulaDictionaryEntry("COUNTIFS", "Kriteria", "=COUNTIFS(range1, krit1, range2, krit2)", "Menghitung jumlah baris yang memenuhi banyak kriteria sekaligus.", "=COUNTIFS(A2:A10,\"Jakarta\",B2:B10,\"Lunas\")"),
        FormulaDictionaryEntry("SUMIF", "Kriteria", "=SUMIF(range_kriteria, kriteria, range_jumlah)", "Menjumlahkan angka hanya pada baris yang memenuhi 1 kriteria.", "=SUMIF(A2:A10, \"Kopi\", C2:C10)"),
        FormulaDictionaryEntry("SUMIFS", "Kriteria", "=SUMIFS(range_jumlah, range1, krit1, ...)", "Menjumlahkan angka dengan banyak syarat sekaligus.", "=SUMIFS(C2:C10, A2:A10,\"Kopi\", B2:B10,\"Malang\")"),
        FormulaDictionaryEntry("AVERAGEIF", "Kriteria", "=AVERAGEIF(range_krit, krit, range_rata)", "Menghitung rata-rata angka berdasarkan kriteria tertentu.", "=AVERAGEIF(A2:A10, \"Malang\", B2:B10)"),
        FormulaDictionaryEntry("LEFT / RIGHT / MID", "Teks", "=LEFT(teks, jml) / =MID(teks, mulai, jml)", "Mengambil sebagian karakter teks dari kiri, kanan, atau tengah.", "=LEFT(A2, 3)"),
        FormulaDictionaryEntry("LEN", "Teks", "=LEN(teks)", "Menghitung jumlah total karakter dalam sebuah sel.", "=LEN(A2)"),
        FormulaDictionaryEntry("FIND / SEARCH", "Teks", "=FIND(teks_cari, di_teks)", "Mencari nomor posisi urutan suatu huruf/simbol dalam teks.", "=FIND(\"@\", A2)"),
        FormulaDictionaryEntry("UPPER / LOWER / PROPER", "Teks", "=PROPER(teks)", "Mengubah huruf kapital (BESAR semua, kecil semua, atau Kapital Awal Kata).", "=PROPER(A2)"),
        FormulaDictionaryEntry("TRIM", "Teks", "=TRIM(teks)", "Menghapus spasi berlebih yang tidak perlu pada teks.", "=TRIM(A2)"),
        FormulaDictionaryEntry("CONCAT / TEXTJOIN", "Teks", "=TEXTJOIN(\", \", TRUE, A2:C2)", "Menggabungkan beberapa teks/sel menjadi satu kalimat.", "=A2&\" \"&B2"),
        FormulaDictionaryEntry("TODAY / NOW", "Tanggal", "=TODAY() / =NOW()", "Menampilkan tanggal hari ini atau tanggal beserta jam saat ini.", "=TODAY()"),
        FormulaDictionaryEntry("DAY / MONTH / YEAR", "Tanggal", "=YEAR(tgl) / =MONTH(tgl) / =DAY(tgl)", "Mengekstrak komponen hari, bulan, atau tahun dari sebuah tanggal.", "=YEAR(A2)"),
        FormulaDictionaryEntry("DATEDIF", "Tanggal", "=DATEDIF(tgl_awal, tgl_akhir, \"Y\")", "Menghitung selisih umur atau masa kerja dalam Tahun (Y), Bulan (M), atau Hari (D).", "=DATEDIF(A2, TODAY(), \"Y\")"),
        FormulaDictionaryEntry("NETWORKDAYS / EDATE", "Tanggal", "=NETWORKDAYS(awal, akhir) / =EDATE(tgl, bln)", "Menghitung hari kerja (tanpa akhir pekan) atau tanggal jatuh tempo N bulan.", "=EDATE(A2, 12)"),
        FormulaDictionaryEntry("VLOOKUP", "Pencarian", "=VLOOKUP(kunci, tabel, no_kolom, FALSE)", "Mencari data secara vertikal pada kolom pertama tabel referensi.", "=VLOOKUP(A2, \$E\$2:\$G\$10, 3, FALSE)"),
        FormulaDictionaryEntry("HLOOKUP", "Pencarian", "=HLOOKUP(kunci, tabel, no_baris, FALSE)", "Mencari data secara horizontal pada baris pertama tabel referensi.", "=HLOOKUP(A2, \$A\$4:\$D\$5, 2, FALSE)"),
        FormulaDictionaryEntry("INDEX & MATCH", "Pencarian", "=INDEX(kolom_hasil, MATCH(kunci, kolom_cari, 0))", "Kombinasi fleksibel mencari ke kiri maupun ke kanan.", "=INDEX(A2:A10, MATCH(E2, B2:B10, 0))"),
        FormulaDictionaryEntry("XLOOKUP", "Pencarian", "=XLOOKUP(kunci, kolom_cari, kolom_hasil, [tdk_ada])", "Pengganti modern VLOOKUP yang super fleksibel dan anti ribet.", "=XLOOKUP(D2, B2:B9, A2:A9, \"Kosong\")"),
        FormulaDictionaryEntry("PMT", "Keuangan", "=PMT(bunga_bln, periode_bln, pinjaman)", "Menghitung angsuran/cicilan tetap per bulan untuk pinjaman.", "=PMT(0.12/12, 24, 10000000)"),
        FormulaDictionaryEntry("SUBTOTAL", "Database", "=SUBTOTAL(9, range)", "Menjumlahkan/menghitung hanya baris yang tampak setelah tabel difilter.", "=SUBTOTAL(9, B2:B100)"),
        FormulaDictionaryEntry("UNIQUE / SORT / FILTER", "Array Dinamis", "=FILTER(tabel, syarat) / =UNIQUE(range)", "Menarik daftar unik, mengurutkan, atau menyaring banyak baris otomatis.", "=FILTER(A2:C20, B2:B20=\"Lunas\")"),
        FormulaDictionaryEntry("PIVOT TABLE", "Analisis Data", "Insert → PivotTable (Rows, Columns, Values, Filters)", "Fitur interaktif merangkum ribuan baris data menjadi laporan ringkas tanpa rumus.", "Rows: Kota | Columns: Produk | Values: Sum of Omzet")
    )
}
