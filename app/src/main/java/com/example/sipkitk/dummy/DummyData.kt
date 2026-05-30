package com.example.sipkitk.dummy

object DummyData {

    // ─── Current logged-in user (dummy) ──────────────────────────────────────
    val currentMahasiswa = UserAkun(
        id = "m1", nama = "Ahmad Ridwan", email = "ahmad.ridwan@student.itk.ac.id",
        role = "Mahasiswa", nim = "11191016",
        fakultas = "Fakultas Sains dan Teknologi Informasi",
        jurusan = "Jurusan Teknik Elektro, Informatika, dan Bisnis",
        prodi = "Informatika"
    )

    val currentTendik = UserAkun(
        id = "t1", nama = "Staff Tendik", email = "tendik@itk.ac.id",
        role = "Tenaga Kependidikan", nip = "198001012010011001"
    )

    val currentKoordinator = UserAkun(
        id = "k1", nama = "Koordinator 1", email = "koordinator.kp@itk.ac.id",
        role = "Koordinator KP", nip = "198807252014031004"
    )

    val currentAdmin = UserAkun(
        id = "a1", nama = "Admin", email = "admin@itk.ac.id",
        role = "Administrator", nip = "0"
    )

    // ─── Pengajuan KP ─────────────────────────────────────────────────────────
    val pengajuanList = listOf(
        PengajuanKP(
            id = "p1", namaMahasiswa = "Ahmad Ridwan", nim = "11191016",
            jenisKP = "KP Reguler", namaInstansi = "PT. Teknologi Nusantara",
            alamatInstansi = "Jl. Alam No. 1, Balikpapan",
            tanggalMulai = "1 Juli 2024", tanggalSelesai = "31 Agustus 2024",
            jenisBidang = "IT", sksLulus = 21, dosenUsulan = "Dr. Ahmad Sulaiman",
            status = StatusPengajuan.MENUNGGU, tanggalDiajukan = "12 Oktober 2023",
            judulKP = "Analisis Sistem Keamanan Jaringan PT. Tech"
        ),
        PengajuanKP(
            id = "p2", namaMahasiswa = "Siti Aminah", nim = "11191016",
            jenisKP = "KP Reguler", namaInstansi = "GOJEK",
            alamatInstansi = "Jl. Alam No. 5, Jakarta",
            tanggalMulai = "1 Juli 2024", tanggalSelesai = "31 Agustus 2024",
            jenisBidang = "IT", sksLulus = 24, dosenUsulan = null,
            status = StatusPengajuan.LOLOS_VERIFIKASI, tanggalDiajukan = "11 Oktober 2023"
        ),
        PengajuanKP(
            id = "p3", namaMahasiswa = "Budi Santoso", nim = "11191017",
            jenisKP = "KP Konversi", namaInstansi = "BADAK LNG",
            alamatInstansi = "Jl. BADAK, Bontang",
            tanggalMulai = "1 Juli 2024", tanggalSelesai = "31 Agustus 2024",
            jenisBidang = "Migas", sksLulus = 20, dosenUsulan = null,
            status = StatusPengajuan.DITOLAK_TENDIK, tanggalDiajukan = "10 Oktober 2023",
            catatanTolak = "SKS Lulus anda tidak memenuhi ketentuan pendaftaran Kerja Praktik"
        ),
        PengajuanKP(
            id = "p4", namaMahasiswa = "Dian Fitriani", nim = "11191018",
            jenisKP = "KP Reguler", namaInstansi = "Gojek Indonesia",
            alamatInstansi = "Jl. Gojek, Jakarta",
            tanggalMulai = "1 Oktober 2025", tanggalSelesai = "31 Desember 2025",
            jenisBidang = "IT", sksLulus = 22, dosenUsulan = null,
            status = StatusPengajuan.DITOLAK_KOORDINATOR, tanggalDiajukan = "9 Oktober 2025",
            catatanTolak = "SKS lulus anda tidak memenuhi ketentuan pendaftaran Kerja Praktik"
        ),
        PengajuanKP(
            id = "p5", namaMahasiswa = "Aditya Rizky", nim = "11191016",
            jenisKP = "KP Reguler", namaInstansi = "PT. Teknologi Indonesia",
            alamatInstansi = "Jl. Teknologi, Surabaya",
            tanggalMulai = "1 Oktober 2025", tanggalSelesai = "31 Desember 2025",
            jenisBidang = "IT", sksLulus = 24, dosenUsulan = null,
            status = StatusPengajuan.DISETUJUI, tanggalDiajukan = "12 Oktober 2025",
            dosenPembimbing = "Dr. Ahmad Sulaiman"
        ),
        PengajuanKP(
            id = "p6", namaMahasiswa = "Citra Maudy", nim = "11191016",
            jenisKP = "KP Reguler", namaInstansi = "Shopee International Indonesia",
            alamatInstansi = "Jl. Shopee, Jakarta",
            tanggalMulai = "1 Oktober 2025", tanggalSelesai = "31 Desember 2025",
            jenisBidang = "IT", sksLulus = 23, dosenUsulan = null,
            status = StatusPengajuan.REVISI, tanggalDiajukan = "11 Oktober 2023",
            catatanTolak = "Berkas Form KP anda tidak sesuai mohon diperbaiki",
            judulKP = "Analisis Sistem Keamanan Jaringan PT. Tech"
        ),
    )

    // Current mahasiswa pengajuan (with status revisi for demo)
    val myPengajuan = pengajuanList[5]

    // Antrean tendik (waiting verification)
    val antreanTendik get() = listOf(
        pengajuanList[0], pengajuanList[1], pengajuanList[2]
    )

    // Antrean koordinator (lolos verifikasi)
    val antreanKoordinator get() = listOf(pengajuanList[1])

    // ─── Dosen ────────────────────────────────────────────────────────────────
    val dosenList = listOf(
        Dosen("d1", "Dr. Ahmad Sulaiman",    "199001012019031001", "Rekayasa Perangkat Lunak", 5),
        Dosen("d2", "Prof. Budi Santoso",    "198502152012011002", "Jaringan Komputer",         4),
        Dosen("d3", "Dr. Citra Dewi",        "199203102018012003", "Kecerdasan Buatan",         5),
        Dosen("d4", "Dr. Dian Prasetyo",     "198807252014031004", "Sistem Informasi",          3),
        Dosen("d5", "Eko Wahyudi, M.T.",     "199105112019032005", "Embedded Systems",          5),
    )

    // ─── Notifikasi ───────────────────────────────────────────────────────────
    val notifikasiList = listOf(
        NotifikasiItem("n1", "Berkas disetujui oleh Tendik",      "10 Mei 2026, 10:30", TipeNotifikasi.DISETUJUI),
        NotifikasiItem("n2", "Berkas ditolak oleh Tendik",        "10 Mei 2026, 09:15", TipeNotifikasi.DITOLAK),
        NotifikasiItem("n3", "Berkas disetujui oleh Koordinator", "11 Mei 2026, 11:20", TipeNotifikasi.DISETUJUI),
        NotifikasiItem("n4", "Pengajuan sedang diproses",         "9 Mei 2026, 14:00",  TipeNotifikasi.PROSES),
    )

    // ─── Berkas upload ────────────────────────────────────────────────────────
    val berkasUploadList = listOf(
        BerkasItem("b1", "Form Kerja Praktik",          "PDF", "Maks. 5MB"),
        BerkasItem("b2", "Transkip Sementara",           "PDF", "Maks. 2MB"),
        BerkasItem("b3", "Surat Persetujuan KP dari Mitra", "PDF", "Maks. 2MB"),
    )

    val berkasVerifikasiList = listOf(
        BerkasItem("bv1", "Surat Persetujuan KP Mitra.pdf", "PDF", "5.1 MB", true, "24 Oct 2023"),
        BerkasItem("bv2", "Form_KP.pdf",                   "PDF", "2.3 MB", true, "24 Oct 2023"),
        BerkasItem("bv3", "Transkrip_Nilai.pdf",           "PDF", "1.8 MB", true, "23 Oct 2023"),
    )

    // ─── User Accounts ────────────────────────────────────────────────────────
    val userAkunList = listOf(
        UserAkun("u1", "Ahmad Ridwan",    "ahmad.ridwan@student.itk.ac.id",    "Mahasiswa",            nim = "11191016"),
        UserAkun("u2", "Siti Aminah",     "siti.aminah@student.itk.ac.id",     "Mahasiswa",            nim = "11191017"),
        UserAkun("u3", "Budi Santoso",    "budi.santoso@student.itk.ac.id",    "Mahasiswa",            nim = "11191018"),
        UserAkun("u4", "Ahmad Sulaiman",  "ahmad.sulaiman@itk.ac.id",          "Tenaga Kependidikan",  nip = "199001012019031001"),
        UserAkun("u5", "Koordinator KP", "koordinator.kp@itk.ac.id",          "Koordinator KP",       nip = "198807252014031004"),
    )

    // ─── Riwayat Koordinator ──────────────────────────────────────────────────
    val riwayatKoordinatorList = listOf(
        RiwayatItem("r1", "Aditya Rizky",  "11191016", "PT. Teknologi Indonesia",    "12 Okt 2025", StatusPengajuan.DISETUJUI),
        RiwayatItem("r2", "Budi Nugraha",  "11191016", "Bank Mandiri (Persero)",     "11 Okt 2025", StatusPengajuan.DISETUJUI),
        RiwayatItem("r3", "Citra Maudy",   "11191016", "Shopee International Indonesia", "11 Okt 2025", StatusPengajuan.DISETUJUI),
        RiwayatItem("r4", "Dian Fitriani", "11191016", "Gojek Indonesia",            "9 Okt 2025",  StatusPengajuan.DITOLAK_KOORDINATOR),
    )

    // ─── Riwayat Tendik ──────────────────────────────────────────────────────
    val riwayatTendikList = listOf(
        RiwayatItem("rt1", "Aditya Rizky",  "11191016", "PT. Teknologi Indonesia",    "12 Okt 2025", StatusPengajuan.LOLOS_VERIFIKASI),
        RiwayatItem("rt2", "Siti Aminah",   "11191016", "GOJEK",                      "11 Okt 2025", StatusPengajuan.LOLOS_VERIFIKASI),
        RiwayatItem("rt3", "Citra Maudy",   "11191016", "Shopee International",       "11 Okt 2025", StatusPengajuan.REVISI),
        RiwayatItem("rt4", "Budi Santoso",  "11191017", "BADAK LNG",                  "10 Okt 2025", StatusPengajuan.DITOLAK_TENDIK),
    )
}
