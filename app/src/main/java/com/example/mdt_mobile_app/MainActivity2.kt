package com.example.mdt_mobile_app

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.FrameLayout
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import android.view.animation.AnimationUtils
import android.view.animation.Animation
import android.widget.LinearLayout
import androidx.core.view.updateLayoutParams

class MainActivity2 : AppCompatActivity() {

    private lateinit var mainframe : FrameLayout

    private lateinit var overlay: FrameLayout
    private lateinit var privOverlay : FrameLayout
    private lateinit var contOverlay : FrameLayout
    private lateinit var faqOverlay : FrameLayout

    private lateinit var termsButton: Button
    private lateinit var contButton : Button
    private lateinit var privacyButton : Button
    private lateinit var faqButton : LinearLayout

    private lateinit var closeButton : Button
    private lateinit var privCloseBtn : Button
    private lateinit var faqCloseBtn : Button

    lateinit var notifvar: View


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main2)


        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main2)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(
                systemBars.left,
                0,
                systemBars.right,
                systemBars.bottom
            )

            notifvar.updateLayoutParams{
                height = systemBars.top

            }

            insets
        }

        mainframe = findViewById(R.id.mainframe)

        overlay = findViewById(R.id.overlay_terms)
        termsButton = findViewById(R.id.terms)
        closeButton = overlay.findViewById(R.id.back)

        privOverlay = findViewById(R.id.overlay_privacy)
        privacyButton = findViewById(R.id.privacy)
        privCloseBtn =  findViewById(R.id.privacyback)

        contOverlay = findViewById(R.id.overlay_contact_support)
        contButton = findViewById(R.id.contactSupp)

        faqOverlay = findViewById(R.id.overlay_faq_Content)
        faqButton =findViewById(R.id.fact_Button)
        faqCloseBtn = findViewById(R.id.faqback)

        notifvar = findViewById(R.id.notifvar)


        termsButton.setOnClickListener {
            overlay.bringToFront()
            overlay.visibility = View.VISIBLE

            val popupAnim = AnimationUtils.loadAnimation(this, R.anim.pop_in)
            overlay.startAnimation(popupAnim)
        }

        privacyButton.setOnClickListener {
            privOverlay.bringToFront()
            privOverlay.visibility=View.VISIBLE

            val popupAnim = AnimationUtils.loadAnimation(this,R.anim.pop_in)
            privOverlay.startAnimation(popupAnim)
        }

        faqButton.setOnClickListener {
            faqOverlay.bringToFront()
            faqOverlay.visibility=View.VISIBLE

            val popupAnim = AnimationUtils.loadAnimation(this,R.anim.pop_in)
            faqOverlay.startAnimation(popupAnim)
        }


        closeButton.setOnClickListener {
            val fadeOut = AnimationUtils.loadAnimation(this, R.anim.pop_out)
            overlay.startAnimation(fadeOut)
            overlay.visibility = View.GONE
        }

        privCloseBtn.setOnClickListener {
            val fadeOut = AnimationUtils.loadAnimation(this, R.anim.pop_out)
            privOverlay.startAnimation(fadeOut)
            privOverlay.visibility = View.GONE
        }
        faqCloseBtn.setOnClickListener {
            val fadeOut = AnimationUtils.loadAnimation(this, R.anim.pop_out)
            faqOverlay.startAnimation(fadeOut)
            faqOverlay.visibility = View.GONE
        }


        mainframe.setOnClickListener {
            val fadeOut = AnimationUtils.loadAnimation(this, R.anim.pop_out)
            contOverlay.startAnimation(fadeOut)
            contOverlay.visibility = View.GONE
        }


        contButton.setOnClickListener {
            if (contOverlay.visibility != View.VISIBLE) {
                contOverlay.bringToFront()
                contOverlay.visibility = View.VISIBLE
                val popupAnim = AnimationUtils.loadAnimation(this, R.anim.pop_in)
                contOverlay.startAnimation(popupAnim)
            } else {

                val fadeOut = AnimationUtils.loadAnimation(this, R.anim.pop_out)
                fadeOut.setAnimationListener(object : Animation.AnimationListener {
                    override fun onAnimationStart(animation: Animation?) {}
                    override fun onAnimationEnd(animation: Animation?) {
                        contOverlay.visibility = View.GONE
                    }
                    override fun onAnimationRepeat(animation: Animation?) {}
                })
                contOverlay.startAnimation(fadeOut)
            }
        }
        }

    }