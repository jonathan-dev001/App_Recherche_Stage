package com.example.stagetech.présentation.AjoutStage

import com.example.stagetech.Entité.Stage

interface IContratVPAjoutStage {

        interface IVueAjoutStage {
            fun afficherConfirmation()
        }

        interface IPresentateurAjoutStage {
            fun publierStage(stage: Stage)
        }
    }

