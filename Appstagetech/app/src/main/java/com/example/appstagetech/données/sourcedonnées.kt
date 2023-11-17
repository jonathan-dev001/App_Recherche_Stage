package com.example.appstagetech.données

import com.example.appstagetech.présentation.candidature.candidature
import com.example.appstagetech.présentation.entreprise.entreprise
import com.example.appstagetech.présentation.etudiant.etudiant
import com.example.appstagetech.présentation.stage.stage

class sourcedonnées {

        private val entreprises: MutableList<entreprise> = mutableListOf()
        private val etudiants: MutableList<etudiant> = mutableListOf()
        private val candidatures: MutableList<candidature> = mutableListOf()
        private val offresStages: MutableList<stage> = mutableListOf()


    init {

            ajouterEntreprise(entreprise(1, "Google", "Entreprise google", "US"))
            ajouterEntreprise(entreprise(2, "Apple", "entreprise apple", "US"))


            ajouterEtudiant(etudiant(1, "Lachance", "Émilie", "e.lachance@gmail.com"))
            ajouterEtudiant(etudiant(2, "Michaud", "Rosalie", "r.michaud@gmail.com"))


            ajouterOffreStage(stage(1, getEntrepriseById(1), "Developpeur", "Développement d'une application mobile", 1000.0))
            ajouterOffreStage(stage(2, getEntrepriseById(2), "Designer architecte", "Design de l'architecture ", 1200.0))


            ajouterCandidature(candidature(1, getEtudiantById(1), "etu1.pdf", getOffreStageById(1), System.currentTimeMillis(), "En attente"))
            ajouterCandidature(candidature(2, getEtudiantById(2), "etu2.pdf", getOffreStageById(2), System.currentTimeMillis(), "Acceptée"))
        }





        fun rechercherStages(query: String): List<stage> {
            return offresStages.filter {
                it.titre.contains(query, ignoreCase = true) ||
                        it.description.contains(query, ignoreCase = true) ||
                        it.entreprise?.nom?.contains(query, ignoreCase = true) ?: false
            }
        }

        fun getDescriptionStageById(stageId: Int): String? {
            val stage = offresStages.find { it.id == stageId }
            return stage?.description
         }

        fun ajouterEntreprise(entreprise: entreprise) {
             entreprises.add(entreprise)
         }

         fun obtenirEntreprises(): List<entreprise> {
             return entreprises
         }

        fun ajouterCandidature(candidature: candidature) {
             candidatures.add(candidature)
         }

        fun obtenirCandidatures(): List<candidature> {
             return candidatures
        }

        fun ajouterEtudiant(etudiant: etudiant) {
             etudiants.add(etudiant)
        }

        fun obtenirEtudiants(): List<etudiant> {
            return etudiants
        }

        fun ajouterOffreStage(stage: stage) {
            offresStages.add(stage)
        }

        fun obtenirOffresStages(): List<stage> {
            return offresStages
        }





        private fun getEtudiantById(id: Int): etudiant? {
            return etudiants.find { it.id == id }
        }


        fun getOffreStageById(id: Int): stage? {
            return offresStages.find { it.id == id }
        }

         private fun getEntrepriseById(id: Int): entreprise? {
             return entreprises.find { it.id == id }
        }

        private fun getCandidatureById(id: Int): candidature? {
            return candidatures.find { it.id == id }
        }

}