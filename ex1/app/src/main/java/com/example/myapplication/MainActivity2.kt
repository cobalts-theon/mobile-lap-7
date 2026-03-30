package com.example.myapplication

import android.os.Bundle
import android.view.View
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity2 : AppCompatActivity() {
    lateinit var tvShow: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main2)

        tvShow = findViewById<View>(R.id.tvShow) as TextView
        if (intent != null) {
            val data = intent.getStringExtra("MESSAGE")
            tvShow.text = "Hello $data"
        }
    }
}