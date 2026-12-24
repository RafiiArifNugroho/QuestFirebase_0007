package com.example.myfirebase.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.example.myfirebase.modeldata.DetailSiswa
import com.example.myfirebase.modeldata.UIStateSiswa
import com.example.myfirebase.modeldata.toDataSiswa
import com.example.myfirebase.repositori.RepositorySiswa
import kotlinx.coroutines.CancellationException

/**
 * ViewModel untuk mengelola formulir entri dan penambahan data siswa baru.
 */
class EntryViewModel(private val repositorySiswa: RepositorySiswa) : ViewModel() {
    var uiStateSiswa by mutableStateOf(UIStateSiswa())
        private set

    /**
     * Memvalidasi input formulir siswa.
     */
    private fun validasiInput(uiState: DetailSiswa = uiStateSiswa.detailSiswa): Boolean {
        return with(uiState) {
            nama.isNotBlank() && alamat.isNotBlank() && telpon.isNotBlank()
        }
    }

    /**
     * Memperbarui state UI saat pengguna mengisi formulir.
     */
    fun updateUiState(detailSiswa: DetailSiswa) {
        uiStateSiswa =
            UIStateSiswa(detailSiswa = detailSiswa, isEntryValid = validasiInput(detailSiswa))
    }

    private var sedangMenyimpan = false

    /**
     * Menyimpan data siswa baru ke repositori Firestore.
     * @return true jika berhasil, false jika gagal.
     */
    suspend fun addSiswa(): Boolean {
        if (sedangMenyimpan || !validasiInput()) return false
        sedangMenyimpan = true
        uiStateSiswa = uiStateSiswa.copy(isEntryValid = false)
        return try {
            repositorySiswa.postDataSiswa(uiStateSiswa.detailSiswa.toDataSiswa())
            true
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            uiStateSiswa = uiStateSiswa.copy(isEntryValid = true)
            false
        } finally {
            sedangMenyimpan = false
        }
    }
}
