package com.example.stagetech.Stage.Modèle.DescriptionStage.pésentateur

import com.example.stagetech.Stage.Modèle.RechercheStage.Modèle.Stage

class DescriptionStagePrésentateur (
    private val vue : IDescriptionStage.Vue,
    private val modèle: IDescriptionStage.Modèle
    ): IDescriptionStage.Présentateur {


    override fun loadStageDetails(stageId: String) {
        val stage = modèle.getStageById(stageId.toString())
        if (stage != null) {
            vue.showStageDetails(stage)
        } else {
            vue.showStageNotFound()
        }
    }

    override fun onStageClicked(offreStage: Stage) {
        vue.afficherDetailsStage(offreStage)
    }

    override fun onPostulerClicked(stageId: String) {
        vue.afficherPageCandidature(stageId)
    }

}