package com.example.mdt_mobile_app

import android.content.Intent
import android.widget.Button
import android.widget.LinearLayout
import androidx.appcompat.app.AppCompatActivity
import android.view.View

object InsideDrawersHelper {

    fun setup(activity: AppCompatActivity) {
        val logout = activity.findViewById<Button>(R.id.btnLogout)
        val homeBtn = activity.findViewById<LinearLayout>(R.id.Home)
        val violationHistoryBtn = activity.findViewById<Button>(R.id.btnViolationHistory)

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
        violationHistoryBtn?.setOnClickListener {
            val intent = Intent(activity, History_table::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
            activity.startActivity(intent)

        }
    }

}