package com.example.stagetech.sourceDeDonnées

import com.example.stagetech.Entité.Candidature
import com.example.stagetech.Entité.Entreprise
import com.example.stagetech.Entité.Étudiant
import com.example.stagetech.Stage.Modèle.RechercheStage.Modèle.Stage

interface InterfaceSourceDonnées {
    interface Distante {
        suspend fun obtenirStages(): List<Stage>
        suspend fun obtenirEntreprises(): List<Entreprise>
        suspend fun obtenirEtudiants(): List<Étudiant>
        suspend fun obtenirCandidatures(): List<Candidature>

        suspend fun obtenirStagesParEntrepriseId(entrepriseId: Int): List<Stage>

        suspend fun obtenirCandidaturesParOffreStage(entrepriseId: Int, stageId: Int): List<Candidature>

        suspend fun obtenirCandidaturesParEtudiant(etudiantId: Int): List<Candidature>

        suspend fun creerCandidature(candidature: Candidature): Boolean

        suspend fun creerEtudiant(etudiant: Étudiant): Boolean

        suspend fun creerStage(entrepriseId: Int, stage: Stage): Boolean

        suspend fun creerEntreprise(entreprise: Entreprise): Boolean

        suspend fun modifierStage(stageId: Int, nouveauStage: Stage): Boolean

        suspend fun modifierCandidature(etudiantId: Int, candidatureId: Int, nouvelleCandidature: Candidature): Boolean

        suspend fun supprimerCandidature(entrepriseId: Int, stageId: Int, candidatureId: Int): Boolean

        suspend fun supprimerOffreStage(stageId: Int): Boolean

        //suspend fun modifierEtatCandidature(candidatureId: Int, nouvelEtat: String): Boolean
    }

    interface Local{
      /*  suspend fun obtenirCandidaturesLocales(): List<Candidature>*/
        suspend fun enregistrerCandidatureLocale(candidature: Candidature): Boolean
        suspend fun supprimerCandidatureLocale(candidatureId: Int): Boolean

    }
}