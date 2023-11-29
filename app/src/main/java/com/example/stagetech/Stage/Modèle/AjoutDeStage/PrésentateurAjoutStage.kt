package com.example.stagetech.Stage.Modèle.AjoutDeStage

import com.example.stagetech.Entité.Entreprise
import com.example.stagetech.Entité.Étudiant
import com.example.stagetech.Stage.Modèle.RechercheStage.Modèle.Stage
import com.google.firebase.database.DatabaseReference
import com.google.firebase.database.FirebaseDatabase

class PrésentateurAjoutStage(var vue: IContratVPAjoutStage.Vue) :
    IContratVPAjoutStage.Présentateur {

    private val dbRéf: DatabaseReference = FirebaseDatabase.getInstance().getReference("stages")


    override fun VoirlistesDeStages() {

    }

    override fun AjouterStage(
        titreStage: String,
        nomEntreprise: String,
        logoEntreprise: Int,
        localisation: String,
        salaire: Double,
        descriptionPoste: String,
        taches: String,
        competences: String,
        modeStage: String
    ) {
        val idstage = dbRéf.push().key!!
//        val logoEntreprise = findEntrepriseByName(nomEntreprise).getL
        val nouveaustage = Stage(idstage, titreStage, nomEntreprise, logoEntreprise, localisation, salaire, descriptionPoste, taches, competences, modeStage )
//

        dbRéf.child(idstage).setValue(nouveaustage)
            .addOnSuccessListener {
                vue.affichermessageCreationstageAvecSucces(nouveaustage)
            }
            .addOnFailureListener {
                vue.affichermessageErreur("Erreur: ${it.message}")
            }    }
}
