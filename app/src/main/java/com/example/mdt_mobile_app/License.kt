package com.example.mdt_mobile_app

import android.content.Intent
import android.os.Build
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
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

class License : AppCompatActivity() {
    lateinit var addTicket : Button
    lateinit var notifvar : View
    lateinit var license_Content : LinearLayout

//    search licens

    lateinit var searchLicense : TextView
    lateinit var searchLicenseBtn : Button

//    ticket Search
    lateinit var searchTicket : EditText
    lateinit var searchTicketBtn : Button

//    License Status
    lateinit var licenseStat : TextView
    lateinit var licenseNum : TextView
    lateinit var licenseType : TextView
    lateinit var issuedDate : TextView
    lateinit var expiryDate : TextView

//    Personal Info
    lateinit var firstName : TextView
    lateinit var middleName : TextView
    lateinit var lastName : TextView
    lateinit var dateOfBirth : TextView
    lateinit var sex : TextView
    lateinit var address : TextView
    lateinit var nationality : TextView
    lateinit var personHeight : TextView
    lateinit var personWeight : TextView
    lateinit var eyeColor : TextView

//    Table
    lateinit var referenceNumberTicketHistory : TextView
    lateinit var placeTicketHistory : TextView
    lateinit var statsTicketHistory : TextView


    @Override
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.drivers_license_lookup)

        window.navigationBarColor = ContextCompat.getColor(this, R.color.background_color)
        val insetsController = WindowInsetsControllerCompat(window, window.decorView)
        insetsController.isAppearanceLightNavigationBars = true

        addTicket = findViewById(R.id.AddTicket)
        notifvar = findViewById(R.id.notifvar)
        license_Content = findViewById(R.id.license_Content)

//        searh
        searchLicense = findViewById(R.id.searchLicense)
        searchLicenseBtn  = findViewById(R.id.FindLicense)

//        search ticket
        searchTicket = findViewById(R.id.TicketSearchHolder)
        searchTicketBtn =findViewById(R.id.searchTicket)

//    license Status
        licenseStat = findViewById(R.id.LicenseStatus)
        licenseNum = findViewById(R.id.LicenseNum)
        licenseType = findViewById(R.id.LicenseType)
        issuedDate = findViewById(R.id.IssuedDate)
        expiryDate = findViewById(R.id.ExpiryDate)

//   Personal Info
        firstName = findViewById(R.id.FirstName)
        middleName = findViewById(R.id.MiddleName)
        lastName = findViewById(R.id.LastName)
        dateOfBirth = findViewById(R.id.Date_Of_Birth)
        sex = findViewById(R.id.Sex)
        address = findViewById(R.id.Address)
        nationality = findViewById(R.id.Nationality)
        personHeight = findViewById(R.id.Height)
        personWeight = findViewById(R.id.Weight)
        eyeColor = findViewById(R.id.EyeColor)

//        Table
        referenceNumberTicketHistory = findViewById(R.id.ReferenceNoTicketHistory)
        placeTicketHistory = findViewById(R.id.PlaceTicketHistory)
        statsTicketHistory = findViewById(R.id.StatusTicketHistory)

        val header = findViewById<View>(R.id.header)
        val burger = header.findViewById<ImageButton>(R.id.burgerMenu)
        val menu = header.findViewById<NavigationView>(R.id.sideMenu)
        val bg = header.findViewById<View>(R.id.Bg)

//        PRINTING THE CONTENT IN SEARCH
        val receivedText = intent.getStringExtra("KEY")
        searchLicense.text = receivedText


        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.vehicle_lookup)) { v, insets ->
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

        burger.setOnClickListener {
            Burger.toggleMenu(menu, burger,  bg)
        }
        bg.setOnClickListener {
            Burger.closeMenu(menu, bg)
        }

        InsideDrawersHelper.setup(this)

        addTicket.setOnClickListener(object : View.OnClickListener{
            @Override
            override fun onClick(view: View?){
                val intent = Intent(this@License , AddTicket ::class.java )
                overridePendingTransition(R.anim.pop_in, R.anim.pop_out)
                startActivity(intent)
                overridePendingTransition(0, 0)
            }
        })
//        animation
        license_Content.post {
            license_Content.startAnimation(
                AnimationUtils.loadAnimation(this, R.anim.pop_in)
            )
        }

        //        for press back animation
        onBackPressedDispatcher.addCallback(this, object : androidx.activity.OnBackPressedCallback(true) {
            override fun handleOnBackPressed() {

                val intent = Intent(this@License, MainActivity::class.java)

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

        searchLicenseBtn.setOnClickListener(object : View.OnClickListener {
            override fun onClick(v: View?) {
                val intent = Intent(this@License, Scanner::class.java)
                intent.putExtra("SCAN_MODE","LICENSE")
                startActivity(intent)
                overridePendingTransition(0, 0)
                finish()
            }
        })

    }

}