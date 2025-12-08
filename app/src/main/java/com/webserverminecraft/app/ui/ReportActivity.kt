package com.webserverminecraft.app.ui

import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.webserverminecraft.app.R
import com.webserverminecraft.app.network.Api
import com.webserverminecraft.app.network.SendReportRequest
import kotlinx.coroutines.launch

class ReportActivity : AppCompatActivity() {

    private lateinit var etSearchPlayer: EditText
    private lateinit var lvPlayers: ListView
    private lateinit var rgReasons: RadioGroup
    private lateinit var etDetails: EditText
    private lateinit var btnSendReport: Button

    private val allPlayers = mutableListOf<String>()
    private val filteredPlayers = mutableListOf<String>()
    private lateinit var adapter: ArrayAdapter<String>

    private var selectedPlayer: String? = null
    private var selectedReason: Int? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_report)

        etSearchPlayer = findViewById(R.id.etSearchPlayer)
        lvPlayers = findViewById(R.id.lvPlayers)
        rgReasons = findViewById(R.id.rgReasons)
        etDetails = findViewById(R.id.etDetails)
        btnSendReport = findViewById(R.id.btnSendReport)

        // Adaptador para la lista de jugadores
        adapter = ArrayAdapter(
            this,
            android.R.layout.simple_list_item_activated_1,
            filteredPlayers
        )
        lvPlayers.adapter = adapter
        lvPlayers.choiceMode = ListView.CHOICE_MODE_SINGLE

        // Click en jugador
        lvPlayers.setOnItemClickListener { _, _, position, _ ->
            selectedPlayer = filteredPlayers[position]
            Toast.makeText(this, "Jugador seleccionado: $selectedPlayer", Toast.LENGTH_SHORT).show()
        }

        // Radio buttons de motivo
        rgReasons.setOnCheckedChangeListener { _, checkedId ->
            selectedReason = when (checkedId) {
                R.id.rbReason1 -> 1
                R.id.rbReason2 -> 2
                R.id.rbReason3 -> 3
                R.id.rbReason4 -> 4
                R.id.rbReason5 -> 5
                else -> null
            }
        }

        // Filtro por nombre
        etSearchPlayer.addTextChangedListener(object : TextWatcher {
            override fun afterTextChanged(s: Editable?) {
                filterPlayers(s?.toString().orEmpty())
            }
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
        })

        // Enviar reporte
        btnSendReport.setOnClickListener {
            sendReport()
        }

        // Cargar jugadores desde el backend
        loadPlayers()
    }

    private fun loadPlayers() {
        lifecycleScope.launch {
            try {
                val res = Api.service.getPlayerNames()
                if (res.isSuccessful) {
                    val body = res.body()
                    val players = body?.playersData.orEmpty()

                    if (players.isNotEmpty()) {
                        allPlayers.clear()
                        allPlayers.addAll(players)
                        filterPlayers(etSearchPlayer.text.toString())
                    } else {
                        Toast.makeText(
                            this@ReportActivity,
                            "No hay jugadores para mostrar.",
                            Toast.LENGTH_LONG
                        ).show()
                    }
                } else {
                    Toast.makeText(
                        this@ReportActivity,
                        "Error al obtener jugadores: ${res.code()}",
                        Toast.LENGTH_LONG
                    ).show()
                }
            } catch (e: Exception) {
                e.printStackTrace()
                Toast.makeText(
                    this@ReportActivity,
                    "Error de conexión al cargar jugadores",
                    Toast.LENGTH_LONG
                ).show()
            }
        }
    }

    private fun filterPlayers(query: String) {
        val q = query.lowercase()
        filteredPlayers.clear()
        filteredPlayers.addAll(
            if (q.isEmpty()) allPlayers
            else allPlayers.filter { it.lowercase().contains(q) }
        )
        adapter.notifyDataSetChanged()
    }

    private fun sendReport() {
        val player = selectedPlayer
        val reason = selectedReason

        if (player.isNullOrBlank()) {
            Toast.makeText(this, "Selecciona un jugador", Toast.LENGTH_SHORT).show()
            return
        }
        if (reason == null) {
            Toast.makeText(this, "Selecciona un motivo", Toast.LENGTH_SHORT).show()
            return
        }

        val detailsText = etDetails.text.toString().trim()
        val request = SendReportRequest(
            selectedPlayer = player,
            reason = reason,
            details = if (detailsText.isEmpty()) null else detailsText
        )

        lifecycleScope.launch {
            try {
                // AQUÍ ya mandamos el reporte al backend
                val res = Api.service.sendReport(request)

                if (res.isSuccessful) {
                    val body = res.body()
                    if (body?.success == true) {
                        Toast.makeText(
                            this@ReportActivity,
                            body.message.ifBlank { "Reporte enviado correctamente" },
                            Toast.LENGTH_LONG
                        ).show()
                        finish()  // cerramos la activity de reportes
                    } else {
                        Toast.makeText(
                            this@ReportActivity,
                            body?.message ?: "No se pudo enviar el reporte",
                            Toast.LENGTH_LONG
                        ).show()
                    }
                } else {
                    Toast.makeText(
                        this@ReportActivity,
                        "Error al enviar reporte: ${res.code()}",
                        Toast.LENGTH_LONG
                    ).show()
                }
            } catch (e: Exception) {
                e.printStackTrace()
                Toast.makeText(
                    this@ReportActivity,
                    "Error de conexión al enviar reporte",
                    Toast.LENGTH_LONG
                ).show()
            }
        }
    }

}
