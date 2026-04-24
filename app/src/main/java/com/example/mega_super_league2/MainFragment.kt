package com.example.mega_super_league2

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import org.json.JSONObject
import kotlin.concurrent.thread

class MainFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_main, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val ligas = LigasHelper.cargarLigas(resources)

        val rvLigas = view.findViewById<RecyclerView>(R.id.rvLigas)
        rvLigas.layoutManager = LinearLayoutManager(requireContext())

        val adapter = LigaAdapter(ligas) { liga ->
            val bundle = Bundle().apply { putString("ligaId", liga.id) }
            findNavController().navigate(R.id.action_main_to_liga, bundle)
        }
        rvLigas.adapter = adapter

        ligas.forEachIndexed { index, liga ->
            thread {
                try {
                    val url = "https://www.thesportsdb.com/api/v1/json/123/search_all_seasons.php?id=${liga.id}&badge=1"
                    val json = JSONObject(NetworkHelper.get(url))
                    val seasons = json.optJSONArray("seasons") ?: return@thread
                    if (seasons.length() > 0) {
                        val badge = seasons.getJSONObject(seasons.length() - 1).optString("strBadge", "")
                        if (badge.isNotEmpty()) {
                            liga.imagen = badge
                            activity?.runOnUiThread {
                                adapter.notifyItemChanged(index)
                            }
                        }
                    }
                } catch (e: Exception) {
                    e.printStackTrace()
                }
            }
        }
    }
}
