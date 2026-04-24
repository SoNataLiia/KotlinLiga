package com.example.mega_super_league2

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide

class LigaAdapter(
    private val ligas: List<Liga>,
    private val onLigaClick: (Liga) -> Unit
) : RecyclerView.Adapter<LigaAdapter.LigaViewHolder>() {

    class LigaViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val tvNombre: TextView = view.findViewById(R.id.tvNombreLiga)
        val ivLiga: ImageView = view.findViewById(R.id.ivLiga)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): LigaViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_liga, parent, false)
        return LigaViewHolder(view)
    }

    override fun onBindViewHolder(holder: LigaViewHolder, position: Int) {
        val liga = ligas[position]
        holder.tvNombre.text = liga.nombre
        Glide.with(holder.itemView.context)
            .load(liga.imagen)
            .into(holder.ivLiga)
        holder.itemView.setOnClickListener { onLigaClick(liga) }
    }

    override fun getItemCount() = ligas.size
}
