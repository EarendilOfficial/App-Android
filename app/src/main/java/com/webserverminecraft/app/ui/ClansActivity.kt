package com.webserverminecraft.app.ui

import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.webserverminecraft.app.R
import com.webserverminecraft.app.data.Clan

class ClansActivity : AppCompatActivity() {

    private lateinit var edtSearch: EditText
    private lateinit var recyclerClans: RecyclerView

    private val allClans = mutableListOf<Clan>()
    private val filteredClans = mutableListOf<Clan>()
    private lateinit var adapter: ClansAdapter

    private val currentUser = "sergio"   // usuario actual simulado

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_clans)

        edtSearch = findViewById(R.id.edtSearchClan)
        recyclerClans = findViewById(R.id.recyclerClans)

        recyclerClans.layoutManager = LinearLayoutManager(this)

        // 🔹 Datos de prueba (SIN Mongo, como dijiste)
        seedMockClans()

        // Inicializar lista filtrada con todos
        filteredClans.clear()
        filteredClans.addAll(allClans)

        // 🔹 Usar el adapter NUEVO (solo 2 parámetros)
        adapter = ClansAdapter(
            clans = filteredClans,
            currentUser = currentUser
        )
        recyclerClans.adapter = adapter

        // Búsqueda por nombre / miembros
        edtSearch.addTextChangedListener(object : TextWatcher {
            override fun afterTextChanged(s: Editable?) {
                filterClans(s?.toString().orEmpty())
            }

            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
        })
    }

    private fun seedMockClans() {
        allClans.clear()
        allClans.addAll(
            listOf(
                Clan(
                    name = "Los Pro",
                    leader = "sergio",
                    members = mutableListOf("sergio", "daniel", "maria")
                ),
                Clan(
                    name = "Builders",
                    leader = "daniel",
                    members = mutableListOf("daniel", "ana", "luis")
                ),
                Clan(
                    name = "RedstoneOP",
                    leader = "maria",
                    members = mutableListOf("maria", "sergio")
                )
            )
        )
    }

    private fun filterClans(query: String) {
        val q = query.lowercase()

        filteredClans.clear()
        if (q.isEmpty()) {
            filteredClans.addAll(allClans)
        } else {
            filteredClans.addAll(
                allClans.filter { clan ->
                    clan.name.lowercase().contains(q) ||
                            clan.leader.lowercase().contains(q) ||
                            clan.members.any { it.lowercase().contains(q) }
                }
            )
        }

        adapter.notifyDataSetChanged()
    }
}
