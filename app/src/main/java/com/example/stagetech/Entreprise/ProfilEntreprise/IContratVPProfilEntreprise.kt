package com.example.stagetech.Entreprise.ProfilEntreprise

import com.example.stagetech.Entité.Entreprise
import com.example.stagetech.Stage.Modèle.RechercheStage.Modèle.Stage

interface IContratVPProfilEntreprise {

    interface IVueProfilEntreprise {
        fun InformationsEntreprise(entreprise: Entreprise)
        abstract fun voirStagesCréés(listestagesCréés: Stage?)
    }

    interface IPresentateurProfilEntreprise {
        fun InformationsEntreprise(idEntreprise: Int)

        fun voirStagesCréés(){
        }
        fun modifierInformationsEntreprise(
            nouveauNom: String,
            nouvelleDescription: String,
            nouveauNombreEmployés: String,
            nouvelEmailHR: String,
            nouveauSiteWeb: String,
            nouvelleAdresse: String
        )
    }
}