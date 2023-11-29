package com.example.stagetech.Stage.Modèle.DescriptionStage.pésentateur

import com.example.stagetech.Stage.Modèle.RechercheStage.Modèle.Stage

interface IDescriptionStage {
    interface Vue {
        fun showStageDetails(stage: Stage)
        fun showStageNotFound()
        fun afficherDetailsStage(offreStage: Stage)
        fun afficherPageCandidature(stageId: String)
    }

    interface Présentateur {
        fun loadStageDetails(stageId: String)
        fun onStageClicked(offreStage: Stage)
        fun onPostulerClicked(stageId: String)
    }

    interface Modèle {
        fun getStageById(stageId: String): Stage?
        //fun postulerCandidature(candidature: Cadidature)
    }

}