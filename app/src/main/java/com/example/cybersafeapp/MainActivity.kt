package com.example.cybersafeapp

import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.app.AppCompatDelegate
import androidx.fragment.app.Fragment
import com.example.cybersafeapp.ui.screens.CyberNewsFragment
import com.example.cybersafeapp.ui.screens.EmailLeakFragment
import com.example.cybersafeapp.ui.screens.GuideFragment
import com.example.cybersafeapp.ui.screens.IpCheckerFragment
import com.example.cybersafeapp.ui.screens.PasswordGeneratorFragment
import com.example.cybersafeapp.ui.screens.SettingsFragment
import com.google.android.material.bottomnavigation.BottomNavigationView

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        if (SettingsFragment.isDarkMode(this)) {
            AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_YES)
        } else {
            AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO)
        }

        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val bottomNav = findViewById<BottomNavigationView>(R.id.bottom_nav)

        bottomNav.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_ip -> loadFragment(IpCheckerFragment())
                R.id.nav_news -> loadFragment(CyberNewsFragment())
                R.id.nav_guide -> loadFragment(GuideFragment())
                R.id.nav_email -> loadFragment(EmailLeakFragment())
                R.id.nav_password -> loadFragment(PasswordGeneratorFragment())
            }
            true
        }

        if (savedInstanceState == null) {
            bottomNav.selectedItemId = R.id.nav_ip
        }
    }

    override fun onCreateOptionsMenu(menu: Menu?): Boolean {
        menuInflater.inflate(R.menu.top_menu, menu)
        return true
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return when (item.itemId) {
            R.id.nav_settings -> {
                loadFragment(SettingsFragment())
                true
            }
            else -> super.onOptionsItemSelected(item)
        }
    }

    private fun loadFragment(fragment: Fragment) {
        supportFragmentManager.beginTransaction()
            .replace(R.id.fragment_container, fragment)
            .commit()
    }
}
