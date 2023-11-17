package com.example.appstagetech.présentation.candidature

import androidx.navigation.NavController
import com.example.appstagetech.R

class CandidaturePresenter(
    private val view: CandidatureContract.View,
    private val model: CandidatureContract.Model,
    private val navController: NavController
) : CandidatureContract.Presenter {

    override fun envoyerCandidature(candidature: candidature) {
        model.ajouterCandidature(candidature)
        navController.navigate(R.id.action_candidatureFragment_to_rechercheStageFragment)
    }
}
