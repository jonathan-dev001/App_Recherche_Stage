package com.example.stagetech.Stage.Modèle.AjoutDeStage

import com.example.stagetech.Stage.Modèle.RechercheStage.Modèle.Stage

class PrésentateurAjoutStage(var vue: IContratVPAjoutStage.IVueAjoutStage) :
    IContratVPAjoutStage.IPresentateurAjoutStage {

    override fun publierStage(stage: Stage) {
        vue.afficherConfirmation()
    }
}
