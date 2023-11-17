package com.example.stagetech.présentation.AjoutStage

import com.example.stagetech.Entité.Stage

class PrésentateurAjoutStage(var vue: IContratVPAjoutStage.IVueAjoutStage) : IContratVPAjoutStage.IPresentateurAjoutStage {

    override fun publierStage(stage: Stage) {
        vue.afficherConfirmation()
    }
}
