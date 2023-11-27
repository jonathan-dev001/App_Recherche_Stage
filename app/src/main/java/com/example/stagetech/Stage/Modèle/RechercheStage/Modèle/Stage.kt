package com.example.stagetech.Stage.Modèle.RechercheStage.Modèle

import com.example.stagetech.Entité.Candidature
import com.example.stagetech.Entité.Entreprise

data class Stage (
    val idStage: Int,
    val titreStage: String,
    val nomEntreprise: Entreprise?,
    val logoEntreprise: Int,
    val localisation: String,
    val salaire: Double,
  //  val description: String,
    val descriptionPoste: String,
    val taches: String,
    val competences: String,
    val modeStage: String,
    var candidaturesÉtudiantes: MutableList<Candidature> = mutableListOf(),
){


}