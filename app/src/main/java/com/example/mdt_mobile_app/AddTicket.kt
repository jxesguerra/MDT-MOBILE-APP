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
        val checkboxes = listOf(
            findViewById<CheckBox>(R.id.WithoutLicense),
            findViewById<CheckBox>(R.id.FakeLicense),
            findViewById<CheckBox>(R.id.ExpLicense),
            findViewById<CheckBox>(R.id.RecklessDriving),
            findViewById<CheckBox>(R.id.DrivingUnderInfluence),
            findViewById<CheckBox>(R.id.NoHelmet),
            findViewById<CheckBox>(R.id.BackridenoHelmet),
            findViewById<CheckBox>(R.id.NoPlatenum),
            findViewById<CheckBox>(R.id.UnderAgeRidding),
            findViewById<CheckBox>(R.id.OpenPipe),
            findViewById<CheckBox>(R.id.Overloading),
            findViewById<CheckBox>(R.id.Overspeeding),
            findViewById<CheckBox>(R.id.RedLight),
            findViewById<CheckBox>(R.id.Illegal_parking),
            findViewById<CheckBox>(R.id.MobileWhileDriving),
            findViewById<CheckBox>(R.id.wrong_lane) ,
            findViewById<CheckBox>(R.id.UnregMotor) ,
            findViewById<CheckBox>(R.id.NoOrCr),
            findViewById<CheckBox>(R.id.DefectiveHeadortailights),
            findViewById<CheckBox>(R.id.Smoking),
            findViewById<CheckBox>(R.id.improperPlate)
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

}