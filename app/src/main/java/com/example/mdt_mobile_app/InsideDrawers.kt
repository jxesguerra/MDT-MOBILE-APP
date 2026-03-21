package com.example.mdt_mobile_app

import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.updateLayoutParams

class InsideDrawers : AppCompatActivity() {
    lateinit var notifvar: View

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.drawer_buttons)

        notifvar = findViewById(R.id.notifvar)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.drawer_buttons)) { v, insets ->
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
    }
}