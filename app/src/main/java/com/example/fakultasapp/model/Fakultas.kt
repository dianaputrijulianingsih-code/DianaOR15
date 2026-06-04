package com.example.fakultasapp.model

data class Fakultas(
    val id: Int,
    val nama: String,
    val deskripsi: String,
    val jumlahProdi: Int,
    val namaProdi: List<String>,
    val gambarResId: Int
)