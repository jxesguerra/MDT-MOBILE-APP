package com.example.mdt_mobile_app

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.FrameLayout
import android.widget.ImageButton
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.WindowInsetsControllerCompat
import androidx.core.view.updateLayoutParams
import com.google.android.material.navigation.NavigationView

class History_table : AppCompatActivity() {

    lateinit var notifvar: View

    lateinit var referencenum : TextView
    lateinit var place : TextView
    lateinit var date : TextView
    lateinit var  overlay_GenTicket_History : FrameLayout
    lateinit var extGenViewTicketHistory : Button

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.table_history)

        notifvar = findViewById(R.id.notifvar)

        overlay_GenTicket_History = findViewById(R.id.OverlaygenTicketHistory)
        referencenum = findViewById(R.id.ReferenceNo)
        place = findViewById(R.id.Place)
        date = findViewById(R.id.Date)
        extGenViewTicketHistory = findViewById(R.id.ExitGenViolationView)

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
        window.navigationBarColor = ContextCompat.getColor(this, R.color.background_color)
        val insetsController = WindowInsetsControllerCompat(window, window.decorView)
        insetsController.isAppearanceLightNavigationBars = true

        referencenum.setOnClickListener {
            overlay_GenTicket_History.visibility = View.VISIBLE
        }
        extGenViewTicketHistory.setOnClickListener {
            overlay_GenTicket_History.visibility = View.GONE
        }
    }
}