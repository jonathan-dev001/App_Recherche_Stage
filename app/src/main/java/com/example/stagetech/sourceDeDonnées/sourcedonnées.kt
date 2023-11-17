package com.example.stagetech.sourceDeDonnées

import com.example.stagetech.Entité.Entreprise
import com.example.stagetech.Stage.Modèle.Modèle.Stage
import com.example.stagetech.R

class sourcedonnées {

    private val listesDeStage: MutableList<Stage> = mutableListOf()
    private val listesDEntreprises: MutableList<Entreprise> = mutableListOf()

    init {

        // Exemple : Ajout de quelques entreprises fictives
        ajouterEntreprise(Entreprise(1, "Entreprise A", "Description A", "AdresseA.com","rue A, QC"))
        ajouterEntreprise(Entreprise(2, "Entreprise B", "Description B", "AdresseB.com","rue B, QC"))

        // Exemple : Ajout de quelques offres de stage fictives
        ajouterOffreStage(Stage(1,"python", getNomEntrepriseById(1), R.drawable.cwp, "localisation A", 1.0,"description A", "hybrid"))
        ajouterOffreStage(Stage(2, "JAva", getNomEntrepriseById(2), R.drawable.workland, "localisation B", 2.0,"description B", "tele-travail"))
        ajouterOffreStage(Stage(3, "C#", getNomEntrepriseById(3), R.drawable.p, "localisation C", 2.0,"description C", "on site"))

    }


    fun ajouterEntreprise(entreprise: Entreprise) {
        listesDEntreprises.add(entreprise)
    }

    fun obtenirEntreprises(): List<Entreprise> {
        return listesDEntreprises
    }

    fun rechercherStages(query: String): List<Stage> {
        // Implémentez la logique de recherche en fonction de la query
        return listesDeStage.filter { it.titreStage.contains(query, ignoreCase = true) }
    }




    fun getDescriptionStageById(stageId: Int): String? {
        val stage = listesDeStage.find { it.idStage == stageId }
        return stage?.description
    }
    fun getNomEntrepriseById(stageId: Int): String? {
        val entreprise = listesDEntreprises.find { it.idEntreprise == stageId }
        return entreprise?.nomEntreprise
    }


    fun ajouterOffreStage(stage: Stage) {
        listesDeStage.add(stage)
    }


    fun obtenirOffresStages(): List<Stage> {
        return listesDeStage
    }


    // Méthode pour obtenir une offre de stage par ID
    fun getOffreStageById(id: Int): Stage? {
        return listesDeStage.find { it.idStage == id }
    }

    private fun getEntrepriseById(id: Int): Entreprise? {
        return listesDEntreprises.find { it.idEntreprise == id }
    }


}