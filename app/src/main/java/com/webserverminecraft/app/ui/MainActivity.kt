package com.webserverminecraft.app.ui

import android.os.Bundle
import android.content.Intent
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import android.widget.PopupMenu
import androidx.lifecycle.lifecycleScope
import com.webserverminecraft.app.R
import com.webserverminecraft.app.network.Api
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity() {

    private lateinit var tvWelcome: TextView
    private lateinit var tvServerInfo: TextView
    private lateinit var tvAnnouncements: TextView
    private lateinit var tvEvents: TextView
    private lateinit var tvPlayers: TextView
    private lateinit var btnUser: LinearLayout   // botón "Usuario" del menú superior

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // Usa tu layout de dashboard
        setContentView(R.layout.activity_main)

        // Vincular vistas
        tvWelcome = findViewById(R.id.tvWelcome)
        tvServerInfo = findViewById(R.id.tvServerInfo)
        tvAnnouncements = findViewById(R.id.tvAnnouncements)
        tvEvents = findViewById(R.id.tvEvents)
        tvPlayers = findViewById(R.id.tvPlayers)
        btnUser = findViewById(R.id.btnUser)

        tvWelcome.text = "Bienvenido al Dashboard"

        setupUserMenu()
        loadDashboardData()
    }

    // ---------- SUBMENÚ DEL BOTÓN USUARIO ----------

// ...

    private fun setupUserMenu() {
        btnUser.setOnClickListener { view ->
            val popup = PopupMenu(this, view)
            popup.menuInflater.inflate(R.menu.user_menu, popup.menu)

            popup.setOnMenuItemClickListener { item ->
                when (item.itemId) {
                    R.id.action_mail -> {
                        Toast.makeText(this, "Correo (pendiente implementar)", Toast.LENGTH_SHORT).show()
                        true
                    }
                    R.id.action_console -> {
                        Toast.makeText(this, "Consola (pendiente implementar)", Toast.LENGTH_SHORT).show()
                        true
                    }
                    R.id.action_report -> {
                        // Abrimos la pantalla de reportes
                        val intent = Intent(this, ReportActivity::class.java)
                        startActivity(intent)
                        true
                    }

                    R.id.action_logout -> {
                        Toast.makeText(this, "Cerrar sesión (pendiente implementar)", Toast.LENGTH_SHORT).show()
                        true
                    }
                    else -> false
                }
            }

            popup.show()
        }
    }


    // ---------- CARGA DE DATOS DEL DASHBOARD ----------
    private fun loadDashboardData() {
        lifecycleScope.launch {
            try {
                // 1) Últimos anuncios (blogs)
                val resAnnouncements = Api.service.getLatestAnnouncements()

                if (resAnnouncements.isSuccessful) {
                    val body = resAnnouncements.body()

                    val posts = body?.posts.orEmpty()

                    val text = when {
                        posts.isNotEmpty() -> {
                            // unir título + contenido de cada post
                            posts.joinToString(separator = "\n\n") { post ->
                                val title = post.title ?: ""
                                val content = post.textContent ?: ""

                                if (title.isNotBlank()) "$title\n$content" else content
                            }
                        }
                        !body?.title.isNullOrBlank() -> {
                            // caso en el que el backend devuelve {title, contentHTML} sin "posts"
                            val title = body!!.title ?: ""
                            val content = body.contentHTML ?: ""
                            "$title\n$content"
                        }

                        else -> {
                            "No hay anuncios disponibles en este momento."
                        }
                    }

                    tvAnnouncements.text = text
                } else {
                    tvAnnouncements.text = "No se pudieron cargar los anuncios."
                }

                // 2) Eventos activos
                val resEvents = Api.service.getActiveEvents()
                if (resEvents.isSuccessful) {
                    val eventsBody = resEvents.body()
                    val list = eventsBody?.events.orEmpty()

                    val textEvents = if (list.isNotEmpty()) {
                        list.joinToString("\n") { ev ->
                            val title = ev.title ?: "Evento"
                            val desc = ev.text ?: ev.description ?: ""
                            "• $title - $desc"
                        }
                    } else {
                        "No hay eventos programados."
                    }

                    tvEvents.text = textEvents
                } else {
                    tvEvents.text = "No se pudieron cargar los eventos."
                }

                // 3) Por ahora: jugadores y server info fijo / sencillo
                tvPlayers.text = "1"

                tvServerInfo.text = """
                Servidor en línea
                Puerto: 6294
                Sesión activa con cookie de login
            """.trimIndent()

            } catch (e: Exception) {
                e.printStackTrace()
                tvAnnouncements.text = "Error de conexión al cargar el dashboard."
                tvEvents.text = e.localizedMessage ?: "Error desconocido"
            }
        }
    }


    // Extensión útil para evitar nulls
    private fun String?.orElseEmpty(): String = this ?: ""

}
