package com.example.stagetech.Entité

data class Entreprise(
    val id: String,
    val nom: String,
    val adresse: String,
    val description: String,
    val offreDeStages: List<Stage> = mutableListOf()
)