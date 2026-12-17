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

class EntryViewModel(private val repositorySiswa: RepositorySiswa) : ViewModel() {
    var uiStateSiswa by mutableStateOf(UIStateSiswa())
        private set

    /* Fungsi untuk memvalidasi input */
    private fun validasiInput(uiState: DetailSiswa = uiStateSiswa.detailSiswa): Boolean {
        return with(uiState) {
            nama.isNotBlank() && alamat.isNotBlank() && telpon.isNotBlank()
        }
    }

    fun updateUiState(detailSiswa: DetailSiswa) {
        uiStateSiswa =
            UIStateSiswa(detailSiswa = detailSiswa, isEntryValid = validasiInput(detailSiswa))
    }

    /* Fungsi untuk menyimpan data yang di-entry.
       Mengembalikan true kalau berhasil; error dari Firestore ditangkap supaya aplikasi tidak crash */
    private var sedangMenyimpan = false

    suspend fun addSiswa(): Boolean {
        // Cegah data tersimpan dobel kalau tombol Submit ditekan berkali-kali
        if (sedangMenyimpan || !validasiInput()) return false
        sedangMenyimpan = true
        uiStateSiswa = uiStateSiswa.copy(isEntryValid = false) // tombol Submit dinonaktifkan
        return try {
            repositorySiswa.postDataSiswa(uiStateSiswa.detailSiswa.toDataSiswa())
            true
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            uiStateSiswa = uiStateSiswa.copy(isEntryValid = true) // aktifkan lagi supaya bisa dicoba ulang
            false
        } finally {
            sedangMenyimpan = false
        }
    }
}
