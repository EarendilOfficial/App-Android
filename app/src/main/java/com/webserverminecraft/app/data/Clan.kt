package com.webserverminecraft.app.data

import java.io.Serializable

data class Clan(
    val id: String = "",                       // opcional, por si no lo mandas
    var name: String,
    var leader: String,
    val members: MutableList<String> = mutableListOf(),
    var trophies: Int = 0                      // opcional, por si no lo mandas
) : Serializable
