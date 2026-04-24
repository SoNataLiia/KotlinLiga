package com.example.mega_super_league2

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ProgressBar
import android.widget.TextView
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.database.FirebaseDatabase

class FavoritosFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_favoritos, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val uid = FirebaseAuth.getInstance().currentUser?.uid ?: return
        val dbRef = FirebaseDatabase.getInstance("https://footballleague-16e72-default-rtdb.asia-southeast1.firebasedatabase.app")
            .getReference("favoritos/$uid")

        val rvFavoritos = view.findViewById<RecyclerView>(R.id.rvFavoritos)
        val progressBar = view.findViewById<ProgressBar>(R.id.progressBar)
        val tvEmpty = view.findViewById<TextView>(R.id.tvEmpty)

        rvFavoritos.layoutManager = LinearLayoutManager(requireContext())

        progressBar.visibility = View.VISIBLE
        tvEmpty.visibility = View.GONE

        dbRef.get().addOnSuccessListener { snapshot ->
            progressBar.visibility = View.GONE

            val equipos = mutableListOf<Equipo>()
            snapshot.children.forEach { child ->
                val nombre = child.child("nombre").getValue(String::class.java)
                val imagen = child.child("imagen").getValue(String::class.java)
                if (!nombre.isNullOrEmpty()) {
                    equipos.add(Equipo(
                        id = child.key ?: "",
                        nombre = nombre,
                        imagen = imagen ?: "",
                        esFavorito = true
                    ))
                }
            }

            if (equipos.isEmpty()) {
                tvEmpty.visibility = View.VISIBLE
            } else {
                rvFavoritos.adapter = EquipoAdapter(equipos) { equipo ->
                    dbRef.child(equipo.id).removeValue()
                    (rvFavoritos.adapter as EquipoAdapter).removeEquipo(equipo)
                }
            }
        }
    }
}
