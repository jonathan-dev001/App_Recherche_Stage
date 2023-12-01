package com.example.stagetech

import android.os.Bundle
import android.view.MenuItem
import androidx.appcompat.app.AppCompatActivity
import androidx.navigation.NavController
import androidx.navigation.findNavController
import androidx.navigation.ui.NavigationUI.setupWithNavController
import androidx.navigation.ui.setupActionBarWithNavController
import com.example.stagetech.databinding.ActivityMainBinding
import com.google.android.material.bottomnavigation.BottomNavigationView

import androidx.fragment.app.Fragment
import androidx.navigation.Navigation
import androidx.navigation.fragment.NavHostFragment
import androidx.navigation.ui.AppBarConfiguration
import androidx.navigation.ui.setupWithNavController
import com.example.stagetech.Étudiant.Vue.VueÉtudiant
import androidx.navigation.fragment.findNavController
import androidx.navigation.ui.NavigationUI


class MainActivity : AppCompatActivity() {

    private lateinit var navController: NavController
    private lateinit var bottomNavView: BottomNavigationView


    override fun onCreate( savedInstanceState: Bundle? ) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val navHostFragment = supportFragmentManager.findFragmentById(R.id.mainActivityId) as NavHostFragment
        val navController = navHostFragment.navController

        bottomNavView = findViewById(R.id.bottomNavView)
        bottomNavView.setupWithNavController(navController)

        NavigationUI.setupWithNavController(bottomNavView, navController)
    }


    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        when (item.itemId) {
            R.id.accueilApp -> {
                // Navigate to HomeFragment
                navController.navigate(R.id.accueilApp)
                return true
            }
            R.id.pageRechercheStageFragment -> {
                // Navigate to ProfileFragment
                navController.navigate(R.id.pageRechercheStageFragment)
                return true
            }
            R.id.ajoutÉtudiantFragment -> {
                // Navigate to ProfileFragment
                navController.navigate(R.id.ajoutÉtudiantFragment)
                return true
            }
//            R.id.vueÉtudiant -> {
//            // Navigate to ProfileFragment
//                navController.navigate(R.id.vueÉtudiant)
//            return true
//        }
            R.id.vueAjoutStage -> {
                // Navigate to HomeFragment
                navController.navigate(R.id.vueAjoutStage)
                return true
            }
            R.id.vueStagesSauvegardes-> {
                // Navigate to HomeFragment
                navController.navigate(R.id.VueStagesSauvegardes)
                return true
            }
            else -> return super.onOptionsItemSelected(item)
        }
    }

}