package com.webserverminecraft.app.network

import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST

interface ApiService {

    // ---- LOGIN ----
    @POST("login")
    suspend fun login(
        @Body request: LoginRequest
    ): Response<LoginResponse>

    // ---- DASHBOARD: Anuncios ----
    @GET("api/get_content_latest")
    suspend fun getLatestAnnouncements(): Response<LatestAnnouncementsResponse>

    // ---- DASHBOARD: Eventos activos ----
    @GET("api/get_active_events")
    suspend fun getActiveEvents(): Response<ActiveEventsResponse>

    // ---- REPORTES: lista de jugadores ----
    @GET("api/get_player_names")
    suspend fun getPlayerNames(): Response<PlayerNamesResponse>

    // ---- REPORTES: enviar reporte ----
    @POST("api/sendReport")
    suspend fun sendReport(
        @Body request: SendReportRequest
    ): Response<ReportResponse>

}
