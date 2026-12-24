package com.example.myfirebase.modeldata

/**
 * Model data utama untuk merepresentasikannya entitas Siswa.
 */
data class Siswa(
    val id: Long = 0,
    val nama: String = "",
    val alamat: String = "",
    val telpon: String = ""
)

/**
 * Model data detail siswa yang digunakan pada form entri dan edit.
 */
data class DetailSiswa(
    val id: Long = 0,
    val nama: String = "",
    val alamat: String = "",
    val telpon: String = ""
)

/**
 * Konversi dari DetailSiswa ke Siswa.
 */
fun DetailSiswa.toDataSiswa(): Siswa = Siswa(id, nama, alamat, telpon)

/**
 * Konversi dari Siswa ke DetailSiswa.
 */
fun Siswa.toDetailSiswa(): DetailSiswa = DetailSiswa(id, nama, alamat, telpon)

/**
 * State UI untuk penanganan input formulir siswa.
 */
data class UIStateSiswa(
    val detailSiswa: DetailSiswa = DetailSiswa(),
    val isEntryValid: Boolean = false
)

/**
 * Konversi Siswa ke UIStateSiswa.
 */
fun Siswa.toUiStateSiswa(isEntryValid: Boolean = false): UIStateSiswa = UIStateSiswa(
    detailSiswa = this.toDetailSiswa(),
    isEntryValid = isEntryValid
)
