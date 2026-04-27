package com.example.mdt_mobile_app

import android.content.Intent
import android.media.MediaPlayer
import android.os.Handler
import android.os.Looper
import android.widget.Button
import android.widget.LinearLayout
import androidx.appcompat.app.AppCompatActivity
import android.view.View
import android.widget.FrameLayout
import android.widget.TextView

object InsideDrawersHelper {
    fun setup(activity: AppCompatActivity) {
        setupNavigation(activity)
        setupHeader(activity)
    }

    private fun setupHeader(activity: AppCompatActivity) {
        val header = activity.findViewById<View>(R.id.header)
        val prefs = activity.getSharedPreferences("com.example.mdt_mobile_app", AppCompatActivity.MODE_PRIVATE)
        val persistedName = prefs.getString("name", "")?.trim().orEmpty()

        if (SessionManager.officerName.isBlank() && persistedName.isNotBlank()) {
            SessionManager.officerName = persistedName
        }

        val displayName = SessionManager.officerName.ifBlank {
            if (persistedName.isNotBlank()) persistedName else "Officer"
        }

        header?.findViewById<TextView>(R.id.officerName)?.text = displayName
        header?.findViewById<TextView>(R.id.drawerOfficerName)?.text = displayName
    }

    private fun setupNavigation(activity: AppCompatActivity) {
        val logout = activity.findViewById<Button>(R.id.btnLogout)
        val homeBtn = activity.findViewById<LinearLayout>(R.id.Home)
        val violationHistoryBtn = activity.findViewById<Button>(R.id.btnViolationHistory)
        val settings = activity.findViewById<Button>(R.id.btnSettings)
        val plateNumBtn = activity.findViewById<Button>(R.id.btnPlateNumber)
        val licenseBtn =activity.findViewById<Button>(R.id.btnLicense)

        logout?.setOnClickListener {

            val logoutNotification = activity.findViewById<FrameLayout>(R.id.overlay_logout_notification)
            val mediaPlayer = MediaPlayer.create(activity, R.raw.notification_sound)
            mediaPlayer?.start()
            mediaPlayer?.setOnCompletionListener { it.release() }

            logoutNotification?.visibility = View.VISIBLE

            Handler(Looper.getMainLooper()).postDelayed({
                val prefs = activity.getSharedPreferences("com.example.mdt_mobile_app", AppCompatActivity.MODE_PRIVATE)
                prefs.edit().clear().apply()
                SessionManager.officerName = ""

                val intent = Intent(activity, LoginPage::class.java)
                intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
                activity.startActivity(intent)
                activity.finish()
            }, 1000)
        }

        homeBtn?.setOnClickListener {
            val intent = Intent(activity, MainActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
            activity.startActivity(intent)
            activity.overridePendingTransition(0, 0)
        }

        violationHistoryBtn?.setOnClickListener {
            val intent = Intent(activity, History_table::class.java)
            activity.startActivity(intent)
            activity.overridePendingTransition(0, 0)
        }

        settings?.setOnClickListener {
            val intent = Intent(activity, Settings::class.java)
            activity.startActivity(intent)
            activity.overridePendingTransition(0, 0)
        }
        plateNumBtn?.setOnClickListener {
            val intent = Intent(activity, Scanner::class.java)
            activity.startActivity(intent)
            activity.overridePendingTransition(0, 0)
        }

        licenseBtn?.setOnClickListener {
            val intent = Intent(activity, Scanner::class.java)
            activity.startActivity(intent)
            activity.overridePendingTransition(0, 0)
        }
    }


}