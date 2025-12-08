package com.webserverminecraft.app.ui

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.webserverminecraft.app.R
import com.webserverminecraft.app.network.Api
import com.webserverminecraft.app.network.NewsDto
import kotlinx.coroutines.launch

class NewsActivity : AppCompatActivity() {

    private lateinit var rvNews: RecyclerView
    private lateinit var adapter: NewsAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_news)

        rvNews = findViewById(R.id.rvNews)
        adapter = NewsAdapter(mutableListOf()) { news ->
            showNewsDetail(news)
        }

        rvNews.layoutManager = LinearLayoutManager(this)
        rvNews.adapter = adapter

        loadNews()
    }

    private fun loadNews() {
        lifecycleScope.launch {
            try {
                val res = Api.service.getNews()
                if (res.isSuccessful) {
                    val body = res.body()
                    if (body?.succesful == true && body.news != null) {
                        adapter.updateData(body.news)
                    } else {
                        Toast.makeText(
                            this@NewsActivity,
                            body?.reason ?: "No se pudieron cargar las noticias",
                            Toast.LENGTH_LONG
                        ).show()
                    }
                } else {
                    Toast.makeText(
                        this@NewsActivity,
                        "Error al cargar noticias: ${res.code()}",
                        Toast.LENGTH_LONG
                    ).show()
                }
            } catch (e: Exception) {
                e.printStackTrace()
                Toast.makeText(
                    this@NewsActivity,
                    "Error de conexión al cargar noticias",
                    Toast.LENGTH_LONG
                ).show()
            }
        }
    }

    private fun showNewsDetail(news: NewsDto) {
        AlertDialog.Builder(this)
            .setTitle(news.title ?: "Noticia")
            .setMessage(news.content ?: news.summary ?: "")
            .setPositiveButton("Cerrar", null)
            .show()
    }
}
