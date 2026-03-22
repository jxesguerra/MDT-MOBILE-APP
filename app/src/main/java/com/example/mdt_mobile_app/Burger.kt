package com.example.mdt_mobile_app

import android.view.View
import android.widget.ImageButton
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.updateLayoutParams
import com.google.android.material.navigation.NavigationView

object Burger {

    private var isMenuOpen = false


//    animation slide
    fun toggleMenu(menu: NavigationView, burger: ImageButton, Bg: View? = null) {
        if (!isMenuOpen) {
            menu.animate().translationX(0f).setDuration(300).start()
            Bg?.visibility = View.VISIBLE
        } else {
            menu.animate().translationX(menu.width.toFloat()).setDuration(300).start()
            Bg?.visibility = View.GONE
        }
        isMenuOpen = !isMenuOpen
    }
//    close
    fun closeMenu(menu: NavigationView, dimBg: View? = null) {
        menu.animate().translationX(menu.width.toFloat()).setDuration(300).start()
        dimBg?.visibility = View.GONE
        isMenuOpen = false
    }

}