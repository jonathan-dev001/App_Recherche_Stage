package com.example.appstagetech.présentation.etudiant

import com.example.appstagetech.présentation.candidature.candidature

data class etudiant(
    val id: Int,
    val nom: String,
    val prenom: String,
    val email: String,
    val candidatures: MutableList<candidature> = mutableListOf()
)
