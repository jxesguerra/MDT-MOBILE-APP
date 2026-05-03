package com.example.mdt_mobile_app

import android.content.Intent
import android.os.Build
import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.ImageButton
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import okhttp3.ResponseBody
import org.json.JSONObject
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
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
        if (!receivedText.isNullOrBlank()) {
            searchLicense.setText(receivedText.trim())
            performLicenseSearch(receivedText.trim())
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
                val query = searchLicense.text.toString().trim()
                performLicenseSearch(query)
            }
        })

    }

    private fun performLicenseSearch(licenseNumber: String) {
        if (licenseNumber.isBlank()) {
            Toast.makeText(this, "Please enter a license number.", Toast.LENGTH_SHORT).show()
            return
        }

        val plateRegex = Regex("^[A-Z]{3}\\s?\\d{4}$")
        val mvFileRegex = Regex("^\\d{4}-\\d{7}$")

        if (plateRegex.matches(licenseNumber) || mvFileRegex.matches(licenseNumber)) {
            Toast.makeText(this, "Vehicle identifiers belong in Vehicle Lookup.", Toast.LENGTH_SHORT).show()
            return
        }

        val sharedPreferences = getSharedPreferences("com.example.mdt_mobile_app", MODE_PRIVATE)
        val token = sharedPreferences.getString("token", null)

        if (token.isNullOrBlank()) {
            Toast.makeText(this, "Session expired. Please login again.", Toast.LENGTH_SHORT).show()
            startActivity(Intent(this@License, LoginPage::class.java))
            finish()
            return
        }

        searchLicenseBtn.isEnabled = false
        searchLicenseBtn.text = "Searching..."

        val retrofit = Retrofit.Builder()
            .baseUrl(BackendConfig.BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()

        val apiService = retrofit.create(ApiService::class.java)
        val payload = hashMapOf("license_number" to licenseNumber)

        Log.d(
            "LicenseLookup",
            "request license_number=$licenseNumber token_len=${token.length} token_tail=${token.takeLast(4)}"
        )

        apiService.searchLicense("Bearer $token", payload).enqueue(object : Callback<ResponseBody> {
            override fun onResponse(call: Call<ResponseBody>, response: Response<ResponseBody>) {
                searchLicenseBtn.isEnabled = true
                searchLicenseBtn.text = "Search"

                if (response.code() == 401) {
                    val errorString = response.errorBody()?.string()
                    Log.w("LicenseLookup", "401 response: ${errorString ?: "<empty>"}")
                    val prefs = getSharedPreferences("com.example.mdt_mobile_app", MODE_PRIVATE)
                    prefs.edit().clear().apply()
                    Toast.makeText(this@License, "Session expired. Please login again.", Toast.LENGTH_SHORT).show()
                    startActivity(Intent(this@License, LoginPage::class.java))
                    finish()
                    return
                }

                val bodyString = response.body()?.string()
                val errorString = response.errorBody()?.string()

                Log.d(
                    "LicenseLookup",
                    "response code=${response.code()} body_len=${bodyString?.length ?: 0} error_len=${errorString?.length ?: 0}"
                )

                if (!response.isSuccessful || bodyString.isNullOrBlank()) {
                    val message = if (!errorString.isNullOrBlank()) {
                        try {
                            JSONObject(errorString).optString("message", "License not found.")
                        } catch (_: Exception) {
                            "License not found."
                        }
                    } else {
                        "License not found."
                    }
                    Toast.makeText(this@License, message, Toast.LENGTH_SHORT).show()
                    clearLicenseFields()
                    return
                }

                try {
                    val json = JSONObject(bodyString)
                    val data = json.getJSONObject("data")
                    val license = data.getJSONObject("license")
                    val person = data.getJSONObject("person")
                    val tickets = data.optJSONArray("tickets")

                    licenseStat.text = license.optString("status", "N/A")
                    licenseNum.text = license.optString("licenseNumber", "N/A")
                    licenseType.text = license.optString("type", "N/A")
                    issuedDate.text = license.optString("issueDate", "N/A")
                    expiryDate.text = license.optString("expiryDate", "N/A")

                    firstName.text = person.optString("firstName", "N/A")
                    middleName.text = person.optString("middleName", "N/A")
                    lastName.text = person.optString("lastName", "N/A")
                    dateOfBirth.text = person.optString("dateOfBirth", "N/A")
                    sex.text = person.optString("gender", "N/A")
                    address.text = person.optString("address", "N/A")
                    nationality.text = person.optString("nationality", "N/A")
                    personHeight.text = person.optString("height", "N/A")
                    personWeight.text = person.optString("weight", "N/A")
                    eyeColor.text = person.optString("eyeColor", "N/A")

                    if (tickets != null && tickets.length() > 0) {
                        val ticket = tickets.getJSONObject(0)
                        referenceNumberTicketHistory.text = ticket.optString("refNumber", "N/A")
                        placeTicketHistory.text = ticket.optString("placeOfIncident", "N/A")
                        statsTicketHistory.text = ticket.optString("status", "N/A")
                    } else {
                        referenceNumberTicketHistory.text = "N/A"
                        placeTicketHistory.text = "N/A"
                        statsTicketHistory.text = "N/A"
                    }
                } catch (e: Exception) {
                    clearLicenseFields()
                    Toast.makeText(this@License, "Invalid server response.", Toast.LENGTH_SHORT).show()
                }
            }

            override fun onFailure(call: Call<ResponseBody>, t: Throwable) {
                searchLicenseBtn.isEnabled = true
                searchLicenseBtn.text = "Search"
                clearLicenseFields()
                Toast.makeText(this@License, "Network error: ${t.localizedMessage}", Toast.LENGTH_SHORT).show()
            }
        })
    }

    private fun clearLicenseFields() {
        licenseStat.text = "N/A"
        licenseNum.text = "N/A"
        licenseType.text = "N/A"
        issuedDate.text = "N/A"
        expiryDate.text = "N/A"
        firstName.text = "N/A"
        middleName.text = "N/A"
        lastName.text = "N/A"
        dateOfBirth.text = "N/A"
        sex.text = "N/A"
        address.text = "N/A"
        nationality.text = "N/A"
        personHeight.text = "N/A"
        personWeight.text = "N/A"
        eyeColor.text = "N/A"
        referenceNumberTicketHistory.text = "N/A"
        placeTicketHistory.text = "N/A"
        statsTicketHistory.text = "N/A"
    }

}