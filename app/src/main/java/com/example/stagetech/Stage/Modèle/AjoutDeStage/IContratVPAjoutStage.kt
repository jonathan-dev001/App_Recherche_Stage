package com.example.stagetech.Stage.Modèle.AjoutDeStage

import com.example.stagetech.Stage.Modèle.RechercheStage.Modèle.Stage

interface IContratVPAjoutStage {

        interface IVueAjoutStage {
            fun afficherConfirmation()
        }

        interface IPresentateurAjoutStage {
            fun publierStage(stage: Stage)
        }
    }

