package com.webserverminecraft.app.ui

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.webserverminecraft.app.R
import com.webserverminecraft.app.network.ClanDto

class ClanAdapter(
    private val items: MutableList<ClanDto>,
    private val onClick: (ClanDto) -> Unit
) : RecyclerView.Adapter<ClanAdapter.ClanViewHolder>() {

    inner class ClanViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val tvName: TextView = view.findViewById(R.id.tvClanName)
        val tvLeader: TextView = view.findViewById(R.id.tvClanLeader)
        val tvStats: TextView = view.findViewById(R.id.tvClanStats)
        val tvDesc: TextView = view.findViewById(R.id.tvClanDescription)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ClanViewHolder {
        val v = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_clan, parent, false)
        return ClanViewHolder(v)
    }

    override fun onBindViewHolder(holder: ClanViewHolder, position: Int) {
        val item = items[position]
        holder.tvName.text = item.name ?: "Clan sin nombre"
        holder.tvLeader.text = "Líder: ${item.leader ?: "N/A"}"
        val members = item.membersCount ?: 0
        val wins = item.wins ?: 0
        val losses = item.losses ?: 0
        holder.tvStats.text = "Miembros: $members | W: $wins / L: $losses"
        holder.tvDesc.text = item.description ?: ""

        holder.itemView.setOnClickListener { onClick(item) }
    }

    override fun getItemCount(): Int = items.size

    fun updateData(newItems: List<ClanDto>) {
        items.clear()
        items.addAll(newItems)
        notifyDataSetChanged()
    }
}
