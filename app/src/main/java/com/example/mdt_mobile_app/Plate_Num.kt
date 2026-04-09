package com.example.mdt_mobile_app;

import android.content.Intent
import android.os.Bundle;
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.updateLayoutParams
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.ImageButton
import android.widget.TextView
import androidx.core.content.ContextCompat
import androidx.core.view.WindowInsetsControllerCompat
import com.google.android.material.navigation.NavigationView

class Plate_Num : AppCompatActivity() {
    lateinit var notifvar : View

//    vehicle search
    lateinit var searchVehicle : EditText
    lateinit var searchVehicleBtn : Button

//    vehicle Info
    lateinit var status : TextView
    lateinit var mvFile : TextView
    lateinit var model : TextView
    lateinit var carColor : TextView
    lateinit var regExp : TextView
    lateinit var plateNum : TextView
    lateinit var makerBrand : TextView
    lateinit var modelYear : TextView
    lateinit var vin : TextView

//    Register Owner
    lateinit var ownerName : TextView
    lateinit var licenseNum : TextView
    lateinit var address : TextView

//   insurance info
    lateinit var insuComp : TextView
    lateinit var policyNo : TextView
    lateinit var expiryDate : TextView

// issue Citation Button
    lateinit var issueCitation : Button

    @Override
    override fun onCreate(savedInstanceState:Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.vehicle_lookup)

        window.navigationBarColor = ContextCompat.getColor(this, R.color.background_color)
        val insetsController = WindowInsetsControllerCompat(window, window.decorView)
        insetsController.isAppearanceLightNavigationBars = true

        notifvar = findViewById(R.id.notifvar)

// search Vehicle
        searchVehicle = findViewById(R.id.VehicleLookupSearch)
        searchVehicleBtn = findViewById(R.id.VehicleSearch)

//        vehicle info
        status = findViewById(R.id.StatusVehicle)
        mvFile = findViewById(R.id.MVfileNumber)
        model = findViewById(R.id.Model)
        carColor = findViewById(R.id.Color)
        regExp = findViewById(R.id.RegExp)
        plateNum = findViewById(R.id.PlateNum)
        makerBrand = findViewById(R.id.Make)
        modelYear = findViewById(R.id.Year)
        vin = findViewById(R.id.VIN)

//       Register owner
        ownerName = findViewById(R.id.Name)
        licenseNum = findViewById(R.id.LicenseNumberVehicle)
        address = findViewById(R.id.Address)

//        insurance
        insuComp = findViewById(R.id.InsuranceComp)
        policyNo = findViewById(R.id.PolicyNo)
        expiryDate = findViewById(R.id.ExpDate)

//        citation button
        issueCitation = findViewById(R.id.Issue_Citation)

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

        issueCitation.setOnClickListener(object : View.OnClickListener {
            override fun onClick(v: View?) {
                val intent = Intent(this@Plate_Num, License::class.java)
                intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
                startActivity(intent)
            }
        })

    }

}
