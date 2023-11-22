package com.example.stagetech.sourceDeDonnées

import com.example.stagetech.Entité.Entreprise
import com.example.stagetech.Stage.Modèle.RechercheStage.Modèle.Stage
import com.example.stagetech.R

class sourcedonnées {

    private val listesDeStage: MutableList<Stage> = mutableListOf()
    private val listesDEntreprises: MutableList<Entreprise> = mutableListOf()

    init {

        // Exemple : Ajout de quelques entreprises fictives
        ajouterEntreprise(Entreprise(1, "CWP Energy", "Description A", "AdresseA.com","rue A, QC"))
        ajouterEntreprise(Entreprise(2, "workland", "Description B", "AdresseB.com","rue B, QC"))
        ajouterEntreprise(Entreprise(3, "Apple", "Description B", "AdresseB.com","rue B, QC"))

        // Exemple : Ajout de quelques offres de stage fictives
        ajouterOffreStage(
            Stage(1,"Analyste développeur Python", getNomEntrepriseById(1), R.drawable.cwp, "Montréal, QC", 1.0,"Nous recherchons actuellement un développeur ou une développeuse \nde logiciels intermédiaire/sénior pour compléter notre équipe de Montréal.\n" +
                "\n" +
                "Tu souhaites rejoindre l'équipe d'un leader mondial en technologie?", "hybrid")
        )
        ajouterOffreStage(
            Stage(2, "Développeur(euse)logiciel Java", getNomEntrepriseById(2), R.drawable.workland, "Montréal, QC", 2.0,"Nous recherchons actuellement un développeur\n ou une développeuse de logiciels intermédiaire/sénior pour compléter notre équipe de Montréal.\n" +
                "\n" +
                "Tu souhaites rejoindre l'équipe d'un leader mondial en technologie?", "télétravail")
        )
        ajouterOffreStage(
            Stage(3, "Développeur C#", getNomEntrepriseById(3), R.drawable.p, "Montréal, QC", 2.0,"Nous recherchons actuellement un développeur ou une développeuse\n de logiciels intermédiaire/sénior pour compléter notre équipe de Montréal.\n" +
                "\n" +
                "Tu souhaites rejoindre l'équipe d'un leader mondial en technologie?", "hybrid")
        )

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