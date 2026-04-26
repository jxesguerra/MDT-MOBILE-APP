package com.example.mdt_mobile_app

import android.Manifest
import android.content.ClipData
import android.content.ClipboardManager
import android.content.ContentValues
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.net.Uri
import android.os.Build
import android.os.Bundle
import android.os.Environment
import android.provider.MediaStore
import android.provider.Telephony
import android.text.method.ScrollingMovementMethod
import android.util.Log
import android.view.View
import android.widget.Button
import android.widget.FrameLayout
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.ActivityResultLauncher
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.camera.core.*
import androidx.camera.lifecycle.ProcessCameraProvider
import androidx.camera.view.PreviewView
import androidx.core.content.ContextCompat
import androidx.core.content.FileProvider
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.WindowInsetsControllerCompat
import androidx.core.view.updateLayoutParams
import com.google.android.material.navigation.NavigationView
import com.google.mlkit.vision.common.InputImage
import com.google.mlkit.vision.text.TextRecognition
import com.google.mlkit.vision.text.latin.TextRecognizerOptions
import java.io.*
import java.text.SimpleDateFormat
import java.util.*
import java.util.concurrent.ExecutorService
import java.util.concurrent.Executors
import android.view.animation.AnimationUtils
import android.widget.EditText
import androidx.compose.animation.core.RepeatMode

class Scanner : AppCompatActivity() {

    private var currentScanMode: String = "LICENSE"
    private lateinit var cameraImage: ImageView
    private lateinit var resultText: TextView
    private var currentPhotoPath: String? = null
    private lateinit var requestPermissionLauncher: ActivityResultLauncher<String>

    lateinit var notifvar: View
    lateinit var home : LinearLayout
    lateinit var search : Button

    private var recognizer = TextRecognition.getClient(TextRecognizerOptions.DEFAULT_OPTIONS)
    private lateinit var cameraExecutor: ExecutorService

    // CameraX Use Cases
    private var imageCapture: ImageCapture? = null
    private var isDetected = false

//    for animation
    private lateinit var scanner_Content : LinearLayout

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.scan_frame)
        currentScanMode = intent.getStringExtra("SCAN_MODE") ?: "LICENSE"
        cameraExecutor = Executors.newSingleThreadExecutor()

        window.navigationBarColor = ContextCompat.getColor(this, R.color.background_color)
        val insetsController = WindowInsetsControllerCompat(window, window.decorView)
        insetsController.isAppearanceLightNavigationBars = true

        cameraImage = findViewById(R.id.cameraImage)
        resultText = findViewById(R.id.resultText)
        notifvar = findViewById(R.id.notifvar)
        scanner_Content =  findViewById(R.id.scanner_Content)
        home = findViewById(R.id.Home)
        search = findViewById(R.id.search)
        val previewView: PreviewView = findViewById(R.id.previewView)
        val header = findViewById<View>(R.id.header)
        val burger = header.findViewById<ImageButton>(R.id.burgerMenu)
        val menu = header.findViewById<NavigationView>(R.id.sideMenu)
        val bg = header.findViewById<View>(R.id.Bg)

        if (currentScanMode == "PLATE") {
            // Change this to whatever you named your plate XML file
            cameraImage.setImageResource(R.drawable.scanner_bracket_plate)
        } else if (currentScanMode == "LICENSE") {
            // Change this to whatever you named your imported SVG license file
            cameraImage.setImageResource(R.drawable.scanner_bracket_license)
        }
        search.setOnClickListener {
            val input = resultText.text.toString().trim()

            if (currentScanMode == "LICENSE") {
                if (input.contains("license", ignoreCase = true) || input.contains("N04-15-004570", ignoreCase = true))
                {
                    val intent = Intent(this, License::class.java).apply{
                        putExtra("KEY", input)
                    }
                    startActivity(intent)
                    overridePendingTransition(0, 0)
                    finish()
                }
            }
            else if (currentScanMode == "PLATE"){
                if (input.contains("plate", ignoreCase = true) || input.contains("car", ignoreCase = true))
                {
                    val intent = Intent(this, Plate_Num::class.java).apply{
                        putExtra("KEY", input)
                    }
                    startActivity(intent)
                    overridePendingTransition(0, 0)
                    finish()
                }
            } else { resultText.error = "Invalid input (try 'license' or 'plate')"}
        }

        // Tap to Capture Logic on Screen
        previewView.setOnClickListener {
            takePhotoAndSave()
        }
        burger.setOnClickListener {
            Burger.toggleMenu(menu, burger,  bg)
        }
        bg.setOnClickListener {
            Burger.closeMenu(menu, bg)
        }

        InsideDrawersHelper.setup(this)

        // UI Padding Setup
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.scanner)) { v, insets ->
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



        requestPermissionLauncher = registerForActivityResult(ActivityResultContracts.RequestPermission()) { isGranted ->
            if (isGranted) {
                startCamera() // Start the live feed!
            } else {
                Toast.makeText(this, "Camera permission denied", Toast.LENGTH_SHORT).show()
            }
        }
        if (ContextCompat.checkSelfPermission(this, Manifest.permission.CAMERA) == PackageManager.PERMISSION_GRANTED) {
            startCamera()
        } else {
            requestPermissionLauncher.launch(Manifest.permission.CAMERA)
        }

        //        animation

        scanner_Content.post {
            scanner_Content.startAnimation(
                AnimationUtils.loadAnimation(this, R.anim.pop_in)
            )
        }

        //        for press back animation
        onBackPressedDispatcher.addCallback(this, object : androidx.activity.OnBackPressedCallback(true) {
            override fun handleOnBackPressed() {

                val intent = Intent(this@Scanner, MainActivity::class.java)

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

    }


    private fun startCamera() {
        val cameraProviderFuture = ProcessCameraProvider.getInstance(this)

        cameraProviderFuture.addListener({
            val cameraProvider = cameraProviderFuture.get()

            // Preview Setup
            val preview = Preview.Builder().build().also {
                it.setSurfaceProvider(findViewById<PreviewView>(R.id.previewView).surfaceProvider)
            }

            // Image Capture Setup (For saving to gallery)
            imageCapture = ImageCapture.Builder()
                .setCaptureMode(ImageCapture.CAPTURE_MODE_MINIMIZE_LATENCY)
                .build()

            // Real-time scanning Setup
            val imageAnalysis = ImageAnalysis.Builder()
                .setBackpressureStrategy(ImageAnalysis.STRATEGY_KEEP_ONLY_LATEST)
                .build()
                .also {
                    it.setAnalyzer(cameraExecutor) { imageProxy ->
                        processImageProxy(imageProxy)
                    }
                }

            try {
                cameraProvider.unbindAll()
                // Lock-in all three: Preview, Analysis (OCR), and Capture (Tap-to-save)
                cameraProvider.bindToLifecycle(
                    this,
                    CameraSelector.DEFAULT_BACK_CAMERA,
                    preview,
                    imageAnalysis,
                    imageCapture
                )
            } catch (e: Exception) {
                Log.e("Scanner", "Binding failed", e)
            }
        }, ContextCompat.getMainExecutor(this))
    }

    @androidx.annotation.OptIn(androidx.camera.core.ExperimentalGetImage::class)
    private fun processImageProxy(imageProxy: ImageProxy) {
        if (isDetected) {
            imageProxy.close()
            return
        }

        val fullBitmap = imageProxy.toBitmap()

        // 8:5 Bounding Box Math
        val cropWidth = (fullBitmap.width * 0.85).toInt()
        val cropHeight = (cropWidth * 5) / 8
        val startX = (fullBitmap.width - cropWidth) / 2
        val startY = (fullBitmap.height - cropHeight) / 2

        try {
            val croppedBitmap = Bitmap.createBitmap(fullBitmap, startX, startY, cropWidth, cropHeight)
            val image = InputImage.fromBitmap(croppedBitmap, 0)

            recognizer.process(image)
                .addOnSuccessListener { visionText ->
                    val scannedText = visionText.text.uppercase()

                    if (currentScanMode == "LICENSE") {
                        // --- LICENSE LOGIC ---
                        val licenseRegex = Regex("[A-Z][A-Z0-9]{2}-[A-Z0-9]{2}-[A-Z0-9]{6}")
                        val match = licenseRegex.find(scannedText)

                        if (match != null) {
                            isDetected = true
                            val cleanedResult = match.value
                                .replace("O", "0")
                                .replace("I", "1")
                                .replace("S", "5")

                            runOnUiThread {
                                resultText.text = cleanedResult
                                resultText.setTextColor(android.graphics.Color.BLACK)
                                takePhotoAndSave()
                            }
                        }

                    } else if (currentScanMode == "PLATE") {
                        // --- MULTIPLE PLATE LOGIC ---
                        val carNew = Regex("\\b[A-Z]{3}[\\s-]?[0-9]{4}")      // ABC 1234 or ABC-1234
                        val carOld = Regex("\\b[A-Z]{3}[\\s-]?[0-9]{3}")      // ABC 123 or ABC-123
                        val motoOld = Regex("\\b[A-Z]{2}[\\s-]?[0-9]{4}")     // AB 1234 or AB-1234
                        val motoNew = Regex("\\b[0-9]{3}[\\s-]?[A-Z]{3}")     // 123 ABC (Some new motorcycles)
                        val mvFile = Regex("\\b[0-9]{4}[\\s-]?[0-9]{7}")      // e.g. 1301-1234567

                        // Stops searching if it finds a match from the regex patterns
                        val match = carNew.find(scannedText)
                            ?: carOld.find(scannedText)
                            ?: motoOld.find(scannedText)
                            ?: motoNew.find(scannedText)
                            ?: mvFile.find(scannedText)

                        if (match != null) {
                            isDetected = true

                            val cleanedResult = match.value.replace(" ", "-")

                            runOnUiThread {
                                resultText.text = cleanedResult
                                resultText.setTextColor(android.graphics.Color.BLACK)
                                takePhotoAndSave()
                            }
                        }
                    }
                }
                .addOnCompleteListener {
                    imageProxy.close()
                }
        } catch (e: Exception) {
            imageProxy.close()
        }
    }
    private fun takePhotoAndSave() {
        val imageCapture = imageCapture ?: return

        // Setup file metadata for Gallery
        val prefix = if (currentScanMode == "PLATE") "LTO_Plate" else "LTO_License"
        val name = SimpleDateFormat("yyyyMMdd_HHmmss", Locale.US).format(System.currentTimeMillis())
        val contentValues = ContentValues().apply {
            put(MediaStore.MediaColumns.DISPLAY_NAME, "${prefix}_${name}")
            put(MediaStore.MediaColumns.MIME_TYPE, "image/jpeg")
            if (Build.VERSION.SDK_INT > Build.VERSION_CODES.P) {
                put(MediaStore.Images.Media.RELATIVE_PATH, "Pictures/LTO-Scanner")
            }
        }

        val outputOptions = ImageCapture.OutputFileOptions
            .Builder(contentResolver, MediaStore.Images.Media.EXTERNAL_CONTENT_URI, contentValues)
            .build()

        // Shutter
        imageCapture.takePicture(
            outputOptions,
            ContextCompat.getMainExecutor(this),
            object : ImageCapture.OnImageSavedCallback {
                override fun onImageSaved(output: ImageCapture.OutputFileResults) {
                    Toast.makeText(baseContext, "Photo saved to Gallery", Toast.LENGTH_SHORT).show()
                }
                override fun onError(exc: ImageCaptureException) {
                    Log.e("Scanner", "Photo capture failed: ${exc.message}", exc)
                }
            }
        )
    }



}