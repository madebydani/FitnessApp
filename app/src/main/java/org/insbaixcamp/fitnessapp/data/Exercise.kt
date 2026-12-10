package org.insbaixcamp.fitnessapp.data

import android.content.res.AssetManager
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import org.json.JSONArray

data class Exercise(val id: String, val name: String, val imageUrl: String?)

// Ejercicios de JSON locales.
suspend fun loadExercises(assets: AssetManager, page: Int): List<Exercise> = withContext(Dispatchers.IO) {
    if (page >= assets.list("pages")!!.size) return@withContext emptyList()
    val rows = assets.open("pages/$page.json").bufferedReader().use { JSONArray(it.readText()) }
    List(rows.length()) { index ->
        val row = rows.getJSONObject(index)
        Exercise(row.getString("id"), row.getString("name"),
            if (row.isNull("imageUrl")) null else row.getString("imageUrl"))
    }
}
