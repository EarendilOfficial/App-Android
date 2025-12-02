package com.webserverminecraft.app.network

import com.google.gson.JsonObject
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST

data class LoginRequest(
    val username: String,
    val password: String
)

data class LoginResponse(
    val succesful: Boolean,
    val reason: String?
)

interface ApiService {

    @POST("login")
    suspend fun login(
        @Body body: LoginRequest
    ): Response<LoginResponse>

    // 👇 Estas dos son las que usa tu DashboardActivity
    @GET("api/get_content_latest")
    suspend fun getLatestAnnouncements(): Response<JsonObject>

    @GET("api/get_minecraft_data")
    suspend fun getMinecraftData(): Response<JsonObject>
}
