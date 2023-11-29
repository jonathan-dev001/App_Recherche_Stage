package com.example.stagetech.Stage.Modèle.RechercheStage.pésentateur

import com.example.stagetech.Stage.Modèle.RechercheStage.Modèle.Stage
import com.example.stagetech.sourceDeDonnées.sourcedonnées

class TrouverStagePrésentateur (private val vue : ITrouverStagePresentateur.Vue,
                                private val données: sourcedonnées
                                ): ITrouverStagePresentateur.Présentateur {



    override fun afficherListeStages(offresStages: List<Stage>) {
        vue.afficherListeStages(offresStages)
    }



    override fun onStageClicked(offreStage: Stage) {
        vue.afficherDetailsStage(offreStage)
    }

    override fun onStageDetailsClicked(offreStage: Stage) {
        vue.afficherDetailsStage(offreStage)
    }





}