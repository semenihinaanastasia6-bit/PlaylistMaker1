package com.example.playlistmaker


import android.os.Bundle
import android.widget.SearchView
import android.content.Context
import android.widget.ImageButton
import android.widget.AutoCompleteTextView
import androidx.core.content.ContextCompat
import android.view.View
import android.view.inputmethod.InputMethodManager
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.appcompat.app.AppCompatDelegate
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import androidx.activity.OnBackPressedCallback

class SearchActivity : AppCompatActivity() {

    private var currentSearchText = ""
    private lateinit var searchView: SearchView

    private lateinit var backButton: ImageButton
    private lateinit var autoCompleteTextView: AutoCompleteTextView
    private lateinit var recyclerView: RecyclerView
    private val tracksList = ArrayList<Track>()
    private val filteredTracks = ArrayList<Track>()
    private lateinit var adapter: TrackAdapter


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val sharedPreferences = getSharedPreferences("themePrefs", MODE_PRIVATE)
        val isDarkTheme = sharedPreferences.getBoolean("darkTheme", false)
        AppCompatDelegate.setDefaultNightMode(
            if (isDarkTheme) AppCompatDelegate.MODE_NIGHT_YES
            else AppCompatDelegate.MODE_NIGHT_NO
        )

        enableEdgeToEdge()
        setContentView(R.layout.activity_search)

        recyclerView = findViewById(R.id.recyclerView)
        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.visibility = View.GONE

        tracksList.add(
            Track(
                trackName = "Smells Like Teen Spirit",
                artistName = "Nirvana",
                trackTime = "5:01",
                artworkUrl100 = "https://is5-ssl.mzstatic.com/image/thumb/Music115/v4/7b/58/c2/7b58c21a-2b51-2bb2-e59a-9bb9b96ad8c3/00602567924166.rgb.jpg/100x100bb.jpg"
            )
        )
        tracksList.add(
            Track(
                trackName = "Billie Jean",
                artistName = "Michael Jackson",
                trackTime = "4:35",
                artworkUrl100 = "https://is5-ssl.mzstatic.com/image/thumb/Music125/v4/3d/9d/38/3d9d3811-71f0-3a0e-1ada-3004e56ff852/827969428726.jpg/100x100bb.jpg"
            )
        )
        tracksList.add(
            Track(
                trackName = "Stayin' Alive",
                artistName = "Bee Gees",
                trackTime = "4:10",
                artworkUrl100 = "https://is4-ssl.mzstatic.com/image/thumb/Music115/v4/1f/80/1f/1f801fc1-8c0f-ea3e-d3e5-387c6619619e/16UMGIM86640.rgb.jpg/100x100bb.jpg"
            )
        )
        tracksList.add(
            Track(
                trackName = "Whole Lotta Love",
                artistName = "Led Zeppelin",
                trackTime = "5:33",
                artworkUrl100 = "https://is2-ssl.mzstatic.com/image/thumb/Music62/v4/7e/17/e3/7e17e33f-2efa-2a36-e916-7f808576cf6b/mzm.fyigqcbs.jpg/100x100bb.jpg"
            )
        )
        tracksList.add(
            Track(
                trackName = "Sweet Child O'Mine",
                artistName = "Guns N' Roses",
                trackTime = "5:03",
                artworkUrl100 = "https://is5-ssl.mzstatic.com/image/thumb/Music125/v4/a0/4d/c4/a04dc484-03cc-02aa-fa82-5334fcb4bc16/18UMGIM24878.rgb.jpg/100x100bb.jpg"
            )
        )

        adapter = TrackAdapter(filteredTracks)
        recyclerView.adapter = adapter

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        try {
            searchView = findViewById(R.id.searchView)
            backButton = findViewById(R.id.back_button)
            autoCompleteTextView = searchView.findViewById(androidx.appcompat.R.id.search_src_text)
        } catch (e: Exception) {
            e.printStackTrace()
            finish()
            return
        }
        if (savedInstanceState != null) {
            currentSearchText = savedInstanceState.getString("searchText", "")
            searchView.setQuery(currentSearchText, false)
        }

        val backCallback = object : OnBackPressedCallback(true) {
            override fun handleOnBackPressed() {
                finish()
            }
        }
        onBackPressedDispatcher.addCallback(this, backCallback)

        fun filterTracks(query: String) {
            filteredTracks.clear()
            if (query.isNotEmpty()) {
                val lowerCaseQuery = query.lowercase()
                for (track in tracksList) {
                    if (track.trackName.lowercase().contains(lowerCaseQuery) ||
                        track.artistName.lowercase().contains(lowerCaseQuery)) {
                        filteredTracks.add(track)
                    }
                }
            }
            adapter.notifyDataSetChanged()
        }

        searchView.setOnQueryTextListener(object : SearchView.OnQueryTextListener {
            override fun onQueryTextSubmit(query: String?): Boolean {
                return true
            }

            override fun onQueryTextChange(newText: String?): Boolean {
                currentSearchText = newText ?: ""


                recyclerView.visibility = if (newText.isNullOrEmpty()) View.GONE else View.VISIBLE


                filterTracks(newText ?: "")

                return true
            }
        })


        try {
            autoCompleteTextView.setHintTextColor(
                ContextCompat.getColor(this, R.color.hint_color)
            )
        } catch (e: Exception) {
            e.printStackTrace()
        }

        if (savedInstanceState != null) {
            currentSearchText = savedInstanceState.getString("searchText", "")
            autoCompleteTextView.setText(currentSearchText)
        }
    }

    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        outState.putString("searchText", currentSearchText)
    }

    private fun hideKeyboard() {
        val currentFocusView = currentFocus
        if (currentFocusView != null) {
            val imm = getSystemService(Context.INPUT_METHOD_SERVICE) as? InputMethodManager
            imm?.hideSoftInputFromWindow(currentFocusView.windowToken, 0)
        }
    }
}
