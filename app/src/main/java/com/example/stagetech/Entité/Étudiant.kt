package com.example.stagetech.Entité

enum class Dispo {indisponible, dispo, invisible}

 class Étudiant {

    val id: Int? = null
    val nom: String? = null
    val prénom: String? = null
    val description: String? = null
    val adresse: String? = null
    val collège: String? = null
    val spécialité: String? = null
    val disponibilité: String? = null
    val bulletinScolaire : String? = null
    val Cv : String? = null
    val mesApplications: MutableList<Stage>? = null
    val stagesEnregistrés: MutableList<Stage>? = null
    var état : Dispo = Dispo.invisible



 }