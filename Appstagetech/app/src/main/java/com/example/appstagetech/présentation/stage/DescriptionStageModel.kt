package com.example.appstagetech.présentation.stage

import com.example.appstagetech.données.sourcedonnées
import com.example.appstagetech.présentation.candidature.candidature

class DescriptionStageModel(private val dataSource: sourcedonnées) : DescriptionStageContract.Model {

    override fun getStageById(stageId: Int): stage? {
        val stage = dataSource.getOffreStageById(stageId)
        return stage?.let {
            stage(it.id, it.entreprise, it.titre, it.description, it.salaire, it.candidatures)
        }
    }

    override fun postulerCandidature(candidature: candidature) {
        dataSource.ajouterCandidature(candidature)
    }
}
