package com.example.stagetech.Stage.Modèle.AjoutDeStage

import com.example.stagetech.Entité.Entreprise
import com.example.stagetech.Entité.Étudiant
import com.example.stagetech.Stage.Modèle.RechercheStage.Modèle.Stage
import com.example.stagetech.sourceDeDonnées.StageRepository


class PrésentateurAjoutStage(private val repository: StageRepository, private var vue: IContratVPAjoutStage.Vue) : IContratVPAjoutStage.Présentateur {



    override fun VoirlistesDeStages() {

    }

     fun ajouterStage(stage: Stage) {
            repository.ajouterStage(stage)
            vue.affichermessageSucces()
     }



//    override fun AjouterStage(
//        titreStage: String,
//        nomEntreprise: String,
//        logoEntreprise: Int,
//        localisation: String,
//        salaire: Double,
//        descriptionPoste: String,
//        taches: String,
//        competences: String,
//        modeStage: String
//    ) {
////        val logoEntreprise = findEntrepriseByName(nomEntreprise).getL
//        val nouveaustage = Stage(idstage, titreStage, nomEntreprise, logoEntreprise, localisation, salaire, descriptionPoste, taches, competences, modeStage )
////
//
//        dbRéf.child(idstage).setValue(nouveaustage)
//            .addOnSuccessListener {
//                vue.affichermessageCreationstageAvecSucces(nouveaustage)
//            }
//            .addOnFailureListener {
//                vue.affichermessageErreur("Erreur: ${it.message}")
//            }    }
}
