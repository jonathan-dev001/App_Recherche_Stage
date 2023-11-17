package com.example.appstagetech.présentation.stage

import com.example.appstagetech.présentation.candidature.candidature


interface DescriptionStageContract {
    interface View {
        fun showStageDetails(stage: stage)
        fun showStageNotFound()
        fun afficherDetailsStage(offreStage: stage)
        fun afficherPageCandidature(stageId: Int)
    }

    interface Presenter {
        fun loadStageDetails(stageId: Int)
        fun onStageClicked(offreStage: stage)
        fun onPostulerClicked(stageId: Int)
    }

    interface Model {
        fun getStageById(stageId: Int): stage?
        fun postulerCandidature(candidature: candidature)
    }
}
