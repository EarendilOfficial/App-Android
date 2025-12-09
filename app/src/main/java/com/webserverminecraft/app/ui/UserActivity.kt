package com.webserverminecraft.app.ui

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.webserverminecraft.app.R
import com.webserverminecraft.app.ui.login.LoginActivity

class UserActivity : AppCompatActivity() {

    private lateinit var tvUsername: TextView
    private lateinit var etMail: EditText
    private lateinit var tvMcAccount: TextView
    private lateinit var etNewPassword: EditText
    private lateinit var btnSave: Button
    private lateinit var btnLogout: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_user_profile)

        tvUsername   = findViewById(R.id.tvUsername)
        etMail       = findViewById(R.id.etMail)
        tvMcAccount  = findViewById(R.id.tvMcAccount)
        etNewPassword = findViewById(R.id.etNewPassword)
        btnSave      = findViewById(R.id.btnSaveProfile)
        btnLogout    = findViewById(R.id.btnLogout)

        // Cargar datos locales del usuario
        loadProfileFromPrefs()

        // Guardar cambios (solo local)
        btnSave.setOnClickListener {
            saveProfileToPrefs()
        }

        // Cerrar sesión: regresar a LoginActivity y limpiar backstack
        btnLogout.setOnClickListener {
            val intent = Intent(this, LoginActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
            startActivity(intent)
            finish()
        }
    }

    private fun loadProfileFromPrefs() {
        val prefs = getSharedPreferences("session_prefs", MODE_PRIVATE)

        val username = prefs.getString("username", "") ?: ""
        val email    = prefs.getString("email", "") ?: ""
        val mcAcc    = prefs.getString("mcAccount", username) ?: username

        tvUsername.text = username
        etMail.setText(email)
        tvMcAccount.text = mcAcc
    }

    private fun saveProfileToPrefs() {
        val newMail = etMail.text.toString().trim()
        val newPass = etNewPassword.text.toString().trim()

        val prefs = getSharedPreferences("session_prefs", MODE_PRIVATE)
        prefs.edit()
            .putString("email", newMail)
            // si quieres guardar también una "contraseña local" (solo visual)
            .putString("localPassword", newPass)
            .apply()

        Toast.makeText(this, "Perfil actualizado (guardado local)", Toast.LENGTH_LONG).show()
        etNewPassword.setText("")
    }
}
