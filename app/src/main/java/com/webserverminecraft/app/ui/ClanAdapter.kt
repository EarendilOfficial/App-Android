package com.webserverminecraft.app.ui

import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.webserverminecraft.app.R
import com.webserverminecraft.app.data.Clan

class ClansAdapter(
    private val clans: List<Clan>,
    private val currentUser: String
) : RecyclerView.Adapter<ClansAdapter.ClanViewHolder>() {

    inner class ClanViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val txtClanName: TextView = view.findViewById(R.id.txtClanName)
        val txtClanLeader: TextView = view.findViewById(R.id.txtClanLeader)
        val txtClanMembers: TextView = view.findViewById(R.id.txtClanMembers)
        val btnEdit: Button = view.findViewById(R.id.btnEditClan)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ClanViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_clan, parent, false)
        return ClanViewHolder(view)
    }

    override fun getItemCount() = clans.size

    override fun onBindViewHolder(holder: ClanViewHolder, position: Int) {
        val clan = clans[position]

        holder.txtClanName.text = clan.name
        holder.txtClanLeader.text = "Líder: ${clan.leader}"
        holder.txtClanMembers.text = "Miembros: ${clan.members.size}"

        val context = holder.itemView.context

        // Abrir detalle al tocar TODO el ítem
        holder.itemView.setOnClickListener {
            val intent = Intent(context, ClanDetailActivity::class.java)
            intent.putExtra("clan", clan)              // Clan es Serializable
            intent.putExtra("currentUser", currentUser)
            context.startActivity(intent)
        }

        // Botón Editar (solo si el usuario es líder)
        holder.btnEdit.visibility =
            if (clan.leader == currentUser) View.VISIBLE else View.GONE

        holder.btnEdit.setOnClickListener {
            val intent = Intent(context, ClanDetailActivity::class.java)
            intent.putExtra("clan", clan)
            intent.putExtra("currentUser", currentUser)
            context.startActivity(intent)
        }
    }
}
