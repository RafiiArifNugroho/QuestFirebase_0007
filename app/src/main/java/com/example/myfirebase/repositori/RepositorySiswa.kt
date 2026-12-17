package com.example.myfirebase.repositori

import com.example.myfirebase.modeldata.Siswa
import com.google.firebase.firestore.DocumentSnapshot
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.tasks.await

interface RepositorySiswa {
    suspend fun getDataSiswa(): List<Siswa>
    suspend fun postDataSiswa(siswa: Siswa)
    suspend fun getSatuSiswa(id: Long): Siswa?
    suspend fun editSatuSiswa(id: Long, siswa: Siswa)
    suspend fun hapusSatuSiswa(id: Long)
}
class FirebaseRepositorySiswa : RepositorySiswa {
    private val db = FirebaseFirestore.getInstance()
    private val collection = db.collection("siswa")

    /* Mengubah dokumen Firestore menjadi Siswa.
       - Kalau field "id" tidak ada (misalnya data dibuat manual lewat Firebase Console),
         dipakai hashCode dari id dokumen, sama seperti cara postDataSiswa membuat id,
         supaya id tiap siswa tetap unik (LazyColumn akan crash kalau ada key yang sama).
       - Nilai dibaca dengan toString() supaya tidak error kalau tipenya berbeda
         (misalnya telpon disimpan sebagai angka). */
    private fun DocumentSnapshot.toSiswa(): Siswa = Siswa(
        id = (get("id") as? Number)?.toLong() ?: id.hashCode().toLong(),
        nama = get("nama")?.toString() ?: "",
        alamat = get("alamat")?.toString() ?: "",
        telpon = get("telpon")?.toString() ?: ""
    )

    override suspend fun getDataSiswa(): List<Siswa> {
        return try {
            collection.get().await().documents.map { doc ->
                doc.toSiswa()
            }
        } catch (e: Exception) {
            emptyList()
        }
    }

    override suspend fun postDataSiswa(siswa: Siswa) {
        val docRef = if (siswa.id == 0L) collection.document() else collection.document(siswa.id.toString())
        val data = hashMapOf(
            "id" to (siswa.id.takeIf { it != 0L } ?: docRef.id.hashCode()),
            "nama" to siswa.nama,
            "alamat" to siswa.alamat,
            "telpon" to siswa.telpon
        )
        docRef.set(data).await()
    }

    /* Dokumen dicari berdasarkan field "id", karena id dokumen Firestore
       (dibuat otomatis) berbeda dengan nilai field "id" yang disimpan.
       Kalau tidak ketemu, dicari dokumen yang id-nya berasal dari hashCode id dokumen. */
    private suspend fun cariDokumen(id: Long): DocumentSnapshot? {
        collection.whereEqualTo("id", id).get().await().documents.firstOrNull()?.let { return it }
        return collection.get().await().documents.firstOrNull { it.toSiswa().id == id }
    }

    override suspend fun getSatuSiswa(id: Long): Siswa? {
        return cariDokumen(id)?.toSiswa()
    }

    override suspend fun editSatuSiswa(id: Long, siswa: Siswa) {
        val doc = cariDokumen(id) ?: throw NoSuchElementException("Data siswa tidak ditemukan")
        val data = hashMapOf(
            "id" to id,
            "nama" to siswa.nama,
            "alamat" to siswa.alamat,
            "telpon" to siswa.telpon
        )
        doc.reference.set(data).await()
    }

    override suspend fun hapusSatuSiswa(id: Long) {
        val doc = cariDokumen(id) ?: throw NoSuchElementException("Data siswa tidak ditemukan")
        doc.reference.delete().await()
    }
}
