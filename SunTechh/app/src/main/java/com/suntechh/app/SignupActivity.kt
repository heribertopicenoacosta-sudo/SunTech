package com.suntechh.app

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.textfield.TextInputEditText
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore

class SignupActivity : AppCompatActivity() {

    private lateinit var auth: FirebaseAuth
    private lateinit var db: FirebaseFirestore

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_signup)

        auth = FirebaseAuth.getInstance()
        db = FirebaseFirestore.getInstance()

        val etName = findViewById<TextInputEditText>(R.id.editName)
        val etEmail = findViewById<TextInputEditText>(R.id.editEmailSignup)
        val etPassword = findViewById<TextInputEditText>(R.id.editPasswordSignup)
        val btnRegister = findViewById<Button>(R.id.buttonSignup)
        val tvLoginLink = findViewById<TextView>(R.id.textLinkToLogin)

        btnRegister.setOnClickListener {

            val name = etName.text.toString().trim()
            val email = etEmail.text.toString().trim()
            val password = etPassword.text.toString().trim()

            if (name.isEmpty() || email.isEmpty() || password.isEmpty()) {
                Toast.makeText(this, "Completa todos los campos", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // REGISTRO EN FIREBASE
            auth.createUserWithEmailAndPassword(email, password)
                .addOnSuccessListener {

                    val userId = auth.currentUser!!.uid

                    // GUARDAR DATOS EXTRA EN FIRESTORE
                    val data = hashMapOf(
                        "nombre" to name,
                        "email" to email,
                        "tipo" to "usuario",
                        "uid" to userId
                    )

                    db.collection("usuarios").document(userId)
                        .set(data)
                        .addOnSuccessListener {
                            Toast.makeText(this, "Cuenta creada con éxito", Toast.LENGTH_LONG).show()

                            // IR AL MAIN
                            startActivity(Intent(this, MainActivity::class.java))
                            finish()
                        }
                        .addOnFailureListener { e ->
                            Toast.makeText(this, "Error al guardar datos: ${e.message}", Toast.LENGTH_LONG).show()
                        }

                }
                .addOnFailureListener { error ->
                    Toast.makeText(this, "Error: ${error.message}", Toast.LENGTH_LONG).show()
                }
        }

        tvLoginLink.setOnClickListener {
            finish()
        }
    }
}