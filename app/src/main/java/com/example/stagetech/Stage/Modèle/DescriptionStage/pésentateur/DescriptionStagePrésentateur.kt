package com.example.stagetech.Stage.Modèle.DescriptionStage.pésentateur

import android.util.Log
import com.example.stagetech.Stage.Modèle.RechercheStage.Modèle.Stage
import com.example.stagetech.sourceDeDonnées.StageRepository

class DescriptionStagePrésentateur (
    private val vue : IDescriptionStage.Vue,
    private val modèle: StageRepository
    ): IDescriptionStage.Présentateur {


    override fun loadStageDetails(stageId: Int?) {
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

    override fun onPostulerClicked(stageId: Int?) {
        Log.INFO
    }


}