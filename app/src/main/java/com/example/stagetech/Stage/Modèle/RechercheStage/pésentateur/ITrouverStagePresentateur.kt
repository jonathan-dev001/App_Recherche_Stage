package com.example.stagetech.Stage.Modèle.RechercheStage.pésentateur

import com.example.stagetech.Stage.Modèle.RechercheStage.Modèle.Stage
import com.example.stagetech.sourceDeDonnées.StageRepository


interface ITrouverStagePresentateur {

    interface Vue {
        fun afficherListeStages(stages: List<Stage>){}

        //
        fun afficherDetailsStage(offreStage: Stage){}
        fun onItemClick(stageId: Int)
        fun showDetailsFragment(stageId: Int)
        fun showFilteredStages(stagesWithCompany: List<Stage>)
       // fun showAllStages(allStages: List<Stage>) {}

        suspend fun voirTousLesStages()
    }

    interface Présentateur {
      //  fun afficherListeStages(offresStages: List<Stage>) {}
       // fun afficherTousStages(offresStages: List<Stage>) {}
        fun onStageClicked(offreStage: Stage) {}
        fun onStageDetailsClicked(offreStage: Stage) {}
        fun onStageSelected(stageId: Int)

        //
        suspend fun getAllStages()

        fun searchByTitle(title: String)
        fun searchByCompany(company: String)

    }




}