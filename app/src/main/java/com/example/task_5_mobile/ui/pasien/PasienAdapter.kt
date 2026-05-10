package com.example.task_5_mobile.ui.pasien

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.task_5_mobile.data.model.Pasien
import com.example.task_5_mobile.databinding.ItemPasienBinding

class PasienAdapter : RecyclerView.Adapter<PasienAdapter.PasienViewHolder>() {
    private val items = mutableListOf<Pasien>()

    fun setData(data: List<Pasien>) {
        items.clear()
        items.addAll(data)
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PasienViewHolder {
        val binding = ItemPasienBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return PasienViewHolder(binding)
    }

    override fun onBindViewHolder(holder: PasienViewHolder, position: Int) {
        holder.bind(items[position])
    }

    override fun getItemCount(): Int = items.size

    class PasienViewHolder(
        private val binding: ItemPasienBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(pasien: Pasien) {
            binding.tvNama.text = pasien.nama
            binding.tvTanggalLahir.text = "Tanggal Lahir: ${pasien.tanggalLahir}"
            binding.tvJenisKelamin.text = "Jenis Kelamin: ${formatJenisKelamin(pasien.jenisKelamin)}"
            binding.tvAlamat.text = "Alamat: ${pasien.alamat}"
            binding.tvNoTelepon.text = "No. Telepon: ${pasien.noTelepon}"
        }

        private fun formatJenisKelamin(value: String): String {
            return when (value.uppercase()) {
                "L" -> "Laki-laki"
                "P" -> "Perempuan"
                else -> value
            }
        }
    }
}
