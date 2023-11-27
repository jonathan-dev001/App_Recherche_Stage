package com.example.stagetech.Entité

import com.example.stagetech.Stage.Modèle.RechercheStage.Modèle.Stage

data class Étudiant (

    val idÉtudiant: Int,
    var nom: String,
    var prénom: String,
    var description: String,
    var courriel: String,
    var adresse: String,
    var collège: String,
    var spécialité: String,
    var disponibilité: String,
    var bulletinScolaire : String,
    var Cv : String,
    var mesApplications: MutableList<Stage> = mutableListOf(), //ajuster pour candidature -> mesCandidatures: MutableList<Candidature> = mutableListOf()
    var stagesEnregistrés: MutableList<Stage> = mutableListOf()



 )

