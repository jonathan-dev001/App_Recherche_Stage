package com.example.appstagetech.présentation.entreprise

import com.example.appstagetech.présentation.stage.stage

data class entreprise(
    val id: Int,
    val nom: String,
    val description: String,
    val adresse: String,
    val stages: MutableList<stage> = mutableListOf()
)
