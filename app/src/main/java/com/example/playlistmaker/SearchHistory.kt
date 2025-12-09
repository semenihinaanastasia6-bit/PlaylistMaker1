package com.example.playlistmaker
import android.content.SharedPreferences
import com.google.gson.Gson

class SearchHistory(private val sharedPreferences: SharedPreferences) {

    companion object {
        private const val HISTORY_KEY = "search_history"
        private const val MAX_HISTORY_SIZE = 10
    }

    fun getHistory(): List<Track> {

        val json = sharedPreferences.getString(HISTORY_KEY, null)
        return json?.let { Gson().fromJson(it, Array<Track>::class.java).toList() } ?: emptyList()
    }

    fun addToHistory(track: Track) {
        val history = getHistory().toMutableList()

        history.remove(track)
        history.add(0, track)

        if (history.size > MAX_HISTORY_SIZE) {
            history.removeAt(history.lastIndex)
        }

        sharedPreferences.edit()
            .putString(HISTORY_KEY, Gson().toJson(history))
            .apply()
    }

    fun clearHistory() {
        sharedPreferences.edit().remove(HISTORY_KEY).apply()
    }
}
