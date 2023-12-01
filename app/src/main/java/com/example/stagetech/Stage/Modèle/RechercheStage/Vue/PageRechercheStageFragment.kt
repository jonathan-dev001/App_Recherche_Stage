package com.example.stagetech.Stage.Modèle.RechercheStage.Vue

import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.activity.OnBackPressedCallback
import androidx.appcompat.widget.SearchView
import androidx.fragment.app.Fragment
import androidx.navigation.NavController
import androidx.navigation.Navigation
import androidx.navigation.Navigation.findNavController
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.stagetech.R
import com.example.stagetech.Stage.Modèle.DescriptionStage.Vue.DescriptionStageFragement
import com.example.stagetech.Stage.Modèle.RechercheStage.Modèle.Stage
import com.example.stagetech.Stage.Modèle.RechercheStage.pésentateur.ITrouverStagePresentateur
import com.example.stagetech.Stage.Modèle.RechercheStage.pésentateur.TrouverStagePrésentateur
import com.example.stagetech.sourceDeDonnées.StageRepository
import com.example.stagetech.sourceDeDonnées.sourcedonnées


class PageRechercheStageFragment : Fragment(), ITrouverStagePresentateur.Vue {

    private lateinit var recyclerView: RecyclerView
    private lateinit var searchView: SearchView

    //private lateinit var présentateur: TrouverStagePrésentateur
    private lateinit var adaptateur : UnStageAdaptateur

    lateinit var navControlleur: NavController

    private val présentateur: ITrouverStagePresentateur.Présentateur by lazy {
        TrouverStagePrésentateur(this, StageRepository((requireContext())))
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {

        val view = inflater.inflate(R.layout.fragment_page_recherche_stage, container, false)

        recyclerView = view.findViewById(R.id.recyclerView)
        searchView = view.findViewById(R.id.searchView)

        adaptateur = UnStageAdaptateur(emptyList()) {stageSelectione ->
            afficherDetailsStage(stageSelectione)
        }


        recyclerView.layoutManager = LinearLayoutManager(requireContext())
        recyclerView.adapter = adaptateur

        searchView.setOnQueryTextListener(object : SearchView.OnQueryTextListener {
            override fun onQueryTextSubmit(query: String?): Boolean {
                // Handle search when submit button is pressed
                return false
            }

            override fun onQueryTextChange(newText: String?): Boolean {
                // Handle search as text changes
                présentateur.searchByTitle(newText.orEmpty())

                return true
            }
        })

        présentateur.getAllStages()

        setupOnBackPressedCallback()

        return view
    }

    override
    fun onViewCreated(view: View,savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        navControlleur = Navigation.findNavController(view)

        }

    override fun afficherListeStages(listeStages: List<Stage>) {
        Log.d("AllStagesFragment", "List size: ${listeStages.size}")
        adaptateur.updateData(listeStages)
    }



    override fun showDetailsFragment(stageId: Int) {
présentateur.onStageSelected(stageId)    }


    override fun voirTousLesStages() {
        présentateur.getAllStages()

}

    override fun showFilteredStages(stages: List<Stage>) {
        //présentateur.afficherListeStages(stages)
    }



    override fun afficherDetailsStage(offreStage: Stage) {

        val bundle = Bundle()
        offreStage.idStage?.let { bundle.putInt("idStage", it) }

        findNavController().navigate(R.id.DescriptionStageFragement, bundle)
    }

    override fun onItemClick(stageId: Int) {
        présentateur.onStageSelected(stageId)    }

    private fun setupOnBackPressedCallback() {
        val callback = object : OnBackPressedCallback(true) {
            override fun handleOnBackPressed() {

                navigateUpOrCustomLogic()
            }
        }

        requireActivity().onBackPressedDispatcher.addCallback(viewLifecycleOwner, callback)
    }

    private fun navigateUpOrCustomLogic() {
        if (!findNavController().navigateUp()) {
            requireActivity().finish()
        }
    }
}
