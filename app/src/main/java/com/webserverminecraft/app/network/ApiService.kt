package com.webserverminecraft.app.network

import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Query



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

    // -------- CLANES --------
    @GET("api/clans")
    suspend fun getClans(
        @Query("q") query: String? = null
    ): Response<ClansApiResponse>

    @POST("api/clans/update")
    suspend fun updateClan(
        @Body request: ClanUpdateRequest
    ): Response<GenericApiResponse>

    // -------- NOTICIAS --------
    @GET("api/news")
    suspend fun getNews(): Response<NewsApiResponse>

    // -------- PERFIL USUARIO --------
    @GET("api/user/me")
    suspend fun getUserProfile(): Response<UserProfileApiResponse>

    @POST("api/user/update")
    suspend fun updateUserProfile(
        @Body request: UserUpdateRequest
    ): Response<GenericApiResponse>

    // CLANES
    @GET("api/get_clans")
    suspend fun getClans(): Response<GetClansResponse>

    @POST("api/update_clan")
    suspend fun updateClan(
        @Body body: UpdateClanRequest
    ): Response<UpdateClanResponse>

    @POST("logout")
    suspend fun logout(): retrofit2.Response<com.webserverminecraft.app.network.SimpleResponse>


}
