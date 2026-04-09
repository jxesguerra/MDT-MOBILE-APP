package com.example.mdt_mobile_app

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

class Settings : AppCompatActivity(), AdapterView.OnItemSelectedListener {
   lateinit var notifvar : View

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
                0
            )

            notifvar.updateLayoutParams {
                height = systemBars.top
            }
            insets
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
