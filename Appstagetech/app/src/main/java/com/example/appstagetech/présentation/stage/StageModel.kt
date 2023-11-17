package com.example.appstagetech.présentation.stage

import com.example.appstagetech.présentation.candidature.candidature
import com.example.appstagetech.présentation.entreprise.entreprise

class StageModel(
    id: Int,
    entreprise: entreprise?,
    titre: String,
    description: String,
    salaire: Double,
    candidatures: MutableList<candidature>
) {

}
