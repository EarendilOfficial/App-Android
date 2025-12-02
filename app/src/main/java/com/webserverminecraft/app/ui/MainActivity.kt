package com.webserverminecraft.app.ui

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.LinearLayout
import android.widget.PopupMenu
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.webserverminecraft.app.R
import com.webserverminecraft.app.ui.login.LoginActivity // si no quieres logout, puedes borrar esta línea

class MainActivity : AppCompatActivity() {

    private lateinit var tvWelcome: TextView
    private lateinit var tvServerInfo: TextView
    private lateinit var tvAnnouncements: TextView
    private lateinit var tvEvents: TextView
    private lateinit var tvPlayers: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)   // TU XML

        // Referencias a los TextView del dashboard
        tvWelcome = findViewById(R.id.tvWelcome)
        tvServerInfo = findViewById(R.id.tvServerInfo)
        tvAnnouncements = findViewById(R.id.tvAnnouncements)
        tvEvents = findViewById(R.id.tvEvents)
        tvPlayers = findViewById(R.id.tvPlayers)

        // Mensaje inicial (si mandas el username desde login, lo puedes leer aquí)
        val username = intent.getStringExtra("username") ?: "Jugador"
        tvWelcome.text = "Bienvenido, $username"

        // Si ya tenías algo como loadDashboard(), aquí lo llamas
        // loadDashboard()

        // Botón Usuario (el del menú que ya tienes en el XML)
        val btnUser: LinearLayout = findViewById(R.id.btnUser)
        btnUser.setOnClickListener { view ->
            showUserMenu(view)
        }
    }

    private fun showUserMenu(anchor: View) {
        val popup = PopupMenu(this, anchor)
        popup.menuInflater.inflate(R.menu.user_menu, popup.menu)

        popup.setOnMenuItemClickListener { item ->
            when (item.itemId) {
                R.id.action_mail -> {
                    tvWelcome.text = "Correo"
                    tvServerInfo.text = "Aquí se mostrarán los mensajes que tengas en el servidor."
                    tvAnnouncements.text = "No hay correos nuevos."
                    tvEvents.text = "Sin notificaciones recientes."
                }

                R.id.action_console -> {
                    tvWelcome.text = "Consola"
                    tvServerInfo.text = "Vista de consola del servidor (luego la conectamos al backend)."
                    tvAnnouncements.text = "Salida de consola..."
                    tvEvents.text = "Aún no se han enviado comandos."
                }

                R.id.action_report -> {
                    tvWelcome.text = "Reportar usuario"
                    tvServerInfo.text = "Aquí podrás enviar reportes al staff desde la app."
                    tvAnnouncements.text = "Sin reportes enviados."
                    tvEvents.text = "Describe el problema en el módulo de reportes (próximamente)."
                }

                R.id.action_logout -> {
                    // Si NO quieres manejar logout todavía, puedes comentar este bloque.
                    val i = Intent(this, LoginActivity::class.java)
                    i.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
                    startActivity(i)
                }
            }
            true
        }

        popup.show()
    }
}
