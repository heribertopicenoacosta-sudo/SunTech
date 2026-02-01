package com.suntechh.app

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.bottomnavigation.BottomNavigationView

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val bottomNav = findViewById<BottomNavigationView>(R.id.bottomNav)

        bottomNav.setOnItemSelectedListener { item ->
            when (item.itemId) {

                R.id.nav_home -> {
                    // Estamos en inicio
                    true
                }

                R.id.nav_stats -> {
                    Toast.makeText(this, "Datos: Próximamente", Toast.LENGTH_SHORT).show()
                    true
                }

                R.id.nav_alerts -> {
                    Toast.makeText(this, "No hay alertas", Toast.LENGTH_SHORT).show()
                    true
                }

                R.id.nav_settings -> {
                    // AQUÍ ESTÁ LA MAGIA PARA IR A AJUSTES
                    val intent = Intent(this, SettingsActivity::class.java)
                    startActivity(intent)
                    true
                }

                R.id.nav_profile -> {
                    // AQUÍ ESTÁ LA MAGIA PARA IR A PERFIL
                    val intent = Intent(this, ProfileActivity::class.java)
                    startActivity(intent)
                    true
                }

                else -> false
            }
        }
    }
}