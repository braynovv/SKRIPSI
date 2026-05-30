package com.example.sipkitk.dummy

// ─── Enums ───────────────────────────────────────────────────────────────────

enum class StatusPengajuan {
    MENUNGGU,
    VERIFIKASI_TENDIK,
    REVISI,
    DITOLAK_TENDIK,
    LOLOS_VERIFIKASI,
    DISETUJUI,
    DITOLAK_KOORDINATOR
}

enum class TipeNotifikasi { DISETUJUI, DITOLAK, REVISI, PROSES }

enum class UserRole { MAHASISWA, TENDIK, KOORDINATOR, ADMIN }

// ─── Data Classes ─────────────────────────────────────────────────────────────

data class PengajuanKP(
    val id: String,
    val namaMahasiswa: String,
    val nim: String,
    val jenisKP: String,
    val namaInstansi: String,
    val alamatInstansi: String,
    val tanggalMulai: String,
    val tanggalSelesai: String,
    val jenisBidang: String,
    val sksLulus: Int,
    val dosenUsulan: String?,
    val status: StatusPengajuan,
    val tanggalDiajukan: String,
    val catatanTolak: String? = null,
    val dosenPembimbing: String? = null,
    val judulKP: String = ""
)

data class Dosen(
    val id: String,
    val nama: String,
    val nip: String,
    val bidangKeahlian: String,
    val kuota: Int = 5
)

data class NotifikasiItem(
    val id: String,
    val judul: String,
    val waktu: String,
    val tipe: TipeNotifikasi
)

data class BerkasItem(
    val id: String,
    val nama: String,
    val format: String,
    val ukuran: String,
    val sudahUpload: Boolean = false,
    val tanggalUpload: String = ""
)

data class UserAkun(
    val id: String,
    val nama: String,
    val email: String,
    val role: String,
    val nim: String? = null,
    val nip: String? = null,
    val fakultas: String? = null,
    val jurusan: String? = null,
    val prodi: String? = null
)

data class RiwayatItem(
    val id: String,
    val namaMahasiswa: String,
    val nim: String,
    val instansi: String,
    val tanggal: String,
    val status: StatusPengajuan
)

data class BottomNavItem(
    val route: String,
    val label: String,
    val icon: androidx.compose.ui.graphics.vector.ImageVector,
    val iconSelected: androidx.compose.ui.graphics.vector.ImageVector = icon
)
