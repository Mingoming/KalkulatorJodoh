package com.example.kalkulatorjodoh

import android.os.Bundle
import android.widget.EditText
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    lateinit var nama1 : EditText
    lateinit var nama2 : EditText
    lateinit var btnCek : Button
    lateinit var tvNama : TextView
    lateinit var tvPersentase : TextView
    lateinit var tvFeedback : TextView



    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        nama1 = findViewById(R.id.nama1)
        nama2 = findViewById(R.id.nama2)
        btnCek = findViewById(R.id.btnCek)
        tvNama = findViewById(R.id.nama)
        tvPersentase = findViewById(R.id.persentase)
        tvFeedback = findViewById(R.id.feedback)

        btnCek.setOnClickListener {
            hitungCocok()
        }
    }
    private fun hitungCocok() {
        val nama1 = nama1.text.toString().trim()
        val nama2 = nama2.text.toString().trim()

        if (nama1.isEmpty() || nama2.isEmpty()) {
            tvNama.text = ""
            tvPersentase.text = ""
            tvFeedback.text = "Ini jodohnya hilang apa gimana?"
            return
        }

        val persen = kalkulatorJodoh(nama1, nama2)

        tvNama.text = "$nama1 & $nama2"
        tvPersentase.text = "$persen%"
        tvFeedback.text = komentar(persen)
    }

    private fun kalkulatorJodoh(nama1 : String, nama2 : String): Int{
        return (nama1.lowercase().sumOf {it.code} * nama2.lowercase().sumOf {it.code}) % 101
    }

    private fun komentar(persen: Int): String = when {
        persen >= 90 -> "Gas nikah DETIK INI! Udah cocok banget inimah!"
        persen >= 70 ->"Cocok sih, tapi perlu nunggu waktu yang tepat."
        persen >= 50 -> "Ini sih 50/50 ya, coba diajak jalan dulu aja."
        persen >= 30 -> "Kayaknya butuh effort lebih deh buat dapetin hatinya."
        persen >= 10 -> "Mending temenan sih kalo begini."
        else -> "Mohon maaf ini mah yak, dideketin pun gamungkin."
    }
}