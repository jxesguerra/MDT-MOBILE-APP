package com.example.mdt_mobile_app
import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.WindowInsetsControllerCompat
import kotlin.jvm.java
import androidx.core.view.updateLayoutParams


class LandingPage : AppCompatActivity() {

    lateinit var btn1: Button
    lateinit var notifvar: View


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.landing_page)
        btn1 = findViewById(R.id.btn1)
        notifvar = findViewById(R.id.notifvar)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(
                systemBars.left,
                0,
                systemBars.right,
                systemBars.bottom
            )
            notifvar.updateLayoutParams{
                height = systemBars.top

            }

            WindowInsetsCompat.CONSUMED
        }



        btn1.setOnClickListener(object : View.OnClickListener {
            override fun onClick(v: View?) {
                val intent = Intent(this@LandingPage, LoginPage::class.java)
                overridePendingTransition(R.anim.pop_in, R.anim.pop_out)
                startActivity(intent)
            }
        })

        window.navigationBarColor = ContextCompat.getColor(this, R.color.background_color)
        val insetsController = WindowInsetsControllerCompat(window, window.decorView)
        insetsController.isAppearanceLightNavigationBars = true

    }
}