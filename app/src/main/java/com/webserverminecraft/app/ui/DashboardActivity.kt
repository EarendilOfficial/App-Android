package com.webserverminecraft.app.ui

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.google.gson.JsonObject
import com.webserverminecraft.app.R
import com.webserverminecraft.app.network.Api
import kotlinx.coroutines.launch

class DashboardActivity : AppCompatActivity() {

    private lateinit var tvWelcome: TextView
    private lateinit var tvServerInfo: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_dashboard)

        tvWelcome = findViewById(R.id.tvWelcome)
        tvServerInfo = findViewById(R.id.tvServerInfo)

        loadDashboard()
    }

    private fun loadDashboard() {
        lifecycleScope.launch {
            try {
                val resNews = Api.service.getLatestAnnouncements()
                val resServer = Api.service.getMinecraftData()

                val builder = StringBuilder()

                if (resNews.isSuccessful) {
                    val json: JsonObject? = resNews.body()
                    builder.append("Últimos avisos:\n")
                    builder.append(json.toString()).append("\n\n")
                } else {
                    builder.append("No se pudieron cargar avisos.\n\n")
                }

                if (resServer.isSuccessful) {
                    val json: JsonObject? = resServer.body()
                    builder.append("Datos del servidor:\n")
                    builder.append(json.toString())
                } else {
                    builder.append("No se pudieron cargar datos del servidor.")
                }

                tvWelcome.text = "Bienvenido al Dashboard"
                tvServerInfo.text = builder.toString()

            } catch (e: Exception) {
                e.printStackTrace()
                tvWelcome.text = "Error cargando dashboard"
                tvServerInfo.text = e.localizedMessage
            }
        }
    }
}
