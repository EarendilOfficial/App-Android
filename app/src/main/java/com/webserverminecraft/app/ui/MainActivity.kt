package com.webserverminecraft.app.ui

import android.content.Intent
import android.os.Bundle
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.webserverminecraft.app.R

class MainActivity : AppCompatActivity() {

    private lateinit var tvWelcome: TextView
    private lateinit var tvServerInfo: TextView
    private lateinit var tvAnnouncements: TextView
    private lateinit var tvEvents: TextView
    private lateinit var tvPlayers: TextView

    // Menú superior
    private lateinit var btnReports: LinearLayout   // usa btnNews como Reportes
    private lateinit var btnClans: LinearLayout
    private lateinit var btnUser: LinearLayout

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Vistas del dashboard (IDs tal como los tienes en el XML)
        tvWelcome = findViewById(R.id.tvWelcome)
        tvServerInfo = findViewById(R.id.tvServerInfo)
        tvAnnouncements = findViewById(R.id.tvAnnouncements)
        tvEvents = findViewById(R.id.tvEvents)
        tvPlayers = findViewById(R.id.tvPlayers)

        // Botones del menú (usa los IDs de tu layout)
        btnReports = findViewById(R.id.btnNews)   // este contenedor es "Reportes"
        btnClans = findViewById(R.id.btnClans)
        btnUser = findViewById(R.id.btnUser)

        tvWelcome.text = "Bienvenido al Dashboard"

        setupMenuClicks()
        loadDashboardDataMock()
    }

    private fun setupMenuClicks() {
        // Reportes
        btnReports.setOnClickListener {
            startActivity(Intent(this, ReportActivity::class.java))
        }

        // Clanes
        btnClans.setOnClickListener {
            startActivity(Intent(this, ClansActivity::class.java))
        }

        // Usuario / Perfil
        btnUser.setOnClickListener {
            startActivity(Intent(this, UserActivity::class.java))
        }
    }

    /**
     * Datos de ejemplo SIN base de datos ni peticiones HTTP
     */
    private fun loadDashboardDataMock() {
        // Anuncios predeterminados
        tvAnnouncements.text = """
            Update Semanal:
            - Se agregó un nuevo mapa de supervivencia.
            - Se optimizaron algunos plugins del servidor.
            
            Próximamente:
            - Evento de construcción temática.
            - Nuevos rangos y recompensas diarias.
        """.trimIndent()

        // Eventos predeterminados
        tvEvents.text = """
            • Evento de Navidad: se regalarán skins de temporada.
              Fecha: 24/12/2025  -  Hora: 10:00 PM.
            • Torneo PvP: inscripción abierta todo diciembre.
        """.trimIndent()

        // Número de jugadores (mock)
        tvPlayers.text = "3"

        // Info del servidor (texto fijo)
        tvServerInfo.text = """
            Servidor en línea
            IP: 10.0.2.2
            Puerto: 6294
            Sesión activa local
        """.trimIndent()
    }
}
