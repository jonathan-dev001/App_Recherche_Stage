package com.example.stagetech.Stage.Modèle.Vue

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.appcompat.widget.SearchView
import androidx.fragment.app.Fragment
import androidx.navigation.NavController
import androidx.navigation.Navigation
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.stagetech.R
import com.example.stagetech.Stage.Modèle.Modèle.Stage
import com.example.stagetech.Stage.Modèle.pésentateur.ITrouverStagePresentateur
import com.example.stagetech.Stage.Modèle.pésentateur.TrouverStagePrésentateur
import com.example.stagetech.sourceDeDonnées.sourcedonnées

/**
 * A simple [Fragment] subclass.
 * Use the [PageRechercheStageFragment.newInstance] factory method to
 * create an instance of this fragment.
 */
class PageRechercheStageFragment : Fragment(), ITrouverStagePresentateur.Vue {

    private lateinit var recyclerView: RecyclerView
    private lateinit var searchView: SearchView

    private lateinit var présentateur: ITrouverStagePresentateur.Présentateur
    private lateinit var adaptateur : UnStageAdaptateur
    private val données = sourcedonnées()

    private var maListdeStage = données.obtenirOffresStages()

    lateinit var navControlleur: NavController


    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_page_recherche_stage, container, false)
    }


    override fun afficherDetailsStage(offreStage: Stage) {
        val DescriptionStageFragement = Fragment()
        //présentateur.onStageDetailsClicked(offreStage)
        val bundle = Bundle()
        bundle.putInt("idStage", offreStage.idStage)
        DescriptionStageFragement.setArguments(bundle);

        // NavController pour naviguer vers le fragment de détails
//        navControlleur.navigate(R.id.action_pageRechercheStageFragment_to_descriptionStage2 , bundle)
    }


    override
    fun onViewCreated(view: View,savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        navControlleur = Navigation.findNavController( view )

        recyclerView = requireActivity().findViewById(R.id.recyclerView)
        searchView = requireActivity().findViewById(R.id.searchView)!!

        recyclerView.setHasFixedSize(true)
        recyclerView.layoutManager = LinearLayoutManager(requireActivity())
        présentateur = TrouverStagePrésentateur(this, données)

        présentateur.loadOffresStages(maListdeStage)
      //  adaptateur = UnStageAdaptateur(maListdeStage)
        adaptateur = UnStageAdaptateur(maListdeStage, object : UnStageAdaptateur.OnItemClickListener {
            override fun onItemClick(offreStage: Stage) {
                présentateur.onStageClicked(offreStage)

            }


            override fun onDetailsClick(offrestage: Stage) {
                présentateur.onStageDetailsClicked(offrestage)


            }
        })
        recyclerView.adapter = adaptateur



        searchView.setOnQueryTextListener(object : SearchView.OnQueryTextListener {
            override fun onQueryTextSubmit(query: String?): Boolean {
                return false
            }

            override fun onQueryTextChange(newText: String): Boolean {
                val filteredList = données.rechercherStages(newText)
                //filtreMaList(newText)
                adaptateur.setFilteredList(filteredList)
                return true
            }

        })

    }



}