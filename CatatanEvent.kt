package com.example.elearning.ui.theme

/**
 * Sealed interface yang merepresentasikan tindakan (Event) pengguna pada antarmuka E-Learning.
 * Mengakomodasi perubahan nilai input untuk 4 kolom data serta event Simpan dan Hapus.
 */
sealed interface CatatanEvent {
    /** Event ketika input Kolom 1 (Mata Kuliah) berubah */
    data class MataKuliahBerubah(val nilai: String) : CatatanEvent

    /** Event ketika input Kolom 2 (Judul Materi) berubah */
    data class JudulBerubah(val nilai: String) : CatatanEvent

    /** Event ketika input Kolom 3 (Dosen / Pengajar) berubah */
    data class DosenBerubah(val nilai: String) : CatatanEvent

    /** Event ketika input Kolom 4 (Isi Catatan / Ringkasan) berubah */
    data class IsiBerubah(val nilai: String) : CatatanEvent

    /** Event saat tombol Simpan ditekan */
    data object Simpan : CatatanEvent

    /** Event saat tombol Hapus ditekan */
    data class Hapus(val id: Int) : CatatanEvent
}
