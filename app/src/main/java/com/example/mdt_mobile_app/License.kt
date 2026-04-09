package com.example.mdt_mobile_app

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.ImageButton
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.WindowInsetsControllerCompat
import androidx.core.view.updateLayoutParams
import com.google.android.material.navigation.NavigationView

class License : AppCompatActivity() {
    lateinit var addTicket : Button
    lateinit var notifvar : View

//    search licens

    lateinit var searchLicense : EditText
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


        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.vehicle_lookup)) { v, insets ->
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
            }
        })

    }

}