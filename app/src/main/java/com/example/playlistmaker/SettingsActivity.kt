package com.example.playlistmaker

import android.annotation.SuppressLint
import android.os.Bundle
import android.content.Intent
import android.widget.Switch
import android.widget.ImageView
import android.os.Handler
import android.os.Looper
import android.widget.ImageButton
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatDelegate
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.playlistmaker.ui.theme.PlaylistMakerTheme
import androidx.core.content.edit
import android.net.Uri
import android.widget.LinearLayout
import android.view.View.OnClickListener


class SettingsActivity : ComponentActivity() {
    @SuppressLint("UseSwitchCompatOrMaterialCode")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_settings)

        val backButton = findViewById<ImageButton>(R.id.back_button)
        backButton.setOnClickListener { finish() }
        val shareButton = findViewById<ImageView>(R.id.share_button)

        val themeSwitch = findViewById<Switch>(R.id.theme_switch)

        val isDarkTheme = getSharedPreferences("themePrefs", MODE_PRIVATE)
            .getBoolean("darkTheme", false) // false — светлая тема по умолчанию

        themeSwitch.isChecked = getSharedPreferences("themePrefs", MODE_PRIVATE)
            .getBoolean("darkTheme", false) // false — светлая тема по умолчанию

        themeSwitch.setOnCheckedChangeListener { _, isChecked ->
            AppCompatDelegate.setDefaultNightMode(
                if (isChecked) AppCompatDelegate.MODE_NIGHT_YES else AppCompatDelegate.MODE_NIGHT_NO
            )
            getSharedPreferences("themePrefs", MODE_PRIVATE).edit {
                putBoolean("darkTheme", isChecked)
            }
            recreate()
        }
        shareButton.setOnClickListener {
            val sendIntent = Intent().apply {
                action = Intent.ACTION_SEND
                putExtra(Intent.EXTRA_TEXT, getString(R.string.share_message))
                type = "text/plain"
            }

            val shareIntent = Intent.createChooser(sendIntent, null)
            startActivity(shareIntent)
        }
        val supportButton = findViewById<ImageView>(R.id.support_button)


        supportButton.setOnClickListener {
            val emailIntent = Intent(Intent.ACTION_SENDTO).apply {
                data = Uri.parse("mailto:")
                putExtra(Intent.EXTRA_EMAIL, arrayOf("semenihinaanastasia6@gmail.com"))
                putExtra(Intent.EXTRA_SUBJECT, getString(R.string.email_subject))
                putExtra(Intent.EXTRA_TEXT, getString(R.string.email_body))
            }

            startActivity(emailIntent)
        }
        val agreementButton = findViewById<LinearLayout>(R.id.agreement_button)


        agreementButton.setOnClickListener {
            val url = getString(R.string.agreement_url)
            val intent = Intent(Intent.ACTION_VIEW, Uri.parse(url))
            startActivity(intent)
        }
    }
}


