package com.example.stagetech.Étudiant.Vue

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import androidx.appcompat.widget.SearchView
import androidx.fragment.app.Fragment
import androidx.navigation.NavController
import androidx.navigation.Navigation

import com.example.stagetech.R
import com.example.stagetech.Étudiant.Présentateur.PrésentateurÉtudiant

/**
 * A simple [Fragment] subclass.
 * Use the [VueÉtudiant.newInstance] factory method to
 * create an instance of this fragment.
 */
class VueÉtudiant : Fragment() {

    lateinit var navControlleur: NavController

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment

        return inflater.inflate(R.layout.fragment_profile_etudiant, container, false)
    }

    override
    fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        navControlleur = Navigation.findNavController( view )

        val buttonTrouverunStage = activity?.findViewById<Button>(R.id.btnTrouverStage)
        buttonTrouverunStage?.setOnClickListener( View.OnClickListener {
            navControlleur.navigate(R.id.action_vueÉtudiant_to_pageRechercheStageFragment)
        })

    }





}