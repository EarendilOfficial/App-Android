package com.webserverminecraft.app.ui

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import com.webserverminecraft.app.R
import com.webserverminecraft.app.data.Clan

class ClanDetailActivity : AppCompatActivity() {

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

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_clan_detail)

        // Recuperar datos del intent
        clan = intent.getSerializableExtra("clan") as? Clan
        currentUser = intent.getStringExtra("currentUser")

        // Vincular vistas
        txtClanNameDetail = findViewById(R.id.txtClanNameDetail)
        txtClanLeaderDetail = findViewById(R.id.txtClanLeaderDetail)
        lvClanMembers = findViewById(R.id.lvClanMembers)
        etNewClanName = findViewById(R.id.etNewClanName)
        btnRenameClan = findViewById(R.id.btnRenameClan)
        btnRemoveMember = findViewById(R.id.btnRemoveMember)

        val c = clan ?: run {
            Toast.makeText(this, "Clan no encontrado", Toast.LENGTH_SHORT).show()
            finish()
            return
        }

        // Pintar datos
        txtClanNameDetail.text = c.name
        txtClanLeaderDetail.text = "Líder: ${c.leader}"

        membersAdapter = ArrayAdapter(
            this,
            android.R.layout.simple_list_item_activated_1,
            c.members
        )
        lvClanMembers.adapter = membersAdapter
        lvClanMembers.choiceMode = ListView.CHOICE_MODE_SINGLE

        lvClanMembers.setOnItemClickListener { _, _, position, _ ->
            selectedMember = c.members[position]
        }

        // Solo líder puede editar
        val isLeader = (currentUser == c.leader)
        btnRenameClan.isEnabled = isLeader
        btnRemoveMember.isEnabled = isLeader

        btnRenameClan.setOnClickListener {
            if (!isLeader) {
                Toast.makeText(this, "Solo el líder puede renombrar el clan", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val newName = etNewClanName.text.toString().trim()
            if (newName.isEmpty()) {
                Toast.makeText(this, "Escribe un nuevo nombre", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            c.name = newName
            txtClanNameDetail.text = c.name
            Toast.makeText(this, "Nombre cambiado (solo local, sin BD)", Toast.LENGTH_SHORT).show()
        }

        btnRemoveMember.setOnClickListener {
            if (!isLeader) {
                Toast.makeText(this, "Solo el líder puede eliminar miembros", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val member = selectedMember
            if (member == null) {
                Toast.makeText(this, "Selecciona un miembro", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            if (member == c.leader) {
                Toast.makeText(this, "No puedes eliminar al líder", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            c.members.remove(member)
            membersAdapter.notifyDataSetChanged()
            selectedMember = null
            Toast.makeText(this, "Miembro eliminado (solo local, sin BD)", Toast.LENGTH_SHORT).show()
        }
    }
}
