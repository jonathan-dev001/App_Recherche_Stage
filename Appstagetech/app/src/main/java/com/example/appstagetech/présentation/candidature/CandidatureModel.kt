package com.example.appstagetech.présentation.candidature

import com.example.appstagetech.données.sourcedonnées

class CandidatureModel(private val dataSource: sourcedonnées) : CandidatureContract.Model {

    override fun ajouterCandidature(candidature: candidature) {
        dataSource.ajouterCandidature(candidature)
    }
}
