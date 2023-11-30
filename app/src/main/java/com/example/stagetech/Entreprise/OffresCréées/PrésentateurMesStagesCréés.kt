package com.example.stagetech.Entreprise.OffresCréées

import com.example.stagetech.Stage.Modèle.RechercheStage.Modèle.Stage
import com.example.stagetech.sourceDeDonnées.sourcedonnées

class PrésentateurMesStagesCréés(
    private val vue: IContratVPMesStagesCréés.IVueMesStagesCréés,
    private val sourceDonnees: sourcedonnées
) : IContratVPMesStagesCréés.IPresentateurMesStagesCréés {

    override fun obtenirStagesCréés() {
        val listestagesCréés: List<Stage>? = sourceDonnees.getStagesCréésParEntreprise(1 )
        vue.afficherStagesCréés(listestagesCréés)
    }
}
