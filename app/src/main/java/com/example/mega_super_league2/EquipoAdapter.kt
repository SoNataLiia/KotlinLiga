package com.example.mega_super_league2

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide

class EquipoAdapter(
    private val equipos: MutableList<Equipo>,
    private val onFavoritoClick: (Equipo) -> Unit
) : RecyclerView.Adapter<EquipoAdapter.EquipoViewHolder>() {

    class EquipoViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val tvNombre: TextView = view.findViewById(R.id.tvNombreEquipo)
        val btnFavorito: Button = view.findViewById(R.id.btnFavorito)
        val ivEquipo: ImageView = view.findViewById(R.id.ivEquipo)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): EquipoViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_equipo, parent, false)
        return EquipoViewHolder(view)
    }

    override fun onBindViewHolder(holder: EquipoViewHolder, position: Int) {
        val equipo = equipos[position]
        holder.tvNombre.text = equipo.nombre
        holder.btnFavorito.text = if (equipo.esFavorito) "❤️" else "🤍"
        if (equipo.imagen.isNotEmpty()) {
            Glide.with(holder.itemView.context)
                .load(equipo.imagen)
                .into(holder.ivEquipo)
        }
        holder.btnFavorito.setOnClickListener { onFavoritoClick(equipo) }
    }

    override fun getItemCount() = equipos.size

    fun removeEquipo(equipo: Equipo) {
        val index = equipos.indexOf(equipo)
        if (index != -1) {
            equipos.removeAt(index)
            notifyItemRemoved(index)
        }
    }
}
