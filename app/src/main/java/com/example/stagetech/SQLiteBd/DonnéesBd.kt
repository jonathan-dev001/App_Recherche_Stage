package com.example.stagetech.sourceDeDonnées

import android.content.ContentValues
import android.content.Context
import android.database.Cursor
import android.database.SQLException
import android.database.sqlite.SQLiteDatabase
import androidx.compose.runtime.snapshots.readable
import com.example.stagetech.Entité.Candidature
import android.database.sqlite.SQLiteOpenHelper
import com.example.stagetech.SQLiteBd.DatabaseHelper

class DonnéesBd(context: Context) {

    private val assistantBaseDonnees = DatabaseHelper(context)
    private lateinit var baseDonnees: SQLiteDatabase

    @Throws(SQLException::class)
    fun ouvrir() {
        baseDonnees = assistantBaseDonnees.writableDatabase
    }

    fun fermer() {
        assistantBaseDonnees.close()
    }

    // Ajuster la fonction pour ajouter plus de valeurs
    fun insererStage(titre: String, description: String): Long {
        val valeurs = ContentValues().apply {
            put(Contrat.EntréeStage.COLONNE_TITRE, titre)
            put(Contrat.EntréeStage.COLONNE_DESCRIPTION_POSTE, description)
        }
        return baseDonnees.insert(Contrat.EntréeStage.NOM_TABLE, null, valeurs)
    }
    /*
     ajouter d'autres fonctions, ex.: pour insérer des candidatures, étudiant, entreprises, et +
     */

    // Obtention de tous les stages de la base de données
    fun obtenirTousLesStages(): Cursor {
        val requete = "SELECT * FROM ${Contrat.EntréeStage.NOM_TABLE}"
        return baseDonnees.rawQuery(requete, null)
    }

    //obtenir toutes candidatures
    fun obtenirTousLesCandidatures(): Cursor {
        val requete = "SELECT * FROM ${Contrat.EntréeCandidature.NOM_TABLE}"
        return baseDonnees.rawQuery(requete, null)
    }

    //obtenir toutes les candidatures d'Un stage
    fun obtenirCandidaturesParStageId(stageId: Int): Cursor {
        val requete = "SELECT * FROM ${Contrat.EntréeCandidature.NOM_TABLE} WHERE ${Contrat.EntréeCandidature.COLONNE_ID_STAGE} = $stageId"
        return baseDonnees.rawQuery(requete, null)
    }

    //obtenir toutes les candidatures d'un étudiant
    fun obtenirCandidaturesParÉtudiantId(étudiantId: Int): Cursor {
        val requete = "SELECT * FROM ${Contrat.EntréeCandidature.NOM_TABLE} WHERE ${Contrat.EntréeCandidature.COLONNE_ID_ÉTUDIANT} = $étudiantId"
        return baseDonnees.rawQuery(requete, null)
    }

    fun insererCandidature(candidature: Candidature): Long {
        val values = ContentValues().apply {
            put(Contrat.EntréeCandidature.COLONNE_ID_STAGE, candidature.id_stage)
            put(Contrat.EntréeCandidature.COLONNE_ID_ÉTUDIANT, candidature.etudiant.idÉtudiant)
            put(Contrat.EntréeCandidature.COLONNE_CV, candidature.cv)
            put(Contrat.EntréeCandidature.COLONNE_RELEVÉ_NOTES, candidature.relevé_notes)
            put(Contrat.EntréeCandidature.COLONNE_ÉTAT, candidature.état)
        }

        return baseDonnees.insert(Contrat.EntréeCandidature.NOM_TABLE, null, values)
    }

    fun supprimerCandidature(candidatureId: Int): Int {
        return baseDonnees.delete(
            Contrat.EntréeCandidature.NOM_TABLE,
            "${Contrat.EntréeCandidature.COLONNE_ID} = ?",
            arrayOf(candidatureId.toString())
        )
    }

}