package com.example.task_5_mobile.ui.pasien

import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.task_5_mobile.data.api.RetrofitClient
import com.example.task_5_mobile.data.session.SessionManager
import com.example.task_5_mobile.databinding.ActivityPasienBinding
import com.example.task_5_mobile.ui.login.LoginActivity
import kotlinx.coroutines.launch

class PasienActivity : AppCompatActivity() {
    private lateinit var binding: ActivityPasienBinding
    private lateinit var sessionManager: SessionManager
    private val pasienAdapter = PasienAdapter()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityPasienBinding.inflate(layoutInflater)
        setContentView(binding.root)

        sessionManager = SessionManager(this)
        binding.tvUserName.text = "Halo, ${sessionManager.getUserName().ifBlank { "Pengguna" }}"
        binding.rvPasien.apply {
            layoutManager = LinearLayoutManager(this@PasienActivity)
            adapter = pasienAdapter
        }

        binding.btnRetry.setOnClickListener {
            loadPasien()
        }

        loadPasien()
    }

    private fun loadPasien() {
        val token = sessionManager.getToken()
        if (token.isNullOrBlank()) {
            sessionManager.clearSession()
            startActivity(Intent(this, LoginActivity::class.java))
            finish()
            return
        }

        setLoading(true)
        hideError()
        lifecycleScope.launch {
            try {
                val response = RetrofitClient.apiService.getPasien("Bearer $token")
                val body = response.body()

                if (response.isSuccessful && body?.success == true) {
                    pasienAdapter.setData(body.data)
                    binding.tvEmpty.visibility = if (body.data.isEmpty()) View.VISIBLE else View.GONE
                } else {
                    pasienAdapter.setData(emptyList())
                    showError(body?.message ?: "Gagal mengambil data pasien")
                }
            } catch (e: Exception) {
                pasienAdapter.setData(emptyList())
                showError("Terjadi kesalahan: ${e.localizedMessage ?: "Tidak dapat terhubung ke server"}")
            } finally {
                setLoading(false)
            }
        }
    }

    private fun setLoading(isLoading: Boolean) {
        binding.progressBar.visibility = if (isLoading) View.VISIBLE else View.GONE
        binding.rvPasien.visibility = if (isLoading) View.GONE else View.VISIBLE
        binding.btnRetry.isEnabled = !isLoading
    }

    private fun showError(message: String) {
        binding.tvEmpty.visibility = View.GONE
        binding.tvError.text = message
        binding.tvError.visibility = View.VISIBLE
        binding.btnRetry.visibility = View.VISIBLE
    }

    private fun hideError() {
        binding.tvError.visibility = View.GONE
        binding.btnRetry.visibility = View.GONE
        binding.tvEmpty.visibility = View.GONE
    }
}
