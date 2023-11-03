package com.example.stagetech.présentation.vue

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.EditText
import android.widget.ListView
import com.example.stagetech.Entité.Stage
import com.example.stagetech.R


class RechercheStage : Fragment() {
    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View? {
        val view = inflater.inflate(R.layout.fragment_recherche_stage, container, false)

        val searchButton = view.findViewById<Button>(R.id.buttonSearch)
        val searchEditText = view.findViewById<EditText>(R.id.editTextSearchQuery)
        val stageListView = view.findViewById<ListView>(R.id.listViewStages)

        // Exemple de données de stage
        val stageList = listOf(
            Stage("Stage 1", "Description du Stage 1"),
            Stage("Stage 2", "Description du Stage 2"),
            Stage("Stage 3", "Description du Stage 3")
        )

        // Adapter pour la liste de stages
        val adapter = ArrayAdapter(requireContext(), R.layout.list_item_stage, stageList)

        stageListView.adapter = adapter

        // Gestionnaire de clic pour le bouton de recherche
        searchButton.setOnClickListener {
            val query = searchEditText.text.toString()

        }

        return view
    }
}