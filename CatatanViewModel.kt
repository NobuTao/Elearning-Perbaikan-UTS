package com.example.elearning.ui.theme

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.elearning.data.CatatanRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

/**
 * CatatanViewModel mengelola state UI dan logika bisnis untuk E-Learning dengan 4 kolom data.
 */
class CatatanViewModel : ViewModel() {
    private val repository = CatatanRepository()

    private val _uiState = MutableStateFlow(CatatanUiState())
    val uiState: StateFlow<CatatanUiState> = _uiState.asStateFlow()

    init {
        viewModelScope.launch {
            repository.muatAwal()
            repository.catatan.collect { daftar ->
                _uiState.update {
                    it.copy(daftar = daftar, sedangMemuat = false)
                }
            }
        }
    }

    fun onEvent(event: CatatanEvent) {
        when (event) {
            is CatatanEvent.MataKuliahBerubah ->
                _uiState.update { it.copy(mataKuliahInput = event.nilai, pesan = null) }
            is CatatanEvent.JudulBerubah ->
                _uiState.update { it.copy(judulInput = event.nilai, pesan = null) }
            is CatatanEvent.DosenBerubah ->
                _uiState.update { it.copy(dosenInput = event.nilai, pesan = null) }
            is CatatanEvent.IsiBerubah ->
                _uiState.update { it.copy(isiInput = event.nilai, pesan = null) }
            CatatanEvent.Simpan -> simpan()
            is CatatanEvent.Hapus -> hapus(event.id)
        }
    }

    private fun simpan() {
        val sekarang = _uiState.value
        if (sekarang.mataKuliahInput.isBlank()) {
            _uiState.update { it.copy(pesan = "Mata Kuliah tidak boleh kosong.") }
            return
        }
        if (sekarang.judulInput.isBlank()) {
            _uiState.update { it.copy(pesan = "Judul Materi tidak boleh kosong.") }
            return
        }

        val mataKuliah = sekarang.mataKuliahInput.trim()
        val judul = sekarang.judulInput.trim()
        val dosen = sekarang.dosenInput.trim()
        val isi = sekarang.isiInput.trim()

        viewModelScope.launch {
            repository.tambah(mataKuliah, judul, dosen, isi)
            _uiState.update {
                it.copy(
                    mataKuliahInput = "",
                    judulInput = "",
                    dosenInput = "",
                    isiInput = "",
                    pesan = "Catatan berhasil disimpan."
                )
            }
        }
    }

    private fun hapus(id: Int) {
        viewModelScope.launch {
            repository.hapus(id)
        }
    }
}
