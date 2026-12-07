package com.example.kasirku

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class StrukActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_struk)

        val tvIsiStruk: TextView = findViewById(R.id.tvIsiStruk)
        val btnBagikan: Button = findViewById(R.id.btnBagikanStruk)

        // Sesi 4: Menerima data dari Explicit Intent
        val nama = intent.getStringExtra("EXTRA_NAMA") ?: "-"
        val jumlah = intent.getStringExtra("EXTRA_JUMLAH") ?: "0"
        val total = intent.getIntExtra("EXTRA_TOTAL", 0)

        val teksStruk = """
            Toko KasirKu
            ------------------------
            Barang : $nama
            Jumlah : $jumlah pcs
            Total  : Rp $total
            ------------------------
            Terima kasih telah berbelanja!
        """.trimIndent()

        tvIsiStruk.text = teksStruk

        // Sesi 4: Implicit Intent untuk membagikan teks struk
        btnBagikan.setOnClickListener {
            val sendIntent = Intent().apply {
                action = Intent.ACTION_SEND
                putExtra(Intent.EXTRA_TEXT, teksStruk)
                type = "text/plain"
            }
            startActivity(Intent.createChooser(sendIntent, "Bagikan struk melalui:"))
        }
    }
}
