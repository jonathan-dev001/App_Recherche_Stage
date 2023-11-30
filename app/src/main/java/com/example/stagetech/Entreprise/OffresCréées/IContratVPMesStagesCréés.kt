package com.example.stagetech.Entreprise.OffresCréées

import com.example.stagetech.Stage.Modèle.RechercheStage.Modèle.Stage

interface IContratVPMesStagesCréés {

    interface IVueMesStagesCréés {
        fun afficherStagesCréés(listestagesCréés: List<Stage>?)
    }

    interface IPresentateurMesStagesCréés {
        fun obtenirStagesCréés()
    }
}
