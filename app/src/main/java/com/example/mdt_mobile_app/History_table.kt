package com.example.mdt_mobile_app

import android.content.Intent
import android.os.Build
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.FrameLayout
import android.widget.ImageButton
import android.widget.LinearLayout
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.WindowInsetsControllerCompat
import androidx.core.view.updateLayoutParams
import com.google.android.material.navigation.NavigationView
import android.view.animation.AnimationUtils

class History_table : AppCompatActivity() {

    lateinit var notifvar: View
    lateinit var tableHistory_Content : LinearLayout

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

        tableHistory_Content = findViewById(R.id.tablehistory_Content)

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
                systemBars.bottom
            )

            notifvar.updateLayoutParams {
                height = systemBars.top
            }
            WindowInsetsCompat.CONSUMED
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

        //        for press back animation
        onBackPressedDispatcher.addCallback(this, object : androidx.activity.OnBackPressedCallback(true) {
            override fun handleOnBackPressed() {

                val intent = Intent(this@History_table, MainActivity::class.java)

                intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_SINGLE_TOP

                startActivity(intent)
                finish()

                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.UPSIDE_DOWN_CAKE) {
                    overrideActivityTransition(OVERRIDE_TRANSITION_CLOSE, 0, 0)
                } else {
                    @Suppress("DEPRECATION")
                    overridePendingTransition(0, 0)
                }
            }
        })
//        animation

        tableHistory_Content.post {
            tableHistory_Content.startAnimation(
                AnimationUtils.loadAnimation(this, R.anim.pop_in)
            )
        }
    }
}