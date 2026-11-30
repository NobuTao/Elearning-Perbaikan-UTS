package com.example.elearning.ui.theme

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.elearning.data.Catatan

/**
 * CatatanScreen adalah Composable utama untuk layar Portal E-Learning.
 */
@Composable
fun CatatanScreen(viewModel: CatatanViewModel = viewModel()) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()
    CatatanContent(state = state, onEvent = viewModel::onEvent)
}

/**
 * CatatanContent menampilkan UI Portal E-Learning sederhana dengan tema hijau dan 4 kolom data.
 */
@Composable
fun CatatanContent(
    state: CatatanUiState,
    onEvent: (CatatanEvent) -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // --- HEADER BANNER ---
        HeaderBanner()

        // --- FORM INPUT 4 KOLOM ---
        FormInputEmpatKolom(state = state, onEvent = onEvent)

        // --- PESAN STATUS / ERROR ---
        state.pesan?.let { pesan ->
            val gagal = pesan.contains("kosong", ignoreCase = true) || pesan.contains("gagal", ignoreCase = true)
            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(8.dp),
                color = if (gagal) MaterialTheme.colorScheme.errorContainer else MaterialTheme.colorScheme.secondaryContainer
            ) {
                Text(
                    text = pesan,
                    color = if (gagal) MaterialTheme.colorScheme.onErrorContainer else MaterialTheme.colorScheme.onSecondaryContainer,
                    fontWeight = FontWeight.Medium,
                    modifier = Modifier.padding(12.dp)
                )
            }
        }

        // --- DAFTAR CATATAN ---
        Text(
            text = "Daftar Catatan Pembelajaran",
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.onBackground
        )

        DaftarCatatan(state = state, onEvent = onEvent)
    }
}

/**
 * Banner Header sederhana bertema E-Learning Hijau.
 */
@Composable
private fun HeaderBanner() {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.primaryContainer
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Text(
                text = "Portal E-Learning",
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onPrimaryContainer
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = "Kelola catatan materi kuliah, pengajar, dan ringkasan pembelajaran.",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.8f)
            )
        }
    }
}

/**
 * Form Input 4 Kolom: Mata Kuliah, Judul Materi, Dosen, dan Isi Catatan.
 */
@Composable
private fun FormInputEmpatKolom(
    state: CatatanUiState,
    onEvent: (CatatanEvent) -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text(
                text = "Tambah Catatan Baru",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary
            )

            // Kolom 1: Mata Kuliah
            OutlinedTextField(
                value = state.mataKuliahInput,
                onValueChange = { onEvent(CatatanEvent.MataKuliahBerubah(it)) },
                label = { Text("Mata Kuliah / Topik") },
                placeholder = { Text("Contoh: Pemrograman Mobile") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )

            // Kolom 2: Judul Materi
            OutlinedTextField(
                value = state.judulInput,
                onValueChange = { onEvent(CatatanEvent.JudulBerubah(it)) },
                label = { Text("Judul Materi / Modul") },
                placeholder = { Text("Contoh: Jetpack Compose Basics") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )

            // Kolom 3: Dosen / Pengajar
            OutlinedTextField(
                value = state.dosenInput,
                onValueChange = { onEvent(CatatanEvent.DosenBerubah(it)) },
                label = { Text("Dosen / Pengajar") },
                placeholder = { Text("Contoh: Dr. Eng. Dian Pratama, M.T.") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )

            // Kolom 4: Isi Catatan / Ringkasan
            OutlinedTextField(
                value = state.isiInput,
                onValueChange = { onEvent(CatatanEvent.IsiBerubah(it)) },
                label = { Text("Isi Catatan / Ringkasan") },
                placeholder = { Text("Contoh: Penjelasan rinci materi...") },
                modifier = Modifier.fillMaxWidth(),
                minLines = 3
            )

            // Tombol Simpan
            Button(
                onClick = { onEvent(CatatanEvent.Simpan) },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(48.dp),
                shape = RoundedCornerShape(8.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = MaterialTheme.colorScheme.primary
                )
            ) {
                Text(
                    text = "Simpan Catatan",
                    fontWeight = FontWeight.Bold,
                    fontSize = 15.sp
                )
            }
        }
    }
}

/**
 * Menampilkan daftar item catatan E-Learning.
 */
@Composable
private fun DaftarCatatan(
    state: CatatanUiState,
    onEvent: (CatatanEvent) -> Unit
) {
    when {
        state.sedangMemuat -> {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(32.dp),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator(color = MaterialTheme.colorScheme.primary)
            }
        }

        state.daftar.isEmpty() -> {
            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(8.dp),
                color = MaterialTheme.colorScheme.surfaceVariant
            ) {
                Text(
                    text = "Belum ada catatan E-Learning.",
                    modifier = Modifier.padding(16.dp),
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }

        else -> {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                state.daftar.forEach { catatan ->
                    ItemCatatanElearning(catatan = catatan, onEvent = onEvent)
                }
            }
        }
    }
}

/**
 * Item catatan individual dengan 4 kolom visual tanpa emoji.
 */
@Composable
private fun ItemCatatanElearning(
    catatan: Catatan,
    onEvent: (CatatanEvent) -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(8.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
    ) {
        Column(
            modifier = Modifier.padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            // Row Atas: Kolom 1 (Mata Kuliah Badge) & Tombol Hapus
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Kolom 1: Badge Mata Kuliah
                Surface(
                    shape = RoundedCornerShape(16.dp),
                    color = MaterialTheme.colorScheme.secondaryContainer
                ) {
                    Text(
                        text = catatan.mataKuliah,
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSecondaryContainer,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                    )
                }

                // Tombol Hapus
                TextButton(
                    onClick = { onEvent(CatatanEvent.Hapus(catatan.id)) },
                    colors = ButtonDefaults.textButtonColors(
                        contentColor = MaterialTheme.colorScheme.error
                    )
                ) {
                    Text("Hapus", fontWeight = FontWeight.SemiBold)
                }
            }

            // Kolom 2: Judul Materi
            Text(
                text = catatan.judul,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSurface
            )

            // Kolom 3: Dosen / Pengajar
            if (catatan.dosen.isNotBlank()) {
                Text(
                    text = "Dosen: ${catatan.dosen}",
                    style = MaterialTheme.typography.bodySmall,
                    fontWeight = FontWeight.Medium,
                    color = MaterialTheme.colorScheme.tertiary
                )
            }

            // Kolom 4: Isi Catatan / Ringkasan
            if (catatan.isi.isNotBlank()) {
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(6.dp),
                    color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f)
                ) {
                    Text(
                        text = catatan.isi,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.padding(10.dp)
                    )
                }
            }
        }
    }
}

/**
 * Preview UI State Normal.
 */
@Preview(showBackground = true, name = "Normal State Preview")
@Composable
private fun CatatanContentPreview() {
    ElearningTheme {
        CatatanContent(
            state = CatatanUiState(
                sedangMemuat = false,
                daftar = listOf(
                    Catatan(
                        id = 1,
                        mataKuliah = "Pemrograman Mobile",
                        judul = "Jetpack Compose & State Flow",
                        dosen = "Dr. Eng. Dian Pratama, M.T.",
                        isi = "Mempelajari Recomposition, State Management dengan ViewModel, dan Architecture Components."
                    ),
                    Catatan(
                        id = 2,
                        mataKuliah = "Basis Data Lanjut",
                        judul = "Normalisasi Database",
                        dosen = "Prof. Budi Santoso, Ph.D.",
                        isi = "Normalisasi 1NF hingga 3NF dan ACID properties."
                    )
                )
            ),
            onEvent = {}
        )
    }
}

/**
 * Preview UI Loading State.
 */
@Preview(showBackground = true, name = "Loading State Preview")
@Composable
private fun CatatanLoadingPreview() {
    ElearningTheme {
        CatatanContent(
            state = CatatanUiState(
                sedangMemuat = true,
                daftar = emptyList()
            ),
            onEvent = {}
        )
    }
}

/**
 * Preview UI Error / Validation State.
 */
@Preview(showBackground = true, name = "Error State Preview")
@Composable
private fun CatatanErrorPreview() {
    ElearningTheme {
        CatatanContent(
            state = CatatanUiState(
                sedangMemuat = false,
                daftar = emptyList(),
                pesan = "Mata Kuliah tidak boleh kosong!"
            ),
            onEvent = {}
        )
    }
}
