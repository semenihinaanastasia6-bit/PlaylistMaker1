package com.example.playlistmaker

import android.os.Bundle
import android.graphics.Color
import android.graphics.PorterDuff

import android.widget.SearchView
import android.widget.ImageView
import android.content.Context
import android.widget.ImageButton
import android.view.View.OnClickListener
import android.widget.AutoCompleteTextView
import androidx.core.content.ContextCompat
import android.view.View
import android.view.inputmethod.InputMethodManager
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.appcompat.app.AppCompatDelegate
import android.text.Editable
import android.text.TextWatcher
import android.widget.*
import androidx.activity.enableEdgeToEdge

class SearchActivity : AppCompatActivity() {

    private var currentSearchText = ""
    private lateinit var searchView: SearchView
    private lateinit var clearSearchIcon: ImageView
    private lateinit var backButton: ImageButton
    private lateinit var autoCompleteTextView: AutoCompleteTextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // 1. Настройка темы (до setContentView!)
        val sharedPreferences = getSharedPreferences("themePrefs", MODE_PRIVATE)
        val isDarkTheme = sharedPreferences.getBoolean("darkTheme", false)
        AppCompatDelegate.setDefaultNightMode(
            if (isDarkTheme) AppCompatDelegate.MODE_NIGHT_YES
            else AppCompatDelegate.MODE_NIGHT_NO
        )

        enableEdgeToEdge()
        setContentView(R.layout.activity_search)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        try {
            searchView = findViewById(R.id.searchView)
            clearSearchIcon = findViewById(R.id.clearSearchIcon)
            backButton = findViewById(R.id.back_button)
            autoCompleteTextView = searchView.findViewById(androidx.appcompat.R.id.search_src_text)
        } catch (e: Exception) {
            e.printStackTrace()
            finish() // Завершаем Activity при ошибке инициализации
            return
        }



        // 3. Обработчики кнопок
        backButton.setOnClickListener { onBackPressed() }
        clearSearchIcon.setOnClickListener {
            searchView.setQuery("", false)
            clearSearchIcon.visibility = View.GONE
            searchView.clearFocus()
            hideKeyboard()
        }
        searchView.setOnQueryTextListener(object : SearchView.OnQueryTextListener {
            override fun onQueryTextSubmit(query: String?): Boolean = true
            override fun onQueryTextChange(newText: String?): Boolean {
                clearSearchIcon.visibility = if (newText.isNullOrEmpty()) View.GONE else View.VISIBLE
                return true
            }
        })



        // 4. Настройка цвета подсказки (после всех findViewById!)
        try {
            autoCompleteTextView.setHintTextColor(
                ContextCompat.getColor(this, R.color.hint_color)
            )
        } catch (e: Exception) {
            e.printStackTrace()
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
