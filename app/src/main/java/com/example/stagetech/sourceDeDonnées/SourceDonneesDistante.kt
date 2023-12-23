package com.example.stagetech.sourceDeDonnées

import com.example.stagetech.Api.ApiService
import com.example.stagetech.Entité.Étudiant
import com.example.stagetech.Entité.Entreprise
import com.example.stagetech.Stage.Modèle.RechercheStage.Modèle.Stage


class SourceDonneesDistante(private val apiService: ApiService) : InterfaceSourceDonnées.Distante {
    override suspend fun obtenirStages(): List<Stage> {
        return apiService.obtenirStages().execute().body() ?: emptyList()
    }

    override suspend fun modifierStage(code: String, nouveauStage: Stage): Boolean {
        val response = apiService.miseAJourStage(code, nouveauStage).execute()
        return response.isSuccessful
    }

    override suspend fun obtenirStageParCode(code: String): Stage? {
        return apiService.obtenirStageParCode(code).execute().body()
    }

    override suspend fun creerStage(stage: Stage): Boolean {
        val response = apiService.creerStage(stage).execute()
        return response.isSuccessful
    }

    override suspend fun supprimerOffreStage(code: String): Boolean {
        val response = apiService.supprimerStage(code).execute()
        return response.isSuccessful
    }

    override suspend fun obtenirEntreprises(): List<Entreprise> {
        return apiService.obtenirEntreprises().execute().body() ?: emptyList()
    }

    override suspend fun obtenirEtudiants(): List<Étudiant> {
        return apiService.obtenirEtudiants().execute().body() ?: emptyList()
    }


    override suspend fun obtenirStagesParEntrepriseId(entrepriseId: Int): List<Stage> {
        return apiService.obtenirStagesParEntreprisesId(entrepriseId).execute().body() ?: emptyList()
    }


    override suspend fun creerEtudiant(etudiant: Étudiant): Boolean {
        val response = apiService.creerEtudiant(etudiant)
        return response.isExecuted
    }

    override suspend fun creerStageParEntrepriseId(entrepriseId: Int, stage: Stage): Boolean {
        TODO("Not yet implemented")
    }


    override suspend fun creerEntreprise(entreprise: Entreprise): Boolean {
        val response = apiService.creerEntreprise(entreprise)
        return response.isExecuted
    }

    override suspend fun supprimerCandidature(
        entrepriseId: Int,
        codeStage: String,
        candidatureId: Int
    ): Boolean {
        TODO("Not yet implemented")
    }

    override suspend fun rechercheStagesParTitre(titre: String): List<Stage> {
        return try {
            val stages = obtenirStages()
            stages.filter { it.titreStage.contains(titre, ignoreCase = true) }
        } catch (e: Exception) {
            emptyList()
        }
    }

    override suspend fun rechercheStagesParCompagnie(company: String): List<Stage> {
        return try {
            val stages = obtenirStages()
            stages.filter { it.nomEntreprise.contains(company, ignoreCase = true) }
        } catch (e: Exception) {
            emptyList()
        }
    }

    /*
        override suspend fun modifierEtatCandidature(candidatureId: Int, nouvelEtat: String): Boolean {
            return try {
                val response = apiService.modifierEtatCandidature(candidatureId, nouvelEtat)
                response.isExecuted
            } catch (e: Exception) {
                // Gérer les erreurs, par exemple les exceptions réseau
                e.printStackTrace()
                false
            }
        }*/
}
