# QuestFirebase - Aplikasi Manajemen Data Siswa (Android Firebase Firestore)

Aplikasi Android native berbasis **Jetpack Compose** dan **Firebase Firestore** untuk pengelolaan data siswa secara real-time. Aplikasi ini dibangun dengan prinsip arsitektur modern Android (Clean Architecture, MVVM, Dependency Injection Container, serta Material 3).

---

## 🚀 Fitur Utama
1. **Daftar Siswa (Home Screen)**: Menampilkan seluruh data siswa yang tersimpan di Cloud Firestore secara responsif.
2. **Entri Data Siswa (Entry Screen)**: Formulir penambahan data siswa baru lengkap dengan validasi input.
3. **Detail Siswa (Detail Screen)**: Menampilkan rincian data siswa (Nama, Alamat, Nomor Telepon).
4. **Edit Siswa (Edit Screen)**: Memperbarui informasi data siswa yang sudah ada.
5. **Hapus Data (Delete Feature)**: Menghapus data siswa dari Cloud Firestore dengan dialog konfirmasi keamanan.

---

## 🛠️ Teknologi & Pustaka
- **Bahasa**: Kotlin
- **UI Framework**: Jetpack Compose (Material 3)
- **Database Backend**: Google Firebase Firestore
- **Arsitektur**: MVVM (Model-View-ViewModel) + Repository Pattern
- **Navigasi**: Jetpack Navigation Compose
- **Asinkronus**: Kotlin Coroutines & Flow

---

## 📌 Cara Menginstal & Menjalankan Proyek
1. Clone repositori ini:
   ```bash
   git clone https://github.com/RafiiArifNugroho/QuestFirebase_0007.git
   ```
2. Buka proyek di **Android Studio**.
3. Pastikan berkas `google-services.json` sudah berada di direktori modul `/app`.
4. Jalankan aplikasi pada Emulator atau Perangkat fisik Android (Min SDK 24+).
