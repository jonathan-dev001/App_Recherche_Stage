package com.example.stagetech.sourceDeDonnées

import android.database.Cursor
import com.example.stagetech.Entité.Candidature
import com.example.stagetech.Entité.Étudiant

class SourceDonnéesLocale(private val donnéesBd: DonnéesBd) : InterfaceSourceDonnées.Local {
    /* override suspend fun obtenirCandidaturesLocales(): List<Candidature> {
         donnéesBd.ouvrir()
         val cursor = donnéesBd.obtenirTousLesCandidatures()
         val listeCandidatures = mutableListOf<Candidature>()

         while (cursor.moveToNext()) {
             val candidature = construireCandidatureDepuisCursor(cursor)
             listeCandidatures.add(candidature)
         }

         cursor.close()
         donnéesBd.fermer()
         return listeCandidatures
     }*/

    override suspend fun enregistrerCandidatureLocale(candidature: Candidature): Boolean {
        donnéesBd.ouvrir()
        val idCandidature = donnéesBd.insererCandidature(candidature)
        donnéesBd.fermer()
        return idCandidature != -1L
    }

    override suspend fun supprimerCandidatureLocale(candidatureId: Int): Boolean {
        donnéesBd.ouvrir()
        val nombreDeLignesSupprimées = donnéesBd.supprimerCandidature(candidatureId)
        donnéesBd.fermer()
        return nombreDeLignesSupprimées > 0
    }
    /*
        private fun construireCandidatureDepuisCursor(cursor: Cursor): Candidature {
            donnéesBd.ouvrir()
            val idCandidature = cursor.getInt(cursor.getColumnIndexOrThrow(Contrat.EntréeCandidature.COLONNE_ID))
            val idStage = cursor.getInt(cursor.getColumnIndexOrThrow(Contrat.EntréeCandidature.COLONNE_ID_STAGE))
            val idEtudiant = cursor.getInt(cursor.getColumnIndexOrThrow(Contrat.EntréeCandidature.COLONNE_ID_ÉTUDIANT))
            val cv = cursor.getString(cursor.getColumnIndexOrThrow(Contrat.EntréeCandidature.COLONNE_CV))
            val releveNotes = cursor.getString(cursor.getColumnIndexOrThrow(Contrat.EntréeCandidature.COLONNE_RELEVÉ_NOTES))
            val etat = cursor.getString(cursor.getColumnIndexOrThrow(Contrat.EntréeCandidature.COLONNE_ÉTAT))
            val etudiant = obtenirEtudiantParId(idEtudiant)
            donnéesBd.fermer()

            return Candidature(idCandidature, idStage, etudiant, cv, releveNotes, etat)
        }*/

    /*
    private fun obtenirEtudiantParId(idEtudiant: Int): Étudiant {


    }*/

}

