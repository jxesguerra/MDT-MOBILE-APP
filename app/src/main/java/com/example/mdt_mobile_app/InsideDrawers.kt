package com.example.mdt_mobile_app

import android.content.Intent
import android.widget.Button
import android.widget.LinearLayout
import androidx.appcompat.app.AppCompatActivity

object InsideDrawersHelper {   // new name

    fun setup(activity: AppCompatActivity) {
        val logout = activity.findViewById<Button>(R.id.btnLogout)
        val homeBtn = activity.findViewById<LinearLayout>(R.id.Home)

        logout?.setOnClickListener {
            val intent = Intent(activity, LoginPage::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
            activity.startActivity(intent)
        }

        homeBtn?.setOnClickListener {
            val intent = Intent(activity, MainActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
            activity.startActivity(intent)
        }
    }
}