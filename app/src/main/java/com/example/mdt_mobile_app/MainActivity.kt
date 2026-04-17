package com.example.mdt_mobile_app

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.view.animation.AnimationUtils
import android.widget.FrameLayout
import android.widget.ImageButton
import android.widget.LinearLayout
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity

import androidx.core.content.ContextCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.WindowInsetsControllerCompat
import androidx.core.view.updateLayoutParams
import androidx.drawerlayout.widget.DrawerLayout
import com.google.android.material.navigation.NavigationView
import android.content.SharedPreferences

class MainActivity : AppCompatActivity() {
    private lateinit var sharedPreferences: SharedPreferences

    private lateinit var plateNum : LinearLayout

    private lateinit var license : LinearLayout

    private lateinit var notifvar : View

    private lateinit var main_Content : LinearLayout

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        window.navigationBarColor = ContextCompat.getColor(this, R.color.background_color)
        val insetsController = WindowInsetsControllerCompat(window, window.decorView)
        insetsController.isAppearanceLightNavigationBars = true

        setContentView(R.layout.activity_main)

        sharedPreferences = getSharedPreferences("com.example.mdt_mobile_app", MODE_PRIVATE)

        if(sharedPreferences.getString("loginStatus", "false").equals("false")){
            startActivity(Intent(applicationContext, LoginPage::class.java))
            finish()
        }

        plateNum = findViewById(R.id.plateBtn)
        license = findViewById(R.id.licenseBtn)
        notifvar = findViewById(R.id.notifvar)
        main_Content = findViewById(R.id.main_Content)

        val header = findViewById<View>(R.id.header)
        val burger = header.findViewById<ImageButton>(R.id.burgerMenu)
        val menu = header.findViewById<NavigationView>(R.id.sideMenu)
        val bg = header.findViewById<View>(R.id.Bg)

//        way to override the officer name
        SessionManager.officerName = "overwrite officer name"

        InsideDrawersHelper.setup(this)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.activitymain)) { v, insets ->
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
            insets
        }


        burger.setOnClickListener {
            Burger.toggleMenu(menu, burger,  bg)
        }
        bg.setOnClickListener {
            Burger.closeMenu(menu, bg)
        }

        plateNum.setOnClickListener(object : View.OnClickListener {
            override fun onClick(v: View?) {
                val intent = Intent(this@MainActivity, Scanner::class.java)
                intent.putExtra("SCAN_MODE","PLATE")
                startActivity(intent)
                overridePendingTransition(0, 0)
            }
        })
        license.setOnClickListener(object : View.OnClickListener {
            override fun onClick(v: View?) {
                val intent = Intent(this@MainActivity, Scanner::class.java)
                intent.putExtra("SCAN_MODE","LICENSE")
                startActivity(intent)
                overridePendingTransition(0, 0)
            }
        })

        //        animation

        main_Content.post {
            main_Content.startAnimation(
                AnimationUtils.loadAnimation(this, R.anim.pop_in)
            )
        }

    }
}