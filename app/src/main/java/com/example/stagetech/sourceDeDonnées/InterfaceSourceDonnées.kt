package com.example.stagetech.sourceDeDonnées

import com.example.stagetech.Entité.Entreprise
import com.example.stagetech.Entité.Étudiant
import com.example.stagetech.Stage.Modèle.RechercheStage.Modèle.Stage

interface InterfaceSourceDonnées {
    interface Distante {
        suspend fun obtenirStages(): List<Stage>
        suspend fun modifierStage(code: String, nouveauStage: Stage): Any
        suspend fun obtenirStageParCode(code: String): Stage?
        suspend fun creerStage(stage: Stage): Boolean
        suspend fun supprimerOffreStage(code: String): Boolean
        suspend fun obtenirEntreprises(): List<Entreprise>
        suspend fun obtenirEtudiants(): List<Étudiant>

        suspend fun obtenirStagesParEntrepriseId(entrepriseId: Int): List<Stage>


        suspend fun creerEtudiant(etudiant: Étudiant): Boolean
        suspend fun creerStageParEntrepriseId(entrepriseId: Int, stage: Stage): Boolean

        suspend fun creerEntreprise(entreprise: Entreprise): Boolean


        suspend fun supprimerCandidature(entrepriseId: Int, codeStage: String, candidatureId: Int): Boolean
        suspend fun rechercheStagesParTitre(titre: String): List<Stage>
        suspend fun rechercheStagesParCompagnie(company: String): List<Stage>

        //suspend fun modifierEtatCandidature(candidatureId: Int, nouvelEtat: String): Boolean
    }

    interface Local{
        /*  suspend fun obtenirCandidaturesLocales(): List<Candidature>*/
        suspend fun supprimerCandidatureLocale(candidatureId: Int): Boolean

    }
}
