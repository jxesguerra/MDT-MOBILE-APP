package com.example.mdt_mobile_app

import android.content.Intent
import android.os.Build
import android.os.Bundle
import android.view.View
import android.view.ViewGroup
import android.widget.AdapterView
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.FrameLayout
import android.widget.ImageButton
import android.widget.Spinner
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.WindowInsetsControllerCompat
import androidx.core.view.updateLayoutParams
import androidx.transition.Visibility
import com.google.android.material.navigation.NavigationView
import kotlin.random.Random
import android.view.animation.AnimationUtils
import android.widget.LinearLayout

class Settings : AppCompatActivity(), AdapterView.OnItemSelectedListener {
   lateinit var notifvar : View

   lateinit var setting_Content : LinearLayout

   lateinit var submittedOverlay : FrameLayout
   lateinit var submissionDoneBtn : Button
   lateinit var submissionCloseBtn : Button
   lateinit var submittedTicketBtn : Button

    @Override
    override fun onCreate(savedInstanceState:Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.settings)

        window.navigationBarColor = ContextCompat.getColor(this, R.color.background_color)
        val insetsController = WindowInsetsControllerCompat(window, window.decorView)
        insetsController.isAppearanceLightNavigationBars = true

        notifvar = findViewById(R.id.notifvar)

        setting_Content = findViewById(R.id.setting_Content)

        submittedTicketBtn = findViewById(R.id.SubmitedTicketBtn)
        submittedOverlay = findViewById(R.id.OverlayTicketSubmissionSent)
        submissionDoneBtn = findViewById(R.id.doneTicketSubmission)
        submissionCloseBtn = findViewById(R.id.TicketSubmissionclose)

        val header = findViewById<View>(R.id.header)
        val burger = header.findViewById<ImageButton>(R.id.burgerMenu)
        val menu = header.findViewById<NavigationView>(R.id.sideMenu)
        val bg = header.findViewById<View>(R.id.Bg)


        burger.setOnClickListener {
            Burger.toggleMenu(menu, burger,  bg)
        }
        bg.setOnClickListener {
            Burger.closeMenu(menu, bg)
        }

        InsideDrawersHelper.setup(this)

//        for drop down in settings
        val spinner = findViewById<Spinner>(R.id.Settingsspinner)
        val arrayAdapter = object : ArrayAdapter<String>(
            this,
            android.R.layout.simple_spinner_item,
            resources.getStringArray(R.array.Setting_array)
        ) {

            override fun isEnabled(position: Int): Boolean {
                return position != 0
            }

            override fun getView(position: Int, convertView: View?, parent: ViewGroup): View {
                val view = super.getView(position, convertView, parent)
                val textView = view as TextView

                if (position == 0) {
                    textView.setTextColor(ContextCompat.getColor(context, android.R.color.darker_gray))
                }

                return view
            }
        }

        arrayAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spinner.adapter = arrayAdapter
        spinner.onItemSelectedListener = this
        arrayAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spinner.adapter = arrayAdapter
        spinner.onItemSelectedListener = this


        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.settings)) { v, insets ->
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

        submittedTicketBtn.setOnClickListener {
            submittedOverlay.visibility = View.VISIBLE
        }
        submissionDoneBtn.setOnClickListener {
            submittedOverlay.visibility = View.GONE
        }

        submissionCloseBtn.setOnClickListener {
            submittedOverlay.visibility = View.GONE
        }
// animation
       setting_Content.post {
            setting_Content.startAnimation(
                AnimationUtils.loadAnimation(this, R.anim.pop_in)
            )
        }

        //        for press back animation
        onBackPressedDispatcher.addCallback(this, object : androidx.activity.OnBackPressedCallback(true) {
            override fun handleOnBackPressed() {

                    val intent = Intent(this@Settings, MainActivity::class.java)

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

    }


    override fun onItemSelected(
        adapterView: AdapterView<*>?,
        view: View?,
        position: Int,
        id: Long
    ) {
        if (position == 0) return
        val text = adapterView?.getItemAtPosition(position).toString()
    }

    override fun onNothingSelected(p0: AdapterView<*>?) {
    }


}
