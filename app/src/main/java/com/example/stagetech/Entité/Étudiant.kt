package com.example.stagetech.Entité

import com.example.stagetech.Stage.Modèle.RechercheStage.Modèle.Stage

data class Étudiant(

    val idÉtudiant: String?,
    var nom: String,
    var prénom: String,
    //var motDePasse: String,
    var description: String,
    var courriel: String,
    var adresse: String,
    var collège: String,
    var spécialité: String,
    var disponibilité: String,
    var bulletinScolaire: String,
    var Cv: String,
    var mesApplications: MutableList<Stage> = mutableListOf(),
    var stagesEnregistrés: MutableList<Stage> = mutableListOf()



 )

