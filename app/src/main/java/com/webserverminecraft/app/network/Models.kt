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
    @SerializedName("contentHTML")
    val contentHTML: String? = null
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