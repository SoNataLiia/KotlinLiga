package com.example.mega_super_league2

import android.content.res.Resources
import org.json.JSONObject

object LigasHelper {

    fun cargarLigas(resources: Resources): List<Liga> {
        val inputStream = resources.openRawResource(R.raw.ligas)
        val jsonString = inputStream.bufferedReader().use { it.readText() }
        val jsonObject = JSONObject(jsonString)
        val jsonArray = jsonObject.getJSONArray("ligas")

        val ligas = mutableListOf<Liga>()
        for (i in 0 until jsonArray.length()) {
            val obj = jsonArray.getJSONObject(i)
            ligas.add(
                Liga(
                    id = obj.getString("id"),
                    nombre = obj.getString("nombre"),
                    pais = obj.getString("pais")
                )
            )
        }
        return ligas
    }
}
