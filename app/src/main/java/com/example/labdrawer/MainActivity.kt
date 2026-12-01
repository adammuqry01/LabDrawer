package com.example.labdrawer

import android.os.Bundle
import androidx.activity.OnBackPressedCallback
import androidx.appcompat.app.ActionBarDrawerToggle
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.GravityCompat
import com.example.labdrawer.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var toggle: ActionBarDrawerToggle
    private var currentTitle = "Home"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // 1. Jadikan toolbar sebagai app bar
        setSupportActionBar(binding.toolbar)

        // 2. Sambungkan ikon hamburger ke drawer
        toggle = ActionBarDrawerToggle(
            this,
            binding.drawerLayout,
            binding.toolbar,
            R.string.navigation_drawer_open,
            R.string.navigation_drawer_close
        )
        binding.drawerLayout.addDrawerListener(toggle)
        toggle.syncState()

        // 3. Tindak balas apabila item menu drawer ditekan
        binding.navView.setNavigationItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_home -> showPage("Home")
                R.id.nav_profile -> showPage("Profile")
                R.id.nav_settings -> showPage("Settings")
            }
            binding.drawerLayout.closeDrawer(GravityCompat.START)
            true
        }

        // 4. Pelancaran pertama: tunjuk Home. Selepas rotasi: pulihkan tajuk
        if (savedInstanceState == null) {
            showPage("Home")
            binding.navView.setCheckedItem(R.id.nav_home)
        } else {
            currentTitle = savedInstanceState.getString("TITLE") ?: "Home"
            supportActionBar?.title = currentTitle
        }

        // 5. Butang Back: tutup drawer dahulu jika sedang terbuka
        onBackPressedDispatcher.addCallback(this, object : OnBackPressedCallback(true) {
            override fun handleOnBackPressed() {
                if (binding.drawerLayout.isDrawerOpen(GravityCompat.START)) {
                    binding.drawerLayout.closeDrawer(GravityCompat.START)
                } else {
                    isEnabled = false
                    onBackPressedDispatcher.onBackPressed()
                }
            }
        })
    }

    private fun showPage(title: String) {
        currentTitle = title
        supportActionBar?.title = title
        supportFragmentManager.beginTransaction()
            .replace(R.id.fragmentContainer, PageFragment.newInstance(title))
            .commit()
    }

    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        outState.putString("TITLE", currentTitle)
    }
}