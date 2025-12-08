package com.webserverminecraft.app.network

import com.google.gson.annotations.SerializedName

// ---------------- LOGIN ----------------

data class LoginRequest(
    val username: String,
    val password: String
)

data class LoginResponse(
    val succesful: Boolean,
    val reason: String
)

// -------------- DASHBOARD: ANUNCIOS --------------

data class AnnouncementPost(
    val _id: String? = null,
    val title: String? = null,

    // texto plano del anuncio (lo que ves en Mongo como "textContent")
    @SerializedName("textContent")
    val textContent: String? = null,

    // en otros casos podrían mandar contenido HTML
    @SerializedName("contentHTML")
    val contentHTML: String? = null,

    val stylePreset: String? = null,
    val author: String? = null
)

data class LatestAnnouncementsResponse(
    val posts: List<AnnouncementPost>? = null,

    // cuando NO viene "posts", a veces viene solo { title, textContent / contentHTML }
    val title: String? = null,

    @SerializedName("textContent")
    val textContent: String? = null,

    @SerializedName("contentHTML")
    val contentHTML: String? = null
)

// -------------- DASHBOARD: EVENTOS --------------

data class ActiveEventsResponse(
    val events: List<String>? = null
)

// -------------- REPORTES: LISTA DE JUGADORES --------------

data class PlayerNamesResponse(
    val playersData: List<String> = emptyList()
)

// -------------- REPORTES: ENVIAR REPORTE --------------

data class SendReportRequest(
    val selectedPlayer: String,
    val reason: Int,
    val details: String? = null
)

data class ReportResponse(
    val success: Boolean,
    val message: String?
)

// -------------- CLANES (placeholders por ahora) --------------

data class ClanSummary(
    val id: String,
    val name: String,
    val membersCount: Int,
    val wins: Int,
    val losses: Int
)

data class ClanDetail(
    val id: String,
    val name: String,
    val description: String? = null,
    val members: List<String> = emptyList(),
    val wins: Int = 0,
    val losses: Int = 0
)

data class ClansApiResponse(
    val clans: List<ClanSummary> = emptyList()
)

data class ClanUpdateRequest(
    val clanId: String,
    val name: String? = null,
    val description: String? = null
)

// Respuesta genérica simple: éxito + mensaje
data class GenericApiResponse(
    val success: Boolean,
    val message: String?
)

// -------------- NOTICIAS (lista independiente) --------------

data class NewsItem(
    val id: String,
    val title: String,
    val summary: String,
    val content: String,
    val createdAt: String? = null
)

data class NewsApiResponse(
    val news: List<NewsItem> = emptyList()
)

// -------------- PERFIL DE USUARIO --------------

data class UserProfileApiResponse(
    val username: String,
    val mail: String?,
    val mcAccount: String?,
    val registration_date: String?
)

data class UserUpdateRequest(
    val mail: String? = null,
    val password: String? = null
)
