package com.example.stagetech.Entité

import com.example.stagetech.Stage.Modèle.RechercheStage.Modèle.Stage

data class Étudiant (

    val idÉtudiant: Int,
    val nom: String,
    val prénom: String,
    val description: String,
    val courriel: String,
    val adresse: String,
    val collège: String,
    val spécialité: String,
    val disponibilité: String,
    val bulletinScolaire : String,
    val Cv : String,
    val mesApplications: MutableList<Stage> = mutableListOf(),
    val stagesEnregistrés: MutableList<Stage> = mutableListOf()



 )