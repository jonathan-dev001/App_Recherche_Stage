package com.example.appstagetech.présentation.stage

import com.example.appstagetech.présentation.candidature.candidature
import com.example.appstagetech.présentation.entreprise.entreprise

data class stage(
    val id: Int,
    val entreprise: entreprise?,
    val titre: String,
    val description: String,
    val salaire: Double,
    val candidatures: MutableList<candidature> = mutableListOf()
)
