package com.example.stagetech

import android.os.Bundle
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


class MainActivity : AppCompatActivity() {

//    private lateinit var binding : ActivityMainBinding
//    private lateinit var navController: NavController
//    private lateinit var appBarConfiguration: AppBarConfiguration


    override fun onCreate( savedInstanceState: Bundle? ) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
//
//        val navHostFragment = supportFragmentManager.findFragmentById(R.id.ActivitymainContainer) as NavHostFragment
//        navController = navHostFragment.navController
//
//        binding = ActivityMainBinding.inflate(layoutInflater)
//        setContentView(binding.root)
//
//       // navController = Navigation.findNavController(this, R.id.ActivitymainContainer)
//        binding.bottomNavigationView.setupWithNavController(navController)
//
//        appBarConfiguration = AppBarConfiguration(
//            setOf(
//                R.id.vueÉtudiant,
//                R.id.pageRechercheStageFragment,
//               // R.id.notificationsFragment
//            )
//        )



        //setupActionBarWithNavController(navController , appBarConfiguration)

    }




}