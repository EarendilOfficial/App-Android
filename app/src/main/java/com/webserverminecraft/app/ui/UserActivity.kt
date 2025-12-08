package com.webserverminecraft.app.ui

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.webserverminecraft.app.R
import com.webserverminecraft.app.network.Api
import com.webserverminecraft.app.network.UserUpdateRequest
import kotlinx.coroutines.launch

class UserActivity : AppCompatActivity() {

    private lateinit var tvUsername: TextView
    private lateinit var etMail: EditText
    private lateinit var tvMcAccount: TextView
    private lateinit var etNewPassword: EditText
    private lateinit var btnSave: Button
    private lateinit var btnLogout: Button    // <-- NUEVO

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_user_profile)

        tvUsername = findViewById(R.id.tvUsername)
        etMail = findViewById(R.id.etMail)
        tvMcAccount = findViewById(R.id.tvMcAccount)
        etNewPassword = findViewById(R.id.etNewPassword)
        btnSave = findViewById(R.id.btnSaveProfile)
        btnLogout = findViewById(R.id.btnLogout)   // <-- NUEVO

        btnSave.setOnClickListener { saveProfile() }

        // Cerrar sesión: regresar a LoginActivity
        btnLogout.setOnClickListener {
            startActivity(Intent(this, LoginActivity::class.java))
            finishAffinity() // cierra todas las activities abiertas
        }

        loadProfile()
    }

    private fun loadProfile() {
        lifecycleScope.launch {
            try {
                val res = Api.service.getUserProfile()
                if (res.isSuccessful) {
                    val body = res.body()
                    if (body?.succesful == true && body.user != null) {
                        val u = body.user
                        tvUsername.text = u.username ?: ""
                        etMail.setText(u.mail ?: "")
                        tvMcAccount.text = u.mcAccount ?: ""
                    } else {
                        Toast.makeText(
                            this@UserActivity,
                            body?.reason ?: "No se pudo cargar el perfil",
                            Toast.LENGTH_LONG
                        ).show()
                    }
                } else {
                    Toast.makeText(
                        this@UserActivity,
                        "Error al cargar perfil: ${res.code()}",
                        Toast.LENGTH_LONG
                    ).show()
                }
            } catch (e: Exception) {
                e.printStackTrace()
                Toast.makeText(
                    this@UserActivity,
                    "Error de conexión al cargar perfil",
                    Toast.LENGTH_LONG
                ).show()
            }
        }
    }

    private fun saveProfile() {
        val newMail = etMail.text.toString().trim()
        val newPass = etNewPassword.text.toString().trim()

        val request = UserUpdateRequest(
            mail = newMail.ifEmpty { null },
            password = newPass.ifEmpty { null }
        )

        lifecycleScope.launch {
            try {
                val res = Api.service.updateUserProfile(request)
                if (res.isSuccessful) {
                    val body = res.body()
                    if (body?.succesful == true) {
                        Toast.makeText(
                            this@UserActivity,
                            body.message ?: "Perfil actualizado",
                            Toast.LENGTH_LONG
                        ).show()
                        etNewPassword.setText("")
                    } else {
                        Toast.makeText(
                            this@UserActivity,
                            body?.reason ?: "No se pudo actualizar el perfil",
                            Toast.LENGTH_LONG
                        ).show()
                    }
                } else {
                    Toast.makeText(
                        this@UserActivity,
                        "Error al actualizar perfil: ${res.code()}",
                        Toast.LENGTH_LONG
                    ).show()
                }
            } catch (e: Exception) {
                e.printStackTrace()
                Toast.makeText(
                    this@UserActivity,
                    "Error de conexión al actualizar perfil",
                    Toast.LENGTH_LONG
                ).show()
            }
        }
    }
}
