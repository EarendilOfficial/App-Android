package com.webserverminecraft.app.ui.login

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
import com.webserverminecraft.app.network.LoginRequest
import com.webserverminecraft.app.network.LoginResponse
import com.webserverminecraft.app.ui.MainActivity
import kotlinx.coroutines.launch

class LoginActivity : AppCompatActivity() {

    private lateinit var etUsername: EditText
    private lateinit var etPassword: EditText
    private lateinit var tvStatus: TextView
    private lateinit var btnLogin: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        etUsername = findViewById(R.id.etUsername)
        etPassword = findViewById(R.id.etPassword)
        tvStatus   = findViewById(R.id.tvStatus)
        btnLogin   = findViewById(R.id.btnLogin)

        btnLogin.setOnClickListener {
            doLogin()
        }
    }

    private fun doLogin() {
        val user = etUsername.text.toString().trim()
        val pass = etPassword.text.toString()

        if (user.isEmpty() || pass.isEmpty()) {
            Toast.makeText(this, "Llena usuario y contraseña", Toast.LENGTH_SHORT).show()
            return
        }

        tvStatus.text = "Conectando..."

        lifecycleScope.launch {
            try {
                val response = Api.service.login(LoginRequest(user, pass))

                // 1) ¿El servidor respondió algo?
                if (!response.isSuccessful) {
                    tvStatus.text = "Error en el servidor: ${response.code()}"
                    return@launch
                }

                // 2) ¿El JSON venía con datos?
                val body: LoginResponse? = response.body()
                if (body == null) {
                    tvStatus.text = "Respuesta vacía del servidor"
                    return@launch
                }

                // 3) ¿El backend dijo que fue exitoso?
                if (body.succesful) {
                    tvStatus.text = "Login exitoso"

                    val intent = Intent(this@LoginActivity, MainActivity::class.java)
                    startActivity(intent)
                    finish()
                } else {
                    // Mensaje que VIENE del backend
                    tvStatus.text = body.reason ?: "Usuario o contraseña incorrectos"
                }

            } catch (e: Exception) {
                tvStatus.text = "Error de conexión: ${e.localizedMessage}"
            }
        }
    }
}