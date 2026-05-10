package com.example.task_5_mobile.data.api

import com.example.task_5_mobile.data.model.LoginRequest
import com.example.task_5_mobile.data.model.LoginResponse
import com.example.task_5_mobile.data.model.PasienResponse
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.Header
import retrofit2.http.POST

interface ApiService {
    @POST("login")
    suspend fun login(
        @Body request: LoginRequest
    ): Response<LoginResponse>

    @GET("pasien")
    suspend fun getPasien(
        @Header("Authorization") authorization: String
    ): Response<PasienResponse>
}
