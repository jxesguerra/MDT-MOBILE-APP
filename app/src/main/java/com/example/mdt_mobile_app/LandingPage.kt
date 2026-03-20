package com.example.mdt_mobile_app

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity


class LandingPage : AppCompatActivity() {

    lateinit var btn1: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.landing_page)

        btn1 = findViewById(R.id.btn1)

        btn1.setOnClickListener(object : View.OnClickListener {
            override fun onClick(v: View?) {
                val intent = Intent(this@LandingPage, LoginPage::class.java)
                startActivity(intent)
            }
        })
    }
}