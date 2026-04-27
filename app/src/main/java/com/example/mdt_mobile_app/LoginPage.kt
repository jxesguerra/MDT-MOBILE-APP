package com.example.mdt_mobile_app

import android.content.Intent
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
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.core.view.updateLayoutParams
import okhttp3.ResponseBody
import org.json.JSONException
import org.json.JSONObject
import retrofit2.Call
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.Callback
import retrofit2.Response
import android.widget.EditText
import android.widget.Toast
import android.content.SharedPreferences
import androidx.core.content.ContextCompat
import androidx.core.view.WindowInsetsControllerCompat
import android.media.MediaPlayer
import android.os.Looper
import android.os.Handler


class LoginPage : AppCompatActivity() {

    // login handler
    private lateinit var sharedPreferences: SharedPreferences
    private lateinit var editor: SharedPreferences.Editor
    private lateinit var emailInput: EditText
    private lateinit var pwdInput: EditText
    private lateinit var forgotEmailInput: EditText

    //frames
    private lateinit var mainframe: FrameLayout

    private lateinit var overlay: FrameLayout
    private lateinit var privOverlay: FrameLayout
    private lateinit var contOverlay: FrameLayout

    private lateinit var faqOverlay: FrameLayout
    private lateinit var englishPrivContent: LinearLayout
    private lateinit var tagPrivContent: LinearLayout

    private lateinit var tagTandCContent: LinearLayout
    private lateinit var engTandCContent: LinearLayout
    private lateinit var forgotPass: FrameLayout
    private lateinit var requestSentCont: FrameLayout


    //buttons
    private lateinit var termsButton: Button
    private lateinit var contButton: Button
    private lateinit var privacyButton: Button
    private lateinit var faqButton: LinearLayout
    private lateinit var forgotBtn: Button
    private lateinit var emailBtn: Button

    private lateinit var englishPrivBtn: Button
    private lateinit var tagalogPrivBtn: Button
    private lateinit var engTandCBtn: Button
    private lateinit var tagTandCBtn: Button

    private lateinit var loginBtn: Button


    //    close buttons
    private lateinit var closeButton: Button
    private lateinit var privCloseBtn: Button
    private lateinit var faqCloseBtn: Button
    private lateinit var forgotCloseBtn: Button
    private lateinit var done: Button
    private lateinit var requestclose: Button


    lateinit var notifvar: View
    lateinit var fadeOut: Animation
    lateinit var popupAnim: Animation


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.login_page)

        sharedPreferences = getSharedPreferences("com.example.mdt_mobile_app", MODE_PRIVATE)
        editor = sharedPreferences.edit()

        emailInput = findViewById(R.id.emailInput)
        pwdInput = findViewById(R.id.pwdInput)
        forgotEmailInput = findViewById(R.id.forgotEmailInput)

        mainframe = findViewById(R.id.mainframe)

        overlay = findViewById(R.id.overlay_terms)
        termsButton = findViewById(R.id.termsCondBtn)
        closeButton = overlay.findViewById(R.id.back)

        privOverlay = findViewById(R.id.overlay_privacy)
        privacyButton = findViewById(R.id.privPolicyText)
        privCloseBtn = findViewById(R.id.privacyback)

        contOverlay = findViewById(R.id.overlay_contact_support)
        contButton = findViewById(R.id.contactSuppBtn)

        faqOverlay = findViewById(R.id.overlay_faq_Content)
        faqButton = findViewById(R.id.fact_Button)
        faqCloseBtn = findViewById(R.id.faqback)

        notifvar = findViewById(R.id.notifvar)

        englishPrivBtn = findViewById(R.id.privEnglish)
        englishPrivContent = findViewById(R.id.EnglishPrivacy)
        engTandCBtn = findViewById(R.id.TandCEnglish)
        engTandCContent = findViewById(R.id.EngTermCCon)

        tagalogPrivBtn = findViewById(R.id.privTag)
        tagPrivContent = findViewById(R.id.TagalogPriv)

        tagTandCBtn = findViewById(R.id.TandCTag)
        tagTandCContent = findViewById(R.id.TagTermCon)

        forgotPass = findViewById(R.id.overlay_forgot_pass)
        forgotBtn = findViewById(R.id.frgtPassBtn)
        forgotCloseBtn = findViewById(R.id.forgotback)
        emailBtn = findViewById(R.id.Send_Email)
        requestSentCont = findViewById(R.id.overlay_request)
        done = findViewById(R.id.done)
        requestclose = findViewById(R.id.reqclose)

        loginBtn = findViewById(R.id.loginbutton)




        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main2)) { v, insets ->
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

            insets
        }

        window.navigationBarColor = ContextCompat.getColor(this, R.color.background_color)
        val insetsController = WindowInsetsControllerCompat(window, window.decorView)
        insetsController.isAppearanceLightNavigationBars = true

//        animation
        fadeOut = AnimationUtils.loadAnimation(this, R.anim.pop_out)
        popupAnim = AnimationUtils.loadAnimation(this, R.anim.pop_in)

//        overlays frames visible
        termsButton.setOnClickListener {
            showOverlay(overlay)
        }

        privacyButton.setOnClickListener {
            showOverlay(privOverlay)
        }

        faqButton.setOnClickListener {
            showOverlay(faqOverlay)
            hideOverlay(contOverlay)
        }

        forgotBtn.setOnClickListener {
            showOverlay(forgotPass)
        }
        emailBtn.setOnClickListener {
            submitForgotPasswordTicket()
        }

// close frames
        closeButton.setOnClickListener {
            hideOverlay(overlay)
        }

        privCloseBtn.setOnClickListener {
            hideOverlay(privOverlay)
        }

        faqCloseBtn.setOnClickListener {
            hideOverlay(faqOverlay)
        }

        forgotCloseBtn.setOnClickListener {
            hideOverlay(forgotPass)
        }

        forgotPass.setOnClickListener {
            hideOverlay(forgotPass)
        }
        contOverlay.setOnClickListener {
            hideOverlay(contOverlay)
        }
        done.setOnClickListener {
            hideOverlay(requestSentCont)
        }
        requestclose.setOnClickListener {
            hideOverlay(requestSentCont)
        }
// englis and tagalog contents
        tagalogPrivBtn.setOnClickListener {
            tagPrivContent.visibility = View.VISIBLE
            englishPrivContent.visibility = View.GONE
        }

        englishPrivBtn.setOnClickListener {
            englishPrivContent.visibility = View.VISIBLE
            tagPrivContent.visibility = View.GONE
        }

        tagTandCBtn.setOnClickListener {
            tagTandCContent.visibility = View.VISIBLE
            engTandCContent.visibility = View.GONE
        }

        engTandCBtn.setOnClickListener {
            engTandCContent.visibility = View.VISIBLE
            tagTandCContent.visibility = View.GONE

        }




        loginBtn.setOnClickListener(object : View.OnClickListener {
            @Override
            override fun onClick(view: View?) {
                loginUser()
            }
        })

        if(sharedPreferences.getString("loginStatus", "false").equals("true")){
            startActivity(Intent(applicationContext, MainActivity::class.java))
            finish()
        } //this is for auto login boi


        contButton.setOnClickListener {
            if (contOverlay.visibility != View.VISIBLE) {
                showOverlay(contOverlay)
            } else {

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

    private fun loginUser() {
        lateinit var email: String
        lateinit var password: String

        val loginnotification = findViewById<FrameLayout>(R.id.overlay_login_notification)
        val mediaPlayer = MediaPlayer.create(this, R.raw.notification_sound)
        email = emailInput.getText().toString().trim()
        password = pwdInput.getText().toString().trim()

        if (email.isEmpty()) {
            Toast.makeText(
                getApplicationContext(),
                "Please enter your email",
                Toast.LENGTH_SHORT
            ).show()
            return
        }
        val retrofit = Retrofit.Builder()
            .baseUrl(BackendConfig.BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
        val apiService = retrofit.create(ApiService::class.java)
        val user = User(email, password)
        val call: Call<ResponseBody> = apiService.postLogin(user)
        call.enqueue(object : Callback<ResponseBody> {
            override fun onResponse(call: Call<ResponseBody>, response: Response<ResponseBody>) {
                android.util.Log.d("Res", response.toString())
                if (response.isSuccessful && response.body() != null) {
                    // Success! Handle the response
                    val rawResponse = response.body()?.string()
                    try {
                        val jsonObject = JSONObject(rawResponse)
                        val jsonObjectData = jsonObject.getJSONObject("data")
                        val jsonObjectUser = jsonObjectData.getJSONObject("user")
                        val tokenAuth = jsonObjectData.getString("token")
                        val firstName = jsonObjectUser.optString("first_name", "").trim()
                        val middleName = jsonObjectUser.optString("middle_name", "").trim()
                        val lastName = jsonObjectUser.optString("last_name", "").trim()
                        val suffix = jsonObjectUser.optString("suffix", "").trim()
                        val fullName = listOf(firstName, middleName, lastName, suffix)
                            .filter { it.isNotBlank() }
                            .joinToString(" ")
                            .ifBlank { firstName }
                        val email = jsonObjectUser.getString("email")
                        val status = jsonObject.getString("status")

                        editor.putString("token", tokenAuth)
                        editor.putString("name", fullName)
                        editor.putString("first_name", firstName)
                        editor.putString("middle_name", middleName)
                        editor.putString("last_name", lastName)
                        editor.putString("suffix", suffix)
                        editor.putString("email", email)
                        editor.putString("loginStatus", "true")
                        editor.apply()

                        SessionManager.officerName = fullName

                        mediaPlayer.start()
                        showOverlay(loginnotification)

                        Handler(Looper.getMainLooper()).postDelayed({

                            val intent = Intent(this@LoginPage, MainActivity::class.java)
                            startActivity(intent)
                            finish()

                        }, 1000)

                    } catch (e: JSONException) {
                        throw RuntimeException(e)
                    }

                } else {
                    // Server error (e.g., 404 or 500)
                    val errorBody = response.errorBody()?.string()
                    android.util.Log.e("ServerError", errorBody ?: "No error body")

                    Toast.makeText(applicationContext, "Server Error", Toast.LENGTH_SHORT).show()
                    Toast.makeText(
                        getApplicationContext(),
                        "Login Failed, Please try again later",
                        Toast.LENGTH_SHORT
                    ).show()
                }
            }

            override fun onFailure(call: Call<ResponseBody>, t: Throwable) {
                // Network error (e.g., no internet or wrong IP)
                Toast.makeText(
                    getApplicationContext(),
                    "Network Error: " + t.localizedMessage,
                    Toast.LENGTH_SHORT
                ).show()
            }
        })
    }

    private fun submitForgotPasswordTicket() {
        val email = forgotEmailInput.text.toString().trim()

        if (email.isBlank()) {
            Toast.makeText(this, "Please enter your email.", Toast.LENGTH_SHORT).show()
            return
        }

        emailBtn.isEnabled = false
        emailBtn.text = "Sending..."

        val retrofit = Retrofit.Builder()
            .baseUrl(BackendConfig.BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
        val apiService = retrofit.create(ApiService::class.java)
        val payload = hashMapOf("email" to email)

        apiService.submitForgotPasswordTicket(payload).enqueue(object : Callback<ResponseBody> {
            override fun onResponse(call: Call<ResponseBody>, response: Response<ResponseBody>) {
                emailBtn.isEnabled = true
                emailBtn.text = "Send Email"

                if (response.isSuccessful) {
                    showOverlay(requestSentCont)
                    hideOverlay(forgotPass)
                    forgotEmailInput.text?.clear()
                    return
                }

                val errorMessage = try {
                    val errorBody = response.errorBody()?.string().orEmpty()
                    if (errorBody.isNotBlank()) {
                        JSONObject(errorBody).optString("message", "Failed to send support ticket.")
                    } else {
                        "Failed to send support ticket."
                    }
                } catch (_: Exception) {
                    "Failed to send support ticket."
                }

                Toast.makeText(this@LoginPage, errorMessage, Toast.LENGTH_SHORT).show()
            }

            override fun onFailure(call: Call<ResponseBody>, t: Throwable) {
                emailBtn.isEnabled = true
                emailBtn.text = "Send Email"
                Toast.makeText(
                    this@LoginPage,
                    "Network Error: " + t.localizedMessage,
                    Toast.LENGTH_SHORT
                ).show()
            }
        })
    }

    private fun showOverlay(view: View) {
        view.bringToFront()
        view.visibility = View.VISIBLE
        view.startAnimation(popupAnim)
    }

    private fun hideOverlay(view: View) {
        view.startAnimation(fadeOut)
        view.visibility = View.GONE
    }

}