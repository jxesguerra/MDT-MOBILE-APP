package com.example.mdt_mobile_app

import android.content.Intent
import android.icu.util.Calendar
import android.os.Bundle
import android.view.View
import android.view.ViewOverlay
import android.view.animation.AnimationUtils
import android.widget.Button
import android.widget.CheckBox
import android.widget.EditText
import android.widget.FrameLayout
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
import androidx.transition.Visibility
import com.google.android.material.navigation.NavigationView
import okhttp3.ResponseBody
import retrofit2.Call
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import java.text.DateFormat
import kotlin.random.Random

class AddTicket : AppCompatActivity() {
    lateinit var notifvar : View
    lateinit var addTicket_Content : LinearLayout
    lateinit var proceed : Button
    lateinit var proceedOtherInfos : Button
    lateinit var proceedFinal : Button
    lateinit var printBtn : LinearLayout
    lateinit var proceedAndCancelContainer : LinearLayout
    lateinit var printExitBtn : Button

    lateinit var overlayOtherInfos : FrameLayout

    lateinit var overlaySummary : FrameLayout

    lateinit var confirmationPlace : EditText

    lateinit var confirmationNote : EditText

    //    search licens

    lateinit var searchLicenseAddTicket : EditText
    lateinit var searchLicenseAddTicketBtn : Button

//    Summary
    lateinit var referenceNumSummary : TextView
    lateinit var dateIssuedSummary : TextView
    lateinit var issuedLocationSummary : TextView
    lateinit var valDetailsSummary : TextView
    lateinit var officerIncharge : TextView
    lateinit var noteSummary : TextView

    lateinit var officerName : TextView

    lateinit var cancel : Button
    lateinit var listCancel : Button
    lateinit var otherInfoCancel : Button
    lateinit var  ticketSumCancel : Button
    private lateinit var checkboxes: List<CheckBox>


    @Override
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.violation_checkbox)
        window.navigationBarColor = ContextCompat.getColor(this, R.color.background_color)
        val insetsController = WindowInsetsControllerCompat(window, window.decorView)
        insetsController.isAppearanceLightNavigationBars = true

        notifvar = findViewById(R.id.notifvar)
        proceed = findViewById(R.id.Comfirm)
        addTicket_Content = findViewById(R.id.AddTicket_Content)

//        search
        searchLicenseAddTicket = findViewById(R.id.searchLicenseAddTicket)
        searchLicenseAddTicketBtn = findViewById(R.id.FindLicenseAddTicket)

//other infos
        proceedOtherInfos = findViewById(R.id.proceedConfirmation)
        overlayOtherInfos = findViewById(R.id.Other_Infos_Overlay)
        overlaySummary = findViewById(R.id.overlay_ticketSum)

//        confirmation place, date , note
        confirmationNote = findViewById(R.id.ConfirmationNote)
        confirmationPlace = findViewById(R.id.ConfirmationPlace)

// ticket summary
        referenceNumSummary = findViewById(R.id.Refnum)
        dateIssuedSummary = findViewById(R.id.DateIssued)
        issuedLocationSummary = findViewById(R.id.IssuedLocation)
        valDetailsSummary = findViewById(R.id.ValDetails)
        officerIncharge = findViewById(R.id.OfficerIncharge)
        noteSummary = findViewById(R.id.NoteSum)
        proceedFinal = findViewById(R.id.proceedFinal)
        proceedAndCancelContainer = findViewById(R.id.ProceedfinalandCancel)
        printExitBtn = findViewById(R.id.Exitprint)

//        printBtn
        printBtn = findViewById(R.id.Print)

//        close buttons
        cancel = findViewById(R.id.Cancel)
        listCancel = findViewById(R.id.CancelViolationLIst)
        otherInfoCancel = findViewById(R.id.CancelOtherInfo)
        ticketSumCancel = findViewById(R.id.CancelTicksum)


        val header = findViewById<View>(R.id.header)
        val burger = header.findViewById<ImageButton>(R.id.burgerMenu)
        val menu = header.findViewById<NavigationView>(R.id.sideMenu)
        val bg = header.findViewById<View>(R.id.Bg)

        officerName = header.findViewById(R.id.officerName)

        val doneBtn = findViewById<Button>(R.id.Done)
        val overlaylist = findViewById<FrameLayout>(R.id.violationlistOverlay)
        val resultText = findViewById<TextView>(R.id.Violationslist)


//        date
        val calendar = Calendar.getInstance().time
        val dateFormat = DateFormat.getDateInstance().format(calendar)
        val dateTextView = findViewById<TextView>(R.id.ConfirmationDate)

        dateTextView.text = dateFormat

        //checkboxs
        checkboxes = listOf(
            findViewById(R.id.WithoutLicense),
            findViewById(R.id.FakeLicense),
            findViewById(R.id.ExpLicense),
            findViewById(R.id.RecklessDriving),
            findViewById(R.id.DrivingUnderInfluence),
            findViewById(R.id.NoHelmet),
            findViewById(R.id.BackridenoHelmet),
            findViewById(R.id.NoPlatenum),
            findViewById(R.id.UnderAgeRidding),
            findViewById(R.id.OpenPipe),
            findViewById(R.id.Overloading),
            findViewById(R.id.Overspeeding),
            findViewById(R.id.RedLight),
            findViewById(R.id.Illegal_parking),
            findViewById(R.id.MobileWhileDriving),
            findViewById(R.id.wrong_lane),
            findViewById(R.id.UnregMotor),
            findViewById(R.id.NoOrCr),
            findViewById(R.id.DefectiveHeadortailights),
            findViewById(R.id.Smoking),
            findViewById(R.id.improperPlate)
        )


        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.ViolationCheckLst)) { v, insets ->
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

        doneBtn.setOnClickListener {
            val selected = checkboxes
                .filter { it.isChecked }
                .joinToString("\n• ", prefix = "• ") { it.text.toString() }

            resultText.text = if (selected.isEmpty()) "No violations selected" else selected

            overlaylist.visibility = View.VISIBLE
        }
        proceed.setOnClickListener {
            overlayOtherInfos.visibility = View.VISIBLE
            overlaylist.visibility = View.GONE
        }

        proceedOtherInfos.setOnClickListener {

            overlaySummary.visibility = View.VISIBLE
            overlayOtherInfos.visibility = View.GONE

            dateIssuedSummary.text = dateFormat

            issuedLocationSummary.text = confirmationPlace.text.toString()

            val selected = checkboxes
                .filter { it.isChecked }
                .joinToString("\n• ", prefix = "• ") { it.text.toString() }

            valDetailsSummary.text = if (selected.isEmpty()) "No violations selected" else selected

            officerIncharge.text = officerName.text.toString()

            noteSummary.text = confirmationNote.text.toString()

        }

        cancel.setOnClickListener (object : View.OnClickListener{
            @Override
            override fun onClick(view: View?){
                val intent = Intent(this@AddTicket , License ::class.java )
                overridePendingTransition(R.anim.pop_in, R.anim.pop_out)
                startActivity(intent)
            }
        })

        listCancel.setOnClickListener {
            overlaylist.visibility = View.GONE
        }

        otherInfoCancel.setOnClickListener {
            overlayOtherInfos.visibility = View.GONE
        }

        ticketSumCancel.setOnClickListener {
            overlaySummary.visibility = View.GONE
        }

        proceedFinal.setOnClickListener {
            // Save to backend first
            submitTicketToBackend()

            // Then show the print buttons
            proceedAndCancelContainer.visibility = View.GONE
            printBtn.visibility = View.VISIBLE
            printExitBtn.visibility = View.VISIBLE
        }
        printExitBtn.setOnClickListener {
            proceedAndCancelContainer.visibility = View.VISIBLE
            printExitBtn.visibility = View.GONE
            printBtn.visibility = View.GONE
        }
//animation
        addTicket_Content.post {
            addTicket_Content.startAnimation(
                AnimationUtils.loadAnimation(this, R.anim.pop_in)
            )
        }

    }
    private val violationIdMap by lazy {
        mapOf(
            R.id.WithoutLicense to 1,
            R.id.FakeLicense to 2,
            R.id.ExpLicense to 3,
            R.id.RecklessDriving to 4,
            R.id.DrivingUnderInfluence to 5,
            R.id.NoHelmet to 6,
            R.id.BackridenoHelmet to 7,
            R.id.NoPlatenum to 8,
            R.id.UnderAgeRidding to 9,
            R.id.OpenPipe to 10,
            R.id.Overloading to 11,
            R.id.Overspeeding to 12,
            R.id.RedLight to 13,
            R.id.Illegal_parking to 14,
            R.id.MobileWhileDriving to 15,
            R.id.wrong_lane to 16,
            R.id.UnregMotor to 17,
            R.id.NoOrCr to 18,
            R.id.DefectiveHeadortailights to 19,
            R.id.Smoking to 20,
            R.id.improperPlate to 21
        )
    }
    private fun submitTicketToBackend() {
        val sharedPreferences = getSharedPreferences("com.example.mdt_mobile_app", MODE_PRIVATE)
        val token = sharedPreferences.getString("token", null)

        // 1. Get the list of IDs for only the CHECKED checkboxes
        val selectedViolationIds = checkboxes
            .filter { it.isChecked }
            .mapNotNull { checkbox -> violationIdMap[checkbox.id] }

        // 2. Validate that at least one is selected to avoid a 500 error from the DTO
        if (selectedViolationIds.isEmpty()) {
            android.widget.Toast.makeText(this, "Please select at least one violation", android.widget.Toast.LENGTH_SHORT).show()
            return
        }

        val licenseNo = intent.getStringExtra("LICENSE_NO") ?: ""

        val ticketData: Map<String, Any> = mapOf(
            "license_number" to licenseNo,
            "placeOfIncident" to confirmationPlace.text.toString(),
            "violation_ids" to selectedViolationIds, // Now sends [1, 4, 12] etc.
            "notes" to confirmationNote.text.toString()
        )
        val retrofit = Retrofit.Builder()
            .baseUrl(BackendConfig.BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()

        val apiService = retrofit.create(ApiService::class.java)

        // 2. Make the call
        apiService.createTicket("Bearer $token", ticketData).enqueue(object : retrofit2.Callback<ResponseBody> {
            override fun onResponse(call: Call<ResponseBody>, response: retrofit2.Response<ResponseBody>) {
                if (response.isSuccessful) {
                    android.widget.Toast.makeText(this@AddTicket, "Ticket successfully saved to database", android.widget.Toast.LENGTH_SHORT).show()
                } else {
                    // --- ERROR HANDLER START ---
                    val statusCode = response.code()
                    val errorRawJson = response.errorBody()?.string() // Captures the PHP exception JSON

                    // Log to Logcat (Filter by tag "BACKEND_ERROR" in Android Studio)
                    android.util.Log.e("BACKEND_ERROR", "Status Code: $statusCode")
                    android.util.Log.e("BACKEND_ERROR", "Payload sent: $ticketData")
                    android.util.Log.e("BACKEND_ERROR", "Server Response: $errorRawJson")

                    // Show detailed error in Toast if available, otherwise show code
                    val toastMessage = if (!errorRawJson.isNullOrEmpty()) {
                        "Error $statusCode: $errorRawJson"
                    } else {
                        "Error saving to database: $statusCode"
                    }

                    android.widget.Toast.makeText(this@AddTicket, toastMessage, android.widget.Toast.LENGTH_LONG).show()
                    // --- ERROR HANDLER END ---
                }
            }

            override fun onFailure(call: Call<ResponseBody>, t: Throwable) {
                android.widget.Toast.makeText(this@AddTicket, "Network Failure: ${t.message}", android.widget.Toast.LENGTH_SHORT).show()
            }
        })
    }

}