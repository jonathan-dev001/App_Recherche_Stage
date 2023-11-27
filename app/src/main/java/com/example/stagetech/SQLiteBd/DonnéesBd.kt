package com.example.stagetech.SQLiteBd

import android.content.ContentValues
import android.content.Context
import android.database.Cursor
import android.database.SQLException
import android.database.sqlite.SQLiteDatabase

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

}
