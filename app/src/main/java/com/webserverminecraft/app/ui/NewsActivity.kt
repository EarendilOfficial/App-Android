package com.webserverminecraft.app.ui

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import com.webserverminecraft.app.R
import com.webserverminecraft.app.data.Clan

class NewsActivity  : AppCompatActivity() {

    private var clan: Clan? = null
    private var currentUser: String? = null

    private lateinit var txtClanNameDetail: TextView
    private lateinit var txtClanLeaderDetail: TextView
    private lateinit var lvClanMembers: ListView
    private lateinit var etNewClanName: EditText
    private lateinit var btnRenameClan: Button
    private lateinit var btnRemoveMember: Button

    private lateinit var membersAdapter: ArrayAdapter<String>
    private var selectedMember: String? = null

    @Suppress("DEPRECATION")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_clan_detail)

        // Recuperar datos del intent
        clan = intent.getSerializableExtra("clan") as? Clan
        currentUser = intent.getStringExtra("currentUser")

        // ... (el resto de tu código igual que ya lo tienes)
    }
}
