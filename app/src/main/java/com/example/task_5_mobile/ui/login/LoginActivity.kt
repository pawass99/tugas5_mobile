package com.example.task_5_mobile.ui.login

import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.example.task_5_mobile.data.api.RetrofitClient
import com.example.task_5_mobile.data.model.LoginRequest
import com.example.task_5_mobile.data.session.SessionManager
import com.example.task_5_mobile.databinding.ActivityLoginBinding
import com.example.task_5_mobile.ui.pasien.PasienActivity
import kotlinx.coroutines.launch

class LoginActivity : AppCompatActivity() {
    private lateinit var binding: ActivityLoginBinding
    private lateinit var sessionManager: SessionManager

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityLoginBinding.inflate(layoutInflater)
        setContentView(binding.root)

        sessionManager = SessionManager(this)
        if (sessionManager.isLoggedIn()) {
            openPasienActivity()
            return
        }

        binding.btnLogin.setOnClickListener {
            login()
        }
    }

    private fun login() {
        val email = binding.etEmail.text.toString().trim()
        val password = binding.etPassword.text.toString().trim()

        binding.tvError.visibility = View.GONE
        binding.etEmail.error = null
        binding.etPassword.error = null

        if (email.isEmpty()) {
            binding.etEmail.error = "Email wajib diisi"
            binding.etEmail.requestFocus()
            return
        }

        if (password.isEmpty()) {
            binding.etPassword.error = "Password wajib diisi"
            binding.etPassword.requestFocus()
            return
        }

        setLoading(true)
        lifecycleScope.launch {
            try {
                val response = RetrofitClient.apiService.login(LoginRequest(email, password))
                val body = response.body()

                if (response.isSuccessful && body?.success == true) {
                    val token = body.data?.token.orEmpty()
                    val userName = body.data?.user?.name.orEmpty()

                    if (token.isNotBlank()) {
                        sessionManager.saveSession(token, userName)
                        openPasienActivity()
                    } else {
                        showError("Token login tidak ditemukan")
                    }
                } else {
                    showError(body?.message ?: "Login gagal. Periksa email dan password.")
                }
            } catch (e: Exception) {
                showError("Terjadi kesalahan: ${e.localizedMessage ?: "Tidak dapat terhubung ke server"}")
            } finally {
                setLoading(false)
            }
        }
    }

    private fun setLoading(isLoading: Boolean) {
        binding.progressBar.visibility = if (isLoading) View.VISIBLE else View.GONE
        binding.btnLogin.isEnabled = !isLoading
        binding.etEmail.isEnabled = !isLoading
        binding.etPassword.isEnabled = !isLoading
    }

    private fun showError(message: String) {
        binding.tvError.text = message
        binding.tvError.visibility = View.VISIBLE
    }

    private fun openPasienActivity() {
        startActivity(Intent(this, PasienActivity::class.java))
        finish()
    }
}
