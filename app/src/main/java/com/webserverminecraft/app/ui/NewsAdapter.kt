package com.webserverminecraft.app.ui

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.webserverminecraft.app.R
import com.webserverminecraft.app.network.NewsDto

class NewsAdapter(
    private val items: MutableList<NewsDto>,
    private val onClick: (NewsDto) -> Unit
) : RecyclerView.Adapter<NewsAdapter.NewsViewHolder>() {

    inner class NewsViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val tvTitle: TextView = view.findViewById(R.id.tvNewsTitle)
        val tvDate: TextView = view.findViewById(R.id.tvNewsDate)
        val tvSummary: TextView = view.findViewById(R.id.tvNewsSummary)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): NewsViewHolder {
        val v = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_news, parent, false)
        return NewsViewHolder(v)
    }

    override fun onBindViewHolder(holder: NewsViewHolder, position: Int) {
        val item = items[position]
        holder.tvTitle.text = item.title ?: "Sin título"
        holder.tvDate.text = item.createdAt ?: ""
        holder.tvSummary.text = item.summary ?: item.content ?: ""

        holder.itemView.setOnClickListener { onClick(item) }
    }

    override fun getItemCount(): Int = items.size

    fun updateData(list: List<NewsDto>) {
        items.clear()
        items.addAll(list)
        notifyDataSetChanged()
    }
}
