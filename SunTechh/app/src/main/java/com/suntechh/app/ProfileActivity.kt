package com.suntechh.app

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.imageview.ShapeableImageView
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.UserProfileChangeRequest

class ProfileActivity : AppCompatActivity() {

    private lateinit var auth: FirebaseAuth

    private var tvName: TextView? = null
    private var tvJob: TextView? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_profile)

        auth = FirebaseAuth.getInstance()
        val user = auth.currentUser

        if (user == null) {
            goToLogin()
            return
        }

        // Binding
        tvName = findViewById(R.id.profileName)
        tvJob = findViewById(R.id.textJob)
        val tvEmail = findViewById<TextView>(R.id.profileEmail)
        val imgProfile = findViewById<ShapeableImageView>(R.id.profileImage)
        val btnEditInfo = findViewById<TextView>(R.id.btnEditInfo)
        val btnLogout = findViewById<TextView>(R.id.btnLogout)

        // Seguridad
        if (tvName == null || tvJob == null) {
            Toast.makeText(this, "Error al cargar diseño XML", Toast.LENGTH_LONG).show()
            return
        }

        // Cargar datos de Firebase
        tvName?.text = user.displayName ?: "Usuario"
        tvEmail?.text = user.email ?: ""
        imgProfile?.setImageResource(R.drawable.ic_person)

        // Cargar puesto guardado
        val sharedPref = getSharedPreferences("UserProfile", Context.MODE_PRIVATE)
        val savedJob = sharedPref.getString("job_title", "Estudiante TSU")
        tvJob?.text = savedJob

        // Editar info
        btnEditInfo?.setOnClickListener { showEditDialog() }

        // Logout
        btnLogout?.setOnClickListener {
            auth.signOut()
            goToLogin()
        }
    }

    private fun showEditDialog() {
        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(50, 40, 50, 10)
        }

        val inputName = EditText(this).apply {
            hint = "Nombre completo"
            setText(tvName?.text)
        }

        val inputJob = EditText(this).apply {
            hint = "Puesto"
            setText(tvJob?.text)
            val params = LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
            )
            params.topMargin = 30
            layoutParams = params
        }

        layout.addView(inputName)
        layout.addView(inputJob)

        AlertDialog.Builder(this)
            .setTitle("Editar Información")
            .setView(layout)
            .setPositiveButton("Guardar") { _, _ ->
                val newName = inputName.text.toString()
                val newJob = inputJob.text.toString()
                if (newName.isNotEmpty() && newJob.isNotEmpty()) {
                    saveChanges(newName, newJob)
                }
            }
            .setNegativeButton("Cancelar", null)
            .show()
    }

    private fun saveChanges(newName: String, newJob: String) {
        val user = auth.currentUser ?: return

        val updates = UserProfileChangeRequest.Builder()
            .setDisplayName(newName)
            .build()

        user.updateProfile(updates).addOnCompleteListener {
            if (it.isSuccessful) {

                tvName?.text = newName
                tvJob?.text = newJob

                val sharedPref = getSharedPreferences("UserProfile", Context.MODE_PRIVATE)
                sharedPref.edit().putString("job_title", newJob).apply()

                Toast.makeText(this, "Información actualizada", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(this, "Error al guardar", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun goToLogin() {
        val intent = Intent(this, LoginActivity::class.java)
        intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
        startActivity(intent)
        finish()
    }
}
