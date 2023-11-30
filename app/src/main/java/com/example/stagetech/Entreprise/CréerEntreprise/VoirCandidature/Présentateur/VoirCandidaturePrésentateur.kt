package com.example.stagetech.Entreprise.CréerEntreprise.VoirCandidature.Présentateur

import com.example.stagetech.Entité.Candidature
import com.example.stagetech.Entreprise.CréerEntreprise.VoirCandidature.Vue.VoirCandidature
import com.example.stagetech.Stage.Modèle.RechercheStage.pésentateur.ITrouverStagePresentateur
import com.example.stagetech.sourceDeDonnées.sourcedonnées

class VoirCandidaturePrésentateur(private val vue: VoirCandidature,
                                  private val données: sourcedonnées
): IVoirCandidaturePresentateur.Présentateur, ITrouverStagePresentateur.Présentateur {
     override fun afficherListeCandidature(offresCandidature: List<Candidature>) {
        vue.afficherListeCandidature(offresCandidature)
    }

    override fun onCandidatureClicked(offresCandidature: Candidature) {
        vue.afficherDetailsCandidature(offresCandidature)
    }

    override fun onCandidatureDetailsClicked(offresCandidature: Candidature) {
        vue.afficherDetailsCandidature(offresCandidature)
    }
}