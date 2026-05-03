package com.example.mdt_mobile_app;

import android.content.Intent
import android.os.Build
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
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.core.content.ContextCompat
import androidx.core.view.WindowCompat
import androidx.core.view.WindowInsetsControllerCompat
import com.google.android.material.navigation.NavigationView
import android.view.animation.AnimationUtils
import okhttp3.ResponseBody
import org.json.JSONObject
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class Plate_Num : AppCompatActivity() {
    lateinit var notifvar : View

    lateinit var vehicleLookupContent : LinearLayout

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

        vehicleLookupContent = findViewById(R.id.vehicle_lookupContent)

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

        //        PRINTING THE CONTENT IN SEARCH
        val receivedText = intent.getStringExtra("KEY")
        if (!receivedText.isNullOrBlank()) {
            searchVehicle.setText(receivedText.trim())
            performVehicleSearch(receivedText.trim())
        }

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

//        for animation

        vehicleLookupContent.post {
            vehicleLookupContent.startAnimation(
                AnimationUtils.loadAnimation(this, R.anim.pop_in)
            )
        }

        burger.setOnClickListener {
            Burger.toggleMenu(menu, burger,  bg)
        }
        bg.setOnClickListener {
            Burger.closeMenu(menu, bg)
        }

        InsideDrawersHelper.setup(this)

        issueCitation.isEnabled = false
        issueCitation.alpha = 0.5f
        issueCitation.setOnClickListener {
            Toast.makeText(this@Plate_Num, "Use License Lookup for license searches.", Toast.LENGTH_SHORT).show()
        }

        //        for press back animation
        onBackPressedDispatcher.addCallback(this, object : androidx.activity.OnBackPressedCallback(true) {
            override fun handleOnBackPressed() {

                val intent = Intent(this@Plate_Num, MainActivity::class.java)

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

        searchVehicleBtn.setOnClickListener(object : View.OnClickListener {
            override fun onClick(v: View?) {
                val query = searchVehicle.text.toString().trim()
                performVehicleSearch(query)
            }
        })

    }

    private fun performVehicleSearch(searchNumber: String) {
        if (searchNumber.isBlank()) {
            Toast.makeText(this, "Please input a plate number.", Toast.LENGTH_SHORT).show()
            return
        }

        val licenseRegex = Regex("[A-Z][A-Z0-9]{2}-[A-Z0-9]{2}-[A-Z0-9]{6}")
        if (licenseRegex.matches(searchNumber)) {
            Toast.makeText(this, "License numbers must be searched in License Lookup.", Toast.LENGTH_SHORT).show()
            return
        }

        val sharedPreferences = getSharedPreferences("com.example.mdt_mobile_app", MODE_PRIVATE)
        val token = sharedPreferences.getString("token", null)

        if (token.isNullOrBlank()) {
            Toast.makeText(this, "Session expired. Please login again.", Toast.LENGTH_SHORT).show()
            startActivity(Intent(this@Plate_Num, LoginPage::class.java))
            finish()
            return
        }

        searchVehicleBtn.isEnabled = false
        searchVehicleBtn.text = "Searching..."

        val retrofit = Retrofit.Builder()
            .baseUrl(BackendConfig.BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()

        val apiService = retrofit.create(ApiService::class.java)
        val payload = hashMapOf("search_number" to searchNumber)

        apiService.searchVehicle("Bearer $token", payload).enqueue(object : Callback<ResponseBody> {
            override fun onResponse(call: Call<ResponseBody>, response: Response<ResponseBody>) {
                searchVehicleBtn.isEnabled = true
                searchVehicleBtn.text = "Search"

                if (response.code() == 401) {
                    val prefs = getSharedPreferences("com.example.mdt_mobile_app", MODE_PRIVATE)
                    prefs.edit().clear().apply()
                    Toast.makeText(this@Plate_Num, "Session expired. Please login again.", Toast.LENGTH_SHORT).show()
                    startActivity(Intent(this@Plate_Num, LoginPage::class.java))
                    finish()
                    return
                }

                val bodyString = response.body()?.string()
                val errorString = response.errorBody()?.string()

                if (!response.isSuccessful || bodyString.isNullOrBlank()) {
                    val message = if (!errorString.isNullOrBlank()) {
                        try {
                            JSONObject(errorString).optString("message", "Vehicle not found.")
                        } catch (_: Exception) {
                            "Vehicle not found."
                        }
                    } else {
                        "Vehicle not found."
                    }
                    Toast.makeText(this@Plate_Num, message, Toast.LENGTH_SHORT).show()
                    clearVehicleFields()
                    return
                }

                try {
                    val json = JSONObject(bodyString)
                    val data = json.getJSONObject("data")
                    val vehicle = data.getJSONObject("vehicle")
                    val owner = data.getJSONObject("owner")

                    status.text = vehicle.optString("regStatus", "N/A")
                    mvFile.text = vehicle.optString("mvFileNumber", "N/A")
                    model.text = vehicle.optString("model", "N/A")
                    carColor.text = vehicle.optString("color", "N/A")
                    regExp.text = vehicle.optString("expiryDate", "N/A")
                    plateNum.text = vehicle.optString("plateNumber", "N/A")
                    makerBrand.text = vehicle.optString("make", "N/A")
                    modelYear.text = vehicle.optString("year", "N/A")
                    vin.text = vehicle.optString("vin", "N/A")

                    val firstName = owner.optString("firstName", "")
                    val middleName = owner.optString("middleName", "")
                    val lastName = owner.optString("lastName", "")
                    val suffix = owner.optString("suffix", "")
                    ownerName.text = listOf(firstName, middleName, lastName, suffix)
                        .filter { it.isNotBlank() }
                        .joinToString(" ")
                        .ifBlank { "N/A" }

                    licenseNum.text = owner.optString("licenseNumber", "N/A")
                    address.text = owner.optString("address", "N/A")

                    // Insurance fields are not returned by current API payload.
                    insuComp.text = "N/A"
                    policyNo.text = "N/A"
                    expiryDate.text = "N/A"
                } catch (e: Exception) {
                    clearVehicleFields()
                    Toast.makeText(this@Plate_Num, "Invalid server response.", Toast.LENGTH_SHORT).show()
                }
            }

            override fun onFailure(call: Call<ResponseBody>, t: Throwable) {
                searchVehicleBtn.isEnabled = true
                searchVehicleBtn.text = "Search"
                clearVehicleFields()
                Toast.makeText(this@Plate_Num, "Network error: ${t.localizedMessage}", Toast.LENGTH_SHORT).show()
            }
        })
    }

    private fun clearVehicleFields() {
        status.text = "N/A"
        mvFile.text = "N/A"
        model.text = "N/A"
        carColor.text = "N/A"
        regExp.text = "N/A"
        plateNum.text = "N/A"
        makerBrand.text = "N/A"
        modelYear.text = "N/A"
        vin.text = "N/A"
        ownerName.text = "N/A"
        licenseNum.text = "N/A"
        address.text = "N/A"
        insuComp.text = "N/A"
        policyNo.text = "N/A"
        expiryDate.text = "N/A"
    }

}
