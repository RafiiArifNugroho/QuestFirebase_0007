package com.example.myfirebase.repositori

import android.app.Application

/**
 * Kontainer penyedia dependensi aplikasi.
 */
interface ContainerApp {
    val repositorySiswa: RepositorySiswa
}

/**
 * Implementasi default dari ContainerApp untuk menyediakan instance FirebaseRepositorySiswa.
 */
class DefaultContainerApp : ContainerApp {
    override val repositorySiswa: RepositorySiswa by lazy {
        FirebaseRepositorySiswa()
    }
}

/**
 * Class Application utama untuk inisialisasi kontainer dependensi saat aplikasi dibuka.
 */
class AplikasiDataSiswa : Application() {
    lateinit var container: ContainerApp

    override fun onCreate() {
        super.onCreate()
        this.container = DefaultContainerApp()
    }
}
