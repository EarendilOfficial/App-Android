package com.webserverminecraft.app.data

object MockData {

    val clans = listOf(
        Clan(
            id = "1",
            name = "DragonSlayers",
            leader = "sergio",
            members = mutableListOf("sergio", "daniel", "maria"),
            trophies = 1200
        ),
        Clan(
            id = "2",
            name = "ShadowKnights",
            leader = "khalid",
            members = mutableListOf("khalid", "pedro", "luis"),
            trophies = 980
        ),
        Clan(
            id = "3",
            name = "BedrockWarriors",
            leader = "maria",
            members = mutableListOf("maria", "ale", "rocio"),
            trophies = 750
        )
    )
}
