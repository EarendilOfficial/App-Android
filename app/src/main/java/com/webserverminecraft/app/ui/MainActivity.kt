package com.webserverminecraft.app.ui

import android.content.Intent
import android.os.Bundle
import android.widget.LinearLayout
import android.widget.PopupMenu
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.webserverminecraft.app.R
import com.webserverminecraft.app.network.Api
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity() {

    private lateinit var tvAnnouncements: TextView
    private lateinit var tvEvents: TextView
    private lateinit var tvPlayers: TextView
    private lateinit var btnUser: LinearLayout   // contenedor del botón "Usuario" del menú superior

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Vistas que EXISTEN en tu activity_main.xml
        tvAnnouncements = findViewById(R.id.tvAnnouncements)
        tvEvents = findViewById(R.id.tvEvents)
        tvPlayers = findViewById(R.id.tvPlayers)
        btnUser = findViewById(R.id.btnUser)

        setupUserMenu()
        loadDashboardData()
    }

    /**
     * Menú del botón "Usuario" (por ahora seguimos usando PopupMenu
     * para no tocar tu XML; luego, si quieres, lo convertimos a menú fijo).
     */
    private fun setupUserMenu() {
        btnUser.setOnClickListener { view ->
            val popup = PopupMenu(this, view)
            popup.menuInflater.inflate(R.menu.user_menu, popup.menu)

            popup.setOnMenuItemClickListener { item ->
                when (item.itemId) {
                    // Abrir pantalla de reportes
                    R.id.action_report -> {
                        startActivity(Intent(this, ReportActivity::class.java))
                        true
                    }

                    // Abrir pantalla de usuario / perfil
                    R.id.action_user -> {
                        startActivity(Intent(this, UserActivity::class.java))
                        true
                    }

                    // (Opcionales) siguen como placeholder
                    R.id.action_mail -> {
                        Toast.makeText(this, "Correo (pendiente implementar)", Toast.LENGTH_SHORT).show()
                        true
                    }
                    R.id.action_console -> {
                        Toast.makeText(this, "Consola (pendiente implementar)", Toast.LENGTH_SHORT).show()
                        true
                    }
                    R.id.action_logout -> {
                        // Aquí podrías limpiar sesión y regresar al LoginActivity
                        Toast.makeText(this, "Cerrar sesión (pendiente implementar)", Toast.LENGTH_SHORT).show()
                        true
                    }

                    else -> false
                }
            }

            popup.show()
        }
    }

    /**
     * Carga anuncios y eventos para el dashboard.
     */
    private fun loadDashboardData() {
        lifecycleScope.launch {
            // ---------- ANUNCIOS ----------
            try {
                val resAnnouncements = Api.service.getLatestAnnouncements()

                if (resAnnouncements.isSuccessful) {
                    val body = resAnnouncements.body()
                    val posts = body?.posts

                    val text = when {
                        // Caso normal: viene posts[ ]
                        !posts.isNullOrEmpty() -> {
                            posts.joinToString("\n\n") { post ->
                                val title = post.title ?: ""

                                val content =
                                    post.contentHTML
                                        ?: post.textContent
                                        ?: post.text
                                        ?: ""

                                if (title.isNotBlank()) "$title\n$content" else content
                            }
                        }

                        // Caso alterno: viene solo { title, textContent/contentHTML }
                        !body?.title.isNullOrBlank()
                                || !body?.textContent.isNullOrBlank()
                                || !body?.contentHTML.isNullOrBlank() -> {
                            val title = body?.title ?: ""
                            val content = body?.contentHTML ?: body?.textContent ?: ""
                            if (title.isNotBlank()) "$title\n$content" else content
                        }

                        else -> "No hay anuncios disponibles en este momento."
                    }

                    tvAnnouncements.text = text
                } else {
                    tvAnnouncements.text = "No se pudieron cargar los anuncios."
                }

            } catch (e: Exception) {
                e.printStackTrace()
                tvAnnouncements.text = "Error de conexión al cargar anuncios."
            }

            // ---------- EVENTOS ACTIVOS ----------
            try {
                val resEvents = Api.service.getActiveEvents()

                if (resEvents.isSuccessful) {
                    val eventsBody = resEvents.body()
                    val list = eventsBody?.activeEvents.orEmpty()

                    val textEvents = if (list.isNotEmpty()) {
                        list.joinToString("\n") { "• $it" }
                    } else {
                        "No hay eventos programados."
                    }

                    tvEvents.text = textEvents
                } else {
                    tvEvents.text = "No se pudieron cargar los eventos."
                }

            } catch (e: Exception) {
                e.printStackTrace()
                tvEvents.text = "Error de conexión al cargar eventos."
            }

            // ---------- JUGADORES ----------
            // De momento lo dejamos fijo. Si luego conectamos el endpoint
            // de conteo de usuarios, aquí lo cambiamos.
            tvPlayers.text = "1"
        }
    }
}
