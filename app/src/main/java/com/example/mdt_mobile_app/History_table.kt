package com.example.mdt_mobile_app

import android.os.Bundle
import android.view.View
import android.widget.ImageButton
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.updateLayoutParams
import com.google.android.material.navigation.NavigationView

class History_table : AppCompatActivity() {

    lateinit var notifvar: View

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.table_history)
        notifvar = findViewById(R.id.notifvar)
        val header = findViewById<View>(R.id.header)
        val burger = header.findViewById<ImageButton>(R.id.burgerMenu)
        val menu = header.findViewById<NavigationView>(R.id.sideMenu)
        val bg = header.findViewById<View>(R.id.Bg)

        burger.setOnClickListener {
            Burger.toggleMenu(menu, burger, bg)
        }
        bg.setOnClickListener {
            Burger.closeMenu(menu, bg)
        }

        InsideDrawersHelper.setup(this)

        // UI Padding Setup
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.historylayout)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(
                systemBars.left,
                0,
                systemBars.right,
                0
            )

            notifvar.updateLayoutParams {
                height = systemBars.top
            }
            insets
        }
    }
}