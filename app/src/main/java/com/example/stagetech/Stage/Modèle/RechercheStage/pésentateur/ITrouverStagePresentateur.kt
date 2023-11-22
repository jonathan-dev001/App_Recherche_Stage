package com.example.stagetech.Stage.Modèle.RechercheStage.pésentateur

import com.example.stagetech.Stage.Modèle.RechercheStage.Modèle.Stage


interface ITrouverStagePresentateur {

    interface Vue {
        fun afficherListeStages(offresStages: List<Stage>){}
        fun afficherDetailsStage(offreStage: Stage){}
    }

    interface Présentateur {
        fun afficherListeStages(offresStages: List<Stage>){}
        fun onStageClicked(offreStage: Stage){}
        fun onStageDetailsClicked(offreStage: Stage){}
    }




}