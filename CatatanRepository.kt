package com.example.elearning.data

import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

/**
 * CatatanRepository bertindak sebagai sumber data tunggal (Single Source of Truth) untuk data E-Learning.
 * Mengelola penyimpanan dalam memori (in-memory data source) dengan 4 kolom data.
 */
class CatatanRepository {
    private val data = mutableListOf<Catatan>()
    private var idBerikutnya = 1

    private val _catatan = MutableStateFlow<List<Catatan>>(emptyList())
    val catatan: StateFlow<List<Catatan>> = _catatan.asStateFlow()

    /**
     * Memuat data awal topik E-Learning dengan 4 kolom informasi.
     */
    suspend fun muatAwal() {
        delay(400)
        if (data.isEmpty()) {
            data.addAll(
                listOf(
                    Catatan(
                        id = idBerikutnya++,
                        mataKuliah = "Pemrograman Mobile",
                        judul = "Jetpack Compose & State Management",
                        dosen = "Dr. Eng. Dian Pratama, M.T.",
                        isi = "Mempelajari Recomposition, ViewModel, StateFlow, dan Unidirectional Data Flow dalam pengembangan Android modern."
                    ),
                    Catatan(
                        id = idBerikutnya++,
                        mataKuliah = "Basis Data Lanjut",
                        judul = "Normalisasi Database & Transaksi SQL",
                        dosen = "Prof. Budi Santoso, Ph.D.",
                        isi = "Materi aturan normalisasi 1NF hingga 3NF, prinsip ACID pada transaksi database, dan otomasi query."
                    ),
                    Catatan(
                        id = idBerikutnya++,
                        mataKuliah = "Kecerdasan Buatan",
                        judul = "Pengenalan Neural Network",
                        dosen = "Dr. Siti Aminah, M.Kom.",
                        isi = "Konsep dasar Perceptron, Multi-Layer Perceptron, fungsi aktivasi (ReLU, Sigmoid), serta algoritma Backpropagation."
                    ),
                    Catatan(
                        id = idBerikutnya++,
                        mataKuliah = "Jaringan Komputer",
                        judul = "Arsitektur Protocol TCP/IP",
                        dosen = "Ahmad Rifai, M.Sc.",
                        isi = "Penjelasan 4 Layer TCP/IP, pembagian IP Subnetting, routing protocol, serta mekanisme handshaking 3-arah."
                    )
                )
            )
        }
        _catatan.value = data.toList()
    }

    /**
     * Menambahkan catatan materi baru dengan 4 kolom data.
     */
    suspend fun tambah(mataKuliah: String, judul: String, dosen: String, isi: String) {
        delay(200)
        data.add(
            Catatan(
                id = idBerikutnya++,
                mataKuliah = mataKuliah,
                judul = judul,
                dosen = dosen,
                isi = isi
            )
        )
        _catatan.value = data.toList()
    }

    /**
     * Menghapus catatan berdasarkan ID.
     */
    suspend fun hapus(id: Int) {
        delay(150)
        data.removeAll { it.id == id }
        _catatan.value = data.toList()
    }
}
