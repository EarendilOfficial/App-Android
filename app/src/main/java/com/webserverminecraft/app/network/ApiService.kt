package com.webserverminecraft.app.network

import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST

interface ApiService {

    // -------- LOGIN --------
    @POST("login")
    suspend fun login(
        @Body request: LoginRequest
    ): Response<LoginResponse>

    // -------- DASHBOARD: Últimos anuncios --------
    @GET("api/get_content_latest")
    suspend fun getLatestAnnouncements(): Response<LatestAnnouncementsResponse>

    // -------- DASHBOARD: Eventos activos --------
    @GET("api/get_active_events")
    suspend fun getActiveEvents(): Response<ActiveEventsResponse>

    // -------- REPORTES: nombres de jugadores --------
    @GET("api/get_player_names")
    suspend fun getPlayerNames(): Response<PlayerNamesResponse>

    // -------- REPORTES: enviar reporte --------
    @POST("api/sendReport")
    suspend fun sendReport(
        @Body request: SendReportRequest
    ): Response<ReportResponse>

    // ================== A PARTIR DE AQUÍ
    // ==== SON ENDPOINTS PARA EL FUTURO
    // ==== (no pasa nada si el backend aún no existe)
    // ==================

    // -------- CLANES --------
    @GET("api/clans")
    suspend fun getClans(): Response<ClansApiResponse>

    @POST("api/clans/update")
    suspend fun updateClan(
        @Body request: ClanUpdateRequest
    ): Response<GenericApiResponse>

    // -------- NOTICIAS (lista separada) --------
    @GET("api/news")
    suspend fun getNews(): Response<NewsApiResponse>

    // -------- PERFIL DE USUARIO --------
    @GET("api/user/profile")
    suspend fun getUserProfile(): Response<UserProfileApiResponse>

    @POST("api/user/update")
    suspend fun updateUser(
        @Body request: UserUpdateRequest
    ): Response<GenericApiResponse>
}
