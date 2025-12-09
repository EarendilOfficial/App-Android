package com.webserverminecraft.app.network

import com.google.gson.annotations.SerializedName


// ---------- LOGIN ----------
data class LoginRequest(
    val username: String,
    val password: String
)

data class LoginResponse(
    val succesful: Boolean,
    val reason: String
)

// ---------- ANUNCIOS / BLOG ----------
data class Announcement(
    val title: String,
    val content: String,
    val date: String
)

// Post / anuncio individual del blog
data class AnnouncementPost(
    val title: String? = null,
    val subtitle: String? = null,

    // El backend a veces manda contentHTML o textContent
    @SerializedName("contentHTML")
    val contentHTML: String? = null,
    @SerializedName("textContent")
    val textContent: String? = null,

    // En otras respuestas puede venir sólo como "text"
    val text: String? = null,

    val createdAt: String? = null
)

// Respuesta de /api/get_content_latest
data class LatestAnnouncementsResponse(
    val posts: List<AnnouncementPost>? = null,
    val title: String? = null,
    //@SerializedName("contentHTML")
    //val contentHTML: String? = null
    // en la BD viene como textContent
    @SerializedName("textContent")
    val textContent: String? = null,

    // a veces como contentHTML
    @SerializedName("contentHTML")
    val contentHTML: String? = null,

    // fallback genérico
    //val text: String? = null
)

// ---------- EVENTOS ----------
data class Event(
    val rank: String? = null,
    val title: String? = null,
    val text: String? = null,
    val description: String? = null
)

data class ActiveEventsResponse(
    val events: List<Event>? = null
)

// ---------- LISTA DE JUGADORES (REPORTES) ----------
data class PlayerNamesResponse(
    val succesful: Boolean,
    val playersData: List<String>? = null
)

// ---------- ENVIAR REPORTE ----------
data class SendReportRequest(
    val selectedPlayer: String,
    val reason: Int,
    val details: String?
)

// Respuesta genérica tipo { succesful, reason }
data class SimpleResponse(
    val succesful: Boolean,
    val reason: String
)
data class PlayersResponse(
    @SerializedName("playersData")
    val playersData: List<String>? = null
)

// Respuesta específica para /api/sendReport
data class ReportResponse(
    @SerializedName("success")
    val success: Boolean,

    @SerializedName("message")
    val message: String
)


// ======================= NOTICIAS =======================

data class NewsDto(
    val id: String? = null,
    val title: String? = null,
    val summary: String? = null,
    val content: String? = null,
    val createdAt: String? = null,
    val author: String? = null
)

data class NewsApiResponse(
    val succesful: Boolean = false,
    val news: List<NewsDto>? = null,
    val reason: String? = null
)

// ======================= PERFIL USUARIO =======================

data class UserProfileDto(
    val username: String? = null,
    val mail: String? = null,
    val mcAccount: String? = null,
    val balance: Double? = null,
    val isAdmin: Boolean? = null
)

data class UserProfileApiResponse(
    val succesful: Boolean = false,
    val user: UserProfileDto? = null,
    val reason: String? = null
)

data class UserUpdateRequest(
    val mail: String? = null,
    val password: String? = null
)

// ======================= RESPUESTA GENÉRICA =======================

data class GenericApiResponse(
    val succesful: Boolean = false,
    val message: String? = null,
    val reason: String? = null
)

// ---- CLANES ----
data class ClanStats(
    val wins: Int = 0,
    val losses: Int = 0,
    val rating: Int = 0
)

data class Clan(
    val _id: String,
    val name: String,
    val leader: String,
    val members: List<String> = emptyList(),
    val stats: ClanStats? = null
)

data class GetClansResponse(
    val succesful: Boolean,
    val clans: List<Clan> = emptyList(),
    val reason: String? = null
)

// Actualizar clan
data class UpdateClanRequest(
    val clanId: String,
    val newName: String? = null,
    val removeMembers: List<String>? = null
)

data class UpdateClanResponse(
    val succesful: Boolean,
    val reason: String? = null,
    val clan: Clan? = null
)


data class ClansApiResponse(
    val success: Boolean,
    val clans: List<Clan>?
)
data class ClanUpdateRequest(
    val clanName: String,
    val newName: String? = null,
    val removeMember: String? = null
)

