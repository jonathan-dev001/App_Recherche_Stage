package com.example.appstagetech.présentation.stage

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import android.widget.ListView
import androidx.fragment.app.Fragment
import androidx.navigation.NavController
import androidx.navigation.fragment.findNavController
import com.example.appstagetech.R
import com.example.appstagetech.données.sourcedonnées


class Recherche_Stage_Fragment : Fragment(), RechercheStageContract.View {

    private lateinit var presenter: RechercheStageContract.Presenter
    private lateinit var offreStageAdapter: OffreStageAdapter
    private val donnees = sourcedonnées()
    private lateinit var navController: NavController


    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_recherche__stage_, container, false)

        configureRecyclerView(view)
        configureSearchButton(view)

        val offresStages = donnees.obtenirOffresStages()

        presenter = RechercheStagePresenter(this, donnees)
        presenter.loadOffresStages(offresStages)

        navController = findNavController()

        return view
    }

    override fun afficherListeStages(offresStages: List<stage>) {
        offreStageAdapter.actualiserListeStages(offresStages)
    }

    override fun afficherDetailsStage(offreStage: stage) {
        val bundle = Bundle()
        bundle.putInt("stageId", offreStage.id)

        findNavController().navigate(R.id.descriptionStageFragment, bundle)
    }


    private fun configureRecyclerView(view: View) {
        val listViewStages: ListView = view.findViewById(R.id.listViewStages)
        offreStageAdapter = OffreStageAdapter(emptyList(), object : OffreStageAdapter.OnItemClickListener {
            override fun onItemClick(offreStage: stage) {
                presenter.onStageClicked(offreStage)
            }


            override fun onDetailsClick(offrestage: stage) {
                presenter.onStageDetailsClicked(offrestage)
            }
        })
        listViewStages.adapter = offreStageAdapter
    }

    private fun configureSearchButton(view: View) {
        val buttonSearch: Button = view.findViewById(R.id.buttonSearch)
        val editTextSearchQuery: EditText = view.findViewById(R.id.editTextSearchQuery)

        buttonSearch.setOnClickListener {
            val query = editTextSearchQuery.text.toString()
            val filteredStages = donnees.rechercherStages(query)
            presenter.loadOffresStages(filteredStages)
        }
    }
}
