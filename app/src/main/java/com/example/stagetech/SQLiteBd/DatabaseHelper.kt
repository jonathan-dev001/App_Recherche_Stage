package com.example.stagetech.SQLiteBd

import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

class DatabaseHelper(context: Context) : SQLiteOpenHelper(context, NOM_BASE_DE_DONNEES, null, VERSION_BASE_DE_DONNEES) {

    companion object {
        const val VERSION_BASE_DE_DONNEES = 1
        const val NOM_BASE_DE_DONNEES = "StageTech.db"
    }

    private val CREER_ENTREE_STAGE =
        "CREATE TABLE ${Contrat.EntréeStage.NOM_TABLE} (" +
                "${Contrat.EntréeStage.COLONNE_ID} INTEGER PRIMARY KEY," +
                "${Contrat.EntréeStage.COLONNE_ID_ENTREPRISE} INTEGER," +
                "${Contrat.EntréeStage.COLONNE_TITRE} TEXT," +
                "${Contrat.EntréeStage.COLONNE_LOCALISATION} TEXT," +
                "${Contrat.EntréeStage.COLONNE_SALAIRE} INTEGER," +
                "${Contrat.EntréeStage.COLONNE_DESCRIPTION_POSTE} TEXT," +
                "${Contrat.EntréeStage.COLONNE_TACHES} TEXT," +
                "${Contrat.EntréeStage.COLONNE_COMPETENCES} TEXT," +
                "${Contrat.EntréeStage.COLONNE_MODE_STAGE} TEXT," +
                "FOREIGN KEY(${Contrat.EntréeStage.COLONNE_ID_ENTREPRISE}) REFERENCES ${Contrat.EntréeEntreprise.NOM_TABLE}(${Contrat.EntréeEntreprise.COLONNE_ID})" +
                ")"


    private val SUPPRIMER_ENTREE_STAGE = "DROP TABLE IF EXISTS ${Contrat.EntréeStage.NOM_TABLE}"


    private val CREER_ENTREE_ENTREPRISE =
        "CREATE TABLE ${Contrat.EntréeEntreprise.NOM_TABLE} (" +
                "${Contrat.EntréeEntreprise.COLONNE_ID} INTEGER PRIMARY KEY," +
                "${Contrat.EntréeEntreprise.COLONNE_NOM_ENTREPRISE} TEXT," +
                "${Contrat.EntréeEntreprise.COLONNE_DESCRIPTION_ENTREPRISE} TEXT," +
                "${Contrat.EntréeEntreprise.COLONNE_LOGO_ENTREPRISE} TEXT," +
                "${Contrat.EntréeEntreprise.COLONNE_NBR_EMPLOYÉS} INTEGER," +
                "${Contrat.EntréeEntreprise.COLONNE_EMAILHR} TEXT," +
                "${Contrat.EntréeEntreprise.COLONNE_SITE_WEB} TEXT," +
                "${Contrat.EntréeEntreprise.COLONNE_ADRESSE} TEXT" +
                ")"

    private val SUPPRIMER_ENTREE_ENTREPRISE = "DROP TABLE IF EXISTS ${Contrat.EntréeEntreprise.NOM_TABLE}"



    private val CREER_ENTREE_CANDIDATURE =
        "CREATE TABLE ${Contrat.EntréeCandidature.NOM_TABLE} (" +
                "${Contrat.EntréeCandidature.COLONNE_ID} INTEGER PRIMARY KEY," +
                "${Contrat.EntréeCandidature.COLONNE_ID_STAGE} INTEGER," +
                "${Contrat.EntréeCandidature.COLONNE_ID_ÉTUDIANT} INTEGER," +
                "${Contrat.EntréeCandidature.COLONNE_CV} TEXT," +
                "${Contrat.EntréeCandidature.COLONNE_RELEVÉ_NOTES} TEXT," +
                "${Contrat.EntréeCandidature.COLONNE_ÉTAT} TEXT," +
                "FOREIGN KEY(${Contrat.EntréeCandidature.COLONNE_ID_STAGE}) REFERENCES ${Contrat.EntréeStage.NOM_TABLE}(${Contrat.EntréeStage.COLONNE_ID})," +
                "FOREIGN KEY(${Contrat.EntréeCandidature.COLONNE_ID_ÉTUDIANT}) REFERENCES ${Contrat.EntréeÉtudiant.NOM_TABLE}(${Contrat.EntréeÉtudiant.COLONNE_ID})" +
                ")"

    private val SUPPRIMER_ENTREE_CANDIDATURE = "DROP TABLE IF EXISTS ${Contrat.EntréeCandidature.NOM_TABLE}"



    private val CREER_ENTREE_ÉTUDIANT =
        "CREATE TABLE ${Contrat.EntréeÉtudiant.NOM_TABLE} (" +
                "${Contrat.EntréeÉtudiant.COLONNE_ID} INTEGER PRIMARY KEY," +
                "${Contrat.EntréeÉtudiant.COLONNE_NOM} TEXT," +
                "${Contrat.EntréeÉtudiant.COLONNE_PRÉNOM} TEXT," +
                "${Contrat.EntréeÉtudiant.COLONNE_DESCRIPTION} TEXT," +
                "${Contrat.EntréeÉtudiant.COLONNE_COURRIEL} TEXT," +
                "${Contrat.EntréeÉtudiant.COLONNE_ADRESSE} TEXT," +
                "${Contrat.EntréeÉtudiant.COLONNE_COLLÈGE} TEXT," +
                "${Contrat.EntréeÉtudiant.COLONNE_SPÉCIALITÉ} TEXT," +
                "${Contrat.EntréeÉtudiant.COLONNE_DISPONIBILITÉS} TEXT," +
                "${Contrat.EntréeÉtudiant.COLONNE_BULLETIN_SCOLAIRE} TEXT," +
                "${Contrat.EntréeÉtudiant.COLONNE_CV} TEXT" +
                ")"

    private val SUPPRIMER_ENTREE_ÉTUDIANT = "DROP TABLE IF EXISTS ${Contrat.EntréeÉtudiant.NOM_TABLE}"

    /*
     Ajouter table disponibilités et plage_horaire
     */
    override fun onCreate(db: SQLiteDatabase) {
        db.execSQL(CREER_ENTREE_STAGE)
        db.execSQL(CREER_ENTREE_ENTREPRISE)
        db.execSQL(CREER_ENTREE_ÉTUDIANT)
        db.execSQL(CREER_ENTREE_CANDIDATURE)
    }
    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
        db.execSQL(SUPPRIMER_ENTREE_STAGE)
        db.execSQL(SUPPRIMER_ENTREE_ENTREPRISE)
        db.execSQL(SUPPRIMER_ENTREE_ÉTUDIANT)
        db.execSQL(SUPPRIMER_ENTREE_CANDIDATURE)
        onCreate(db)
    }

}
