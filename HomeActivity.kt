package com.example.a3119_login

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class HomeActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_home)

        val dataList = arrayListOf(
            Mahasiswa("Andi", "123456"),
            Mahasiswa("Budi", "654321"),
            Mahasiswa("Citra", "987654"),
            Mahasiswa("Dewi", "192837"),
            Mahasiswa("Eko", "564738"),
        )

        val rvMahasiswa: RecyclerView = findViewById(R.id.rv_mahasiswa)

        rvMahasiswa.layoutManager = GridLayoutManager(this, 2)

        val adapter = MahasiswaAdapter(dataList)

        rvMahasiswa.adapter = adapter

        }
    }
