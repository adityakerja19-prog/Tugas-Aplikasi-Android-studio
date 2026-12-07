package com.example.kasirku

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {

    private var totalAkhir = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        Log.d("LIFECYCLE_KASIR", "MainActivity: onCreate")

        val rvProduk: RecyclerView = findViewById(R.id.rvProduk)
        val etNama: EditText = findViewById(R.id.etNamaBarang)
        val etHarga: EditText = findViewById(R.id.etHargaSatuan)
        val etJumlah: EditText = findViewById(R.id.etJumlahBeli)
        val btnHitung: Button = findViewById(R.id.btnHitung)
        val tvTotal: TextView = findViewById(R.id.tvHasilTotal)
        val btnStruk: Button = findViewById(R.id.btnCetakStruk)

        // Sesi 5: Setup RecyclerView
        val dataProduk = listOf(
            Produk("Buku Tulis", 5000),
            Produk("Pulpen Gel", 3000),
            Produk("Tas Ransel", 85000),
            Produk("Botol Minum", 25000)
        )

        rvProduk.layoutManager = LinearLayoutManager(this)
        rvProduk.adapter = ProdukAdapter(dataProduk) { produkTerpilih ->
            etNama.setText(produkTerpilih.nama)
            etHarga.setText(produkTerpilih.harga.toString())
            Toast.makeText(this, "${produkTerpilih.nama} dipilih", Toast.LENGTH_SHORT).show()
        }

        // Sesi 3: Event Handling & Logika Diskon
        btnHitung.setOnClickListener {
            val hargaStr = etHarga.text.toString()
            val jumlahStr = etJumlah.text.toString()

            if (hargaStr.isEmpty() || jumlahStr.isEmpty()) {
                Toast.makeText(this, "Harga dan jumlah wajib diisi!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val subtotal = hargaStr.toInt() * jumlahStr.toInt()
            val diskon = if (subtotal > 50000) (subtotal * 0.1).toInt() else 0
            totalAkhir = subtotal - diskon

            tvTotal.text = "Total Bayar: Rp $totalAkhir (Diskon: Rp $diskon)"
        }

        // Sesi 4: Explicit Intent ke StrukActivity
        btnStruk.setOnClickListener {
            if (totalAkhir == 0) {
                Toast.makeText(this, "Hitung total terlebih dahulu!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val intent = Intent(this, StrukActivity::class.java).apply {
                putExtra("EXTRA_NAMA", etNama.text.toString())
                putExtra("EXTRA_JUMLAH", etJumlah.text.toString())
                putExtra("EXTRA_TOTAL", totalAkhir)
            }
            startActivity(intent)
        }
    }

    override fun onResume() {
        super.onResume()
        Log.d("LIFECYCLE_KASIR", "MainActivity: onResume")
    }
}
