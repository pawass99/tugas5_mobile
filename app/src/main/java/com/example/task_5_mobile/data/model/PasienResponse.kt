package com.example.task_5_mobile.data.model

data class PasienResponse(
    val success: Boolean,
    val message: String,
    val data: List<Pasien>
)
