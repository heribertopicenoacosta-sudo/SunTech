package com.suntechh.app

import android.content.Context
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.app.AppCompatDelegate
import com.google.android.material.materialswitch.MaterialSwitch

class SettingsActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_settings)

        // Referencias
        val switchDark = findViewById<MaterialSwitch>(R.id.switchDarkMode)
        val btnWeb = findViewById<TextView>(R.id.btnOpenWeb)
        val btnContact = findViewById<TextView>(R.id.btnContact)
        val tvVersion = findViewById<TextView>(R.id.tvVersion)

        // 1. MODO OSCURO
        val sharedPref = getSharedPreferences("AppSettings", Context.MODE_PRIVATE)
        val isDarkMode = sharedPref.getBoolean("DARK_MODE", false)
        switchDark.isChecked = isDarkMode

        switchDark.setOnCheckedChangeListener { _, isChecked ->
            if (isChecked) {
                AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_YES)
            } else {
                AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO)
            }
            sharedPref.edit().putBoolean("DARK_MODE", isChecked).apply()
        }

        // 2. PORTAL UTSOE
        btnWeb.setOnClickListener {
            // Dirección oficial UTSOE
            val url = "http://www.utsoe.edu.mx/"
            val intent = Intent(Intent.ACTION_VIEW)
            intent.data = Uri.parse(url)
            startActivity(intent)
        }

        // 3. LLAMAR A LA UTSOE
        btnContact.setOnClickListener {
            // Número principal: (456) 64 3 71 80
            val numero = "4566437180"
            val intent = Intent(Intent.ACTION_DIAL)
            intent.data = Uri.parse("tel:$numero")
            startActivity(intent)
        }

        // 4. VERSIÓN
        try {
            val pInfo = packageManager.getPackageInfo(packageName, 0)
            tvVersion.text = "SunTech App v${pInfo.versionName}"
        } catch (e: Exception) {
            tvVersion.text = "Versión Beta"
        }
    }
}