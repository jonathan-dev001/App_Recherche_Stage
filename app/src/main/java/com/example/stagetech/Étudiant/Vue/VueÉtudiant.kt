package com.example.stagetech.Étudiant.Vue

import android.content.ActivityNotFoundException
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.LayoutInflater
import android.view.Menu
import android.view.MenuInflater
import android.view.MenuItem
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.navigation.NavController
import androidx.navigation.Navigation
import androidx.navigation.fragment.NavHostFragment
import androidx.navigation.ui.NavigationUI
import androidx.navigation.ui.NavigationUI.setupWithNavController
import com.example.stagetech.R
import com.google.android.material.bottomnavigation.BottomNavigationView

import androidx.activity.ComponentActivity
import androidx.appcompat.app.AppCompatActivity

import androidx.navigation.ui.NavigationUI.setupWithNavController
import androidx.navigation.ui.setupWithNavController
import com.example.stagetech.Stage.Modèle.RechercheStage.Vue.PageRechercheStageFragment
import com.example.stagetech.Étudiant.Vue.VueÉtudiant

class VueÉtudiant : Fragment() {

    private lateinit var navControlleur: NavController

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment

        val view =  inflater.inflate(R.layout.fragment_profile_etudiant, container, false)

 //       val navHostFragment = activity?.supportFragmentManager?.findFragmentById(R.id.mainContainer) as NavHostFragment
//        navControlleur = navHostFragment.navController
//        val bottomNavigationView = view.findViewById<BottomNavigationView>(R.id.bottomNavigationView)
//        NavigationUI.setupWithNavController(bottomNavigationView, navControlleur)
          navControlleur = Navigation.findNavController(requireActivity(), R.id.fragmentContainerView)
//        setHasOptionsMenu(true)
        return view
    }

    override
    fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)



        navControlleur = Navigation.findNavController( view )

        val buttonTrouverunStage = activity?.findViewById<Button>(R.id.btnTrouverStage)
        buttonTrouverunStage?.setOnClickListener( View.OnClickListener {
            navControlleur.navigate(R.id.action_vueÉtudiant_to_pageRechercheStageFragment)
        })
        val btnAjouterEtudiant = activity?.findViewById<Button>(R.id.btnAjouterEtudiant)
        btnAjouterEtudiant?.setOnClickListener( View.OnClickListener {
            navControlleur.navigate(R.id.action_vueÉtudiant_to_ajoutÉtudiantFragment)
        })

       /* val buttonVoirDescriptionStage = activity?.findViewById<Button>(R.id.voir_description_stage)
        buttonVoirDescriptionStage?.setOnClickListener(View.OnClickListener {
            navControlleur.navigate(R.id.action_vueÉtudiant_to_descriptionTravail)
        })*/

        val buttonPublierStage = activity?.findViewById<Button>(R.id.btnCreationStage)

        buttonPublierStage?.setOnClickListener(View.OnClickListener {
         //   navControlleur.navigate(R.id.action_vueÉtudiant_to_vueAjoutStage)
        })

        val boutonVoirCandidat = activity?.findViewById<Button>(R.id.voirCandidat)
        boutonVoirCandidat?.setOnClickListener(View.OnClickListener {
            navControlleur.navigate(R.id.action_vueÉtudiant_to_voirCandidature)
        })

        val CreerUnProfileEntreprise = activity?.findViewById<Button>(R.id.CreerUnProfileEntreprise)
        CreerUnProfileEntreprise?.setOnClickListener(View.OnClickListener {
          //  navControlleur.navigate(R.id.action_vueÉtudiant_to_descriptionTravail)
        })



    }

/* menu a réajuster pour que ca fonctionne
    override fun onCreateOptionsMenu(menu: Menu, inflater: MenuInflater) {
        inflater.inflate(R.menu.bottomnav, menu)
        super.onCreateOptionsMenu(menu, inflater)
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        when (item.itemId) {
            R.id.action_vueEtudiant -> {
                navControlleur.navigate(R.id.vueÉtudiant)
                return true
            }
            R.id.action_pageRechercheStageFragment -> {
                navControlleur.navigate(R.id.pageRechercheStageFragment)
                return true
            }
            R.id.action_vueAjoutStage -> {
                navControlleur.navigate(R.id.vueAjoutStage)
                return true
            }
            else -> return super.onOptionsItemSelected(item)
        }
    }*/




}