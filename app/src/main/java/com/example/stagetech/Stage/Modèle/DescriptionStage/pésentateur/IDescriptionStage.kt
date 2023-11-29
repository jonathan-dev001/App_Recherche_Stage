package com.example.stagetech.Stage.Modèle.DescriptionStage.pésentateur

import com.example.stagetech.Stage.Modèle.RechercheStage.Modèle.Stage

interface IDescriptionStage {
    interface Vue {
        fun showStageDetails(stage: Stage)
        fun showStageNotFound()
        fun afficherDetailsStage(offreStage: Stage)
        fun afficherPageCandidature(stageId: Int?)
    }

    interface Présentateur {
        fun loadStageDetails(stageId: Int?)
        fun onStageClicked(offreStage: Stage)
        fun onPostulerClicked(stageId: Int?)
    }

    interface Modèle {
        fun getStageById(stageId: Int?): Stage?
        //fun postulerCandidature(candidature: Cadidature)
    }

}