package com.example.stagetech.sourceDeDonnées

import com.example.stagetech.Api.ApiService
import com.example.stagetech.Entité.Étudiant
import com.example.stagetech.Entité.Entreprise
import com.example.stagetech.Entité.Candidature
import com.example.stagetech.Stage.Modèle.RechercheStage.Modèle.Stage


class SourceDonnéesDistante(private val apiService: ApiService) : InterfaceSourceDonnées.Distante {
    override suspend fun obtenirStages(): List<Stage> {
        return apiService.obtenirStages().execute().body() ?: emptyList()
    }

    override suspend fun obtenirEntreprises(): List<Entreprise> {
        return apiService.obtenirEntreprises().execute().body() ?: emptyList()
    }

    override suspend fun obtenirEtudiants(): List<Étudiant> {
        return apiService.obtenirEtudiants().execute().body() ?: emptyList()
    }

    override suspend fun obtenirCandidatures(): List<Candidature> {
        return apiService.obtenirCandidatures().execute().body() ?: emptyList()
    }

    override suspend fun obtenirStagesParEntrepriseId(entrepriseId: Int): List<Stage> {
        return apiService.obtenirStagesParEntreprisesId(entrepriseId).execute().body() ?: emptyList()
    }

    override suspend fun obtenirCandidaturesParOffreStage(entreprieId: Int, stageId: Int): List<Candidature> {
        return apiService.obtenirCandidaturesParStage(entreprieId, stageId).execute().body() ?: emptyList()
    }

    override suspend fun obtenirCandidaturesParEtudiant(etudiantId: Int): List<Candidature> {
        return apiService.obtenirCandidaturesParEtudiant(etudiantId).execute().body() ?: emptyList()
    }

    override suspend fun creerCandidature(candidature: Candidature): Boolean {
        val response = apiService.creerCandidature(candidature)
        return response.isExecuted
    }

    override suspend fun creerEtudiant(etudiant: Étudiant): Boolean {
        val response = apiService.creerEtudiant(etudiant)
        return response.isExecuted
    }

    override suspend fun creerStage(entrepriseId: Int, stage: Stage): Boolean {
        val response = apiService.creerStage(entrepriseId , stage)
        return response.isExecuted
    }

    override suspend fun creerEntreprise(entreprise: Entreprise): Boolean {
        val response = apiService.creerEntreprise(entreprise)
        return response.isExecuted
    }

    override suspend fun modifierStage(stageId: Int, nouveauStage: Stage): Boolean {
        return try {
            val response = apiService.mettreAJourStage(stageId, nouveauStage)
            response.isExecuted
        } catch (e: Exception) {
            e.printStackTrace()
            false
        }
    }

    override suspend fun modifierCandidature(etudiantId: Int, candidatureId: Int, nouvelleCandidature: Candidature): Boolean {
        return try {
            val response = apiService.mettreAJourCandidature(etudiantId, candidatureId, nouvelleCandidature)
            response.isExecuted
        } catch (e: Exception) {
            e.printStackTrace()
            false
        }

    }

    override suspend fun supprimerCandidature(entrepriseId: Int, stageId: Int, candidatureId: Int): Boolean {
        return try {
            val response = apiService.supprimerCandidature(entrepriseId, stageId, candidatureId)
            response
        } catch (e: Exception) {
            e.printStackTrace()
            false
        }
    }

    override suspend fun supprimerOffreStage(stageId: Int): Boolean {
        return try {
            val response = apiService.supprimerStage(stageId)
            response.isExecuted
        } catch (e: Exception) {
            e.printStackTrace()
            false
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
