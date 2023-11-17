package com.example.appstagetech.présentation.stage

import com.example.appstagetech.données.sourcedonnées

class RechercheStagePresenter(private val view: RechercheStageContract.View, private val donnees: sourcedonnées) : RechercheStageContract.Presenter {

    override fun loadOffresStages(offresStages: List<stage>) {
        view.afficherListeStages(offresStages)
    }

    override fun onStageClicked(offreStage: stage) {
        view.afficherDetailsStage(offreStage)
    }

    override fun onStageDetailsClicked(offreStage: stage) {
        view.afficherDetailsStage(offreStage)
    }
}
