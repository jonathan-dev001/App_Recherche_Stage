package com.example.appstagetech.présentation.candidature

import com.example.appstagetech.présentation.etudiant.etudiant
import com.example.appstagetech.présentation.stage.stage

data class candidature(
    val id: Int,
    val etudiant: etudiant?,
    val cv: String,
    val offreStage: stage?,
    val dateSoumission: Long,
    val statut: String
)
