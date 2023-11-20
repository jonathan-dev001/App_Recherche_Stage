package com.example.stagetech.Stage.Modèle.pésentateur

import com.example.stagetech.Stage.Modèle.Modèle.Stage
import com.example.stagetech.sourceDeDonnées.sourcedonnées

class DescriptionStagePrésentateur (
    private val vue : IDescriptionStage.Vue,
    private val modèle: IDescriptionStage.Modèle
    ): IDescriptionStage.Présentateur{


    override fun loadStageDetails(stageId: Int) {
        val stage = modèle.getStageById(stageId)
        if (stage != null) {
            vue.showStageDetails(stage)
        } else {
            vue.showStageNotFound()
        }
    }

    override fun onStageClicked(offreStage: Stage) {
        vue.afficherDetailsStage(offreStage)
    }

    override fun onPostulerClicked(stageId: Int) {
        vue.afficherPageCandidature(stageId)
    }

}