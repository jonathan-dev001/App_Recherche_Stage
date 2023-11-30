package com.example.stagetech.Entité

import com.example.stagetech.Stage.Modèle.RechercheStage.Modèle.Stage

data class Entreprise (
    val idEntreprise: Int,
    var nomEntreprise: String,
    var descriptionEntreprise: String,
    var logoEntreprise: Int,
    var nombreEmployés: Int,
    var emailHR : String,
    var siteWeb: String,
    var adresse: String,
    var stagesOfferts: MutableList<Stage>? = mutableListOf(),
    var listestagesCréés: List<Stage> = mutableListOf()


)