package com.example.appstagetech.présentation.stage

interface RechercheStageContract {
        interface View {
            fun afficherListeStages(offresStages: List<stage>)
            fun afficherDetailsStage(offreStage: stage)
        }

        interface Presenter {
            fun loadOffresStages(offresStages: List<stage>)
            fun onStageClicked(offreStage: stage)
            fun onStageDetailsClicked(offreStage: stage)
        }
    }

