package com.webserverminecraft.app.ui

import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.webserverminecraft.app.R
import com.webserverminecraft.app.network.*
import kotlinx.coroutines.launch

class ClansActivity : AppCompatActivity() {

    private lateinit var etSearchClan: EditText
    private lateinit var rvClans: RecyclerView
    private lateinit var adapter: ClanAdapter

    private val allClans = mutableListOf<ClanDto>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_clans)

        etSearchClan = findViewById(R.id.etSearchClan)
        rvClans = findViewById(R.id.rvClans)

        adapter = ClanAdapter(mutableListOf()) { clan ->
            showEditClanDialog(clan)
        }
        rvClans.layoutManager = LinearLayoutManager(this)
        rvClans.adapter = adapter

        etSearchClan.addTextChangedListener(object : TextWatcher {
            override fun afterTextChanged(s: Editable?) {
                filterClans(s?.toString().orEmpty())
            }
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
        })

        loadClans()
    }

    private fun loadClans() {
        lifecycleScope.launch {
            try {
                val res = Api.service.getClans()
                if (res.isSuccessful) {
                    val body = res.body()
                    if (body?.succesful == true && body.clans != null) {
                        allClans.clear()
                        allClans.addAll(body.clans)
                        filterClans(etSearchClan.text.toString())
                    } else {
                        Toast.makeText(
                            this@ClansActivity,
                            body?.reason ?: "No se pudieron cargar los clanes",
                            Toast.LENGTH_LONG
                        ).show()
                    }
                } else {
                    Toast.makeText(
                        this@ClansActivity,
                        "Error al cargar clanes: ${res.code()}",
                        Toast.LENGTH_LONG
                    ).show()
                }
            } catch (e: Exception) {
                e.printStackTrace()
                Toast.makeText(
                    this@ClansActivity,
                    "Error de conexión al cargar clanes",
                    Toast.LENGTH_LONG
                ).show()
            }
        }
    }

    private fun filterClans(query: String) {
        val q = query.lowercase()
        val list = if (q.isEmpty()) {
            allClans
        } else {
            allClans.filter { (it.name ?: "").lowercase().contains(q) }
        }
        adapter.updateData(list)
    }

    /** Edición simple de descripción del clan (para líderes) */
    private fun showEditClanDialog(clan: ClanDto) {
        val input = EditText(this)
        input.setText(clan.description ?: "")

        AlertDialog.Builder(this)
            .setTitle("Editar clan: ${clan.name}")
            .setMessage("Sólo líderes deberían editar esto (validar en backend).")
            .setView(input)
            .setPositiveButton("Guardar") { _, _ ->
                val newDesc = input.text.toString()
                updateClanDescription(clan, newDesc)
            }
            .setNegativeButton("Cancelar", null)
            .show()
    }

    private fun updateClanDescription(clan: ClanDto, newDesc: String) {
        val id = clan.id ?: return

        lifecycleScope.launch {
            try {
                val request = ClanUpdateRequest(
                    clanId = id,
                    description = newDesc
                )
                val res = Api.service.updateClan(request)
                if (res.isSuccessful) {
                    val body = res.body()
                    if (body?.succesful == true) {
                        Toast.makeText(
                            this@ClansActivity,
                            body.message ?: "Clan actualizado",
                            Toast.LENGTH_LONG
                        ).show()
                        loadClans()
                    } else {
                        Toast.makeText(
                            this@ClansActivity,
                            body?.reason ?: "No se pudo actualizar el clan",
                            Toast.LENGTH_LONG
                        ).show()
                    }
                } else {
                    Toast.makeText(
                        this@ClansActivity,
                        "Error al actualizar clan: ${res.code()}",
                        Toast.LENGTH_LONG
                    ).show()
                }
            } catch (e: Exception) {
                e.printStackTrace()
                Toast.makeText(
                    this@ClansActivity,
                    "Error de conexión al actualizar clan",
                    Toast.LENGTH_LONG
                ).show()
            }
        }
    }
}
