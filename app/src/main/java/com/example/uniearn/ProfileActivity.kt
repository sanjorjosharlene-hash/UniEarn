package com.example.uniearn

import android.content.Intent
import android.graphics.Paint
import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.bottomnavigation.BottomNavigationView

class ProfileActivity : AppCompatActivity() {

    private lateinit var sessionManager: SessionManager

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_profile)

        sessionManager = SessionManager(this)

        // Retrieve name from SharedPreferences
        val tvUserName = findViewById<TextView>(R.id.tvUserName)
        tvUserName.text = sessionManager.getName()

        val tvLogOut = findViewById<TextView>(R.id.tvLogOut)
        tvLogOut.paintFlags = tvLogOut.paintFlags or Paint.UNDERLINE_TEXT_FLAG

        tvLogOut.setOnClickListener {
            // Clear SharedPreferences session on logout
            sessionManager.clearSession()

            val i = Intent(this, LoginActivity::class.java)
            i.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
            startActivity(i)
        }

        val bottomNav = findViewById<BottomNavigationView>(R.id.bottomNav)
        bottomNav.selectedItemId = R.id.nav_profile

        bottomNav.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_home -> {
                    startActivity(Intent(this, HomeActivity::class.java))
                    true
                }
                R.id.nav_applications -> {
                    startActivity(Intent(this, AppliedJobsActivity::class.java))
                    true
                }
                R.id.nav_profile -> true
                else -> false
            }
        }
    }
}