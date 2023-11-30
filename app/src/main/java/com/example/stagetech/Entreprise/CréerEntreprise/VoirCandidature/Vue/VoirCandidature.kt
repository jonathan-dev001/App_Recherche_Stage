package com.example.stagetech.Entreprise.CréerEntreprise.VoirCandidature.Vue

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.appcompat.widget.SearchView
import androidx.navigation.NavController
import androidx.navigation.Navigation
import androidx.navigation.Navigation.findNavController
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.stagetech.Entité.Candidature
import com.example.stagetech.Entreprise.CréerEntreprise.VoirCandidature.Présentateur.VoirCandidaturePrésentateur
import com.example.stagetech.Entreprise.CréerEntreprise.VoirCandidature.Vue.VoirCandidatureAdapter
import com.example.stagetech.R
import com.example.stagetech.Stage.Modèle.RechercheStage.Modèle.Stage
import com.example.stagetech.Stage.Modèle.RechercheStage.Vue.UnStageAdaptateur
import com.example.stagetech.Stage.Modèle.RechercheStage.pésentateur.ITrouverStagePresentateur
import com.example.stagetech.sourceDeDonnées.sourcedonnées

class VoirCandidature : Fragment() {
    private lateinit var recyclerView: RecyclerView
    private lateinit var searchView: SearchView

    private lateinit var présentateur: ITrouverStagePresentateur.Présentateur
    private lateinit var adaptateur : VoirCandidatureAdapter
    private val données = sourcedonnées()

    private var maListdeCandidature = données.obtenirCandidature()

    lateinit var navControlleur: NavController

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {

        // navControlleur = findNavController()


        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_voir_candidature, container, false)
    }

    fun afficherDetailsCandidature(offreCandidature: Candidature) {

        val bundle = Bundle()
        bundle.putInt("idStage", offreCandidature.id_stage)

        findNavController().navigate(R.id.DescriptionStageFragement, bundle)
    }

    override
    fun onViewCreated(view: View,savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        navControlleur = Navigation.findNavController( view )

        recyclerView = requireActivity().findViewById(R.id.recyclerView)


        recyclerView.setHasFixedSize(true)
        recyclerView.layoutManager = LinearLayoutManager(requireActivity())
        présentateur = VoirCandidaturePrésentateur(this, données)

        (présentateur as VoirCandidaturePrésentateur).afficherListeCandidature(maListdeCandidature)
        //  adaptateur = UnStageAdaptateur(maListdeStage)
        adaptateur = VoirCandidatureAdapter(maListdeCandidature, object : VoirCandidatureAdapter.OnItemClickListener {
            override fun onItemClick(offreCandidature: Candidature) {
                (présentateur as VoirCandidaturePrésentateur).onCandidatureClicked(offreCandidature)

            }


            override fun onDetailsClick(offreCandidature: Candidature) {
                (présentateur as VoirCandidaturePrésentateur).onCandidatureDetailsClicked(offreCandidature)


            }
        })
        recyclerView.adapter = adaptateur


    }

    fun afficherListeCandidature(offresCandidature: List<Candidature>) {

    }


}