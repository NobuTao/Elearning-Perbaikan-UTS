package com.example.elearning.ui.theme

import com.example.elearning.data.Catatan

/**
 * Data class yang menyimpan seluruh keadaan (State) UI untuk layar E-Learning.
 * Menampung input untuk 4 kolom: Mata Kuliah, Judul Materi, Dosen, dan Isi Catatan.
 */
data class CatatanUiState(
    val daftar: List<Catatan> = emptyList(),
    val mataKuliahInput: String = "",
    val judulInput: String = "",
    val dosenInput: String = "",
    val isiInput: String = "",
    val sedangMemuat: Boolean = true,
    val pesan: String? = null
)
