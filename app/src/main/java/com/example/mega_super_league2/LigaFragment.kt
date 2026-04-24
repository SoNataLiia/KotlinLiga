package com.example.mega_super_league2

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ProgressBar
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.database.FirebaseDatabase
import org.json.JSONObject
import kotlin.concurrent.thread

class LigaFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_liga, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val ligaId = arguments?.getString("ligaId") ?: return
        val uid = FirebaseAuth.getInstance().currentUser?.uid ?: return
        val dbRef = FirebaseDatabase.getInstance("https://footballleague-16e72-default-rtdb.asia-southeast1.firebasedatabase.app")
            .getReference("favoritos/$uid")

        val rvEquipos = view.findViewById<RecyclerView>(R.id.rvEquipos)
        val progressBar = view.findViewById<ProgressBar>(R.id.progressBar)
        rvEquipos.layoutManager = LinearLayoutManager(requireContext())
        progressBar.visibility = View.VISIBLE

        thread {
            try {
                val url = "https://www.thesportsdb.com/api/v1/json/123/search_all_teams.php?id=$ligaId"
                val json = JSONObject(NetworkHelper.get(url))
                val teamsArray = json.optJSONArray("teams") ?: return@thread

                val equipos = mutableListOf<Equipo>()
                for (i in 0 until teamsArray.length()) {
                    val t = teamsArray.getJSONObject(i)
                    equipos.add(
                        Equipo(
                            id = t.getString("idTeam"),
                            nombre = t.getString("strTeam"),
                            imagen = t.optString("strBadge", "")
                        )
                    )
                }

                dbRef.get().addOnSuccessListener { snapshot ->
                    equipos.forEach { it.esFavorito = snapshot.hasChild(it.id) }
                    activity?.runOnUiThread {
                        progressBar.visibility = View.GONE
                        rvEquipos.adapter = EquipoAdapter(equipos) { equipo ->
                            equipo.esFavorito = !equipo.esFavorito
                            if (equipo.esFavorito) {
                                val data = mapOf("nombre" to equipo.nombre, "imagen" to equipo.imagen)
                                dbRef.child(equipo.id).setValue(data)
                            } else {
                                dbRef.child(equipo.id).removeValue()
                            }
                            rvEquipos.adapter?.notifyDataSetChanged()
                        }
                    }
                }
            } catch (e: Exception) {
                e.printStackTrace()
                activity?.runOnUiThread {
                    progressBar.visibility = View.GONE
                }
            }
        }
    }
}
