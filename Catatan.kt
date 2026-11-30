package com.example.elearning.data

/**
 * Data class yang merepresentasikan entitas Catatan Materi E-Learning.
 * Memiliki 4 kolom utama: Mata Kuliah, Judul Materi, Dosen/Pengajar, dan Isi Catatan.
 *
 * @property id Nomor identifikasi unik catatan.
 * @property mataKuliah Kolom 1: Nama Mata Kuliah / Topik E-Learning.
 * @property judul Kolom 2: Judul Materi / Modul.
 * @property dosen Kolom 3: Dosen / Pengajar Materi.
 * @property isi Kolom 4: Isi Catatan / Ringkasan Pembelajaran.
 */
data class Catatan(
    val id: Int,
    val mataKuliah: String,
    val judul: String,
    val dosen: String,
    val isi: String
)
