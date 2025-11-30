package com.example.training_individual

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.fragment.app.Fragment
import com.google.android.material.bottomnavigation.BottomNavigationView
import com.google.firebase.auth.FirebaseAuth

class NavigationBarActivity : AppCompatActivity() {

    private  lateinit var bottomNavBar: BottomNavigationView
    private lateinit var auth: FirebaseAuth


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_navigation_bar)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        auth = FirebaseAuth.getInstance()
        bottomNavBar = findViewById<BottomNavigationView>(R.id.bottom_navigation)

        bottomNavBar.setOnItemSelectedListener { view ->
            when(view.itemId){
            R.id.home -> {
                replaceFragment(HomeFragment())
                true
            }
            R.id.search-> {
                replaceFragment(SearchFragment())
                true
            }
            R.id.settings-> {
                replaceFragment(SettingFragment())
                true
            }
                R.id.camera-> {
                    replaceFragment(AboutFragment())
                    true
                }
                else -> false
            }
        }

        replaceFragment(HomeFragment())


    }


    private fun replaceFragment(fragment: Fragment){
        supportFragmentManager.beginTransaction().replace(R.id.frame_container,fragment).commit()
    }

}