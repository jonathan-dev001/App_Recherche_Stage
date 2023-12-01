package com.example.stagetech.sourceDeDonnées

import android.content.ContentValues
import android.content.Context
import com.example.stagetech.Entité.Étudiant

class ÉtudiantRepository (private val context: Context){

    private val dbHelper = SQLiteHelper(context )

    fun ajouterÉtudiant(étudiant: Étudiant) {
        val db = dbHelper.writableDatabase
        db.beginTransaction()

        val values = ContentValues().apply {
            put("nom", étudiant.nom)
            put("prénom", étudiant.prénom)
            put("description", étudiant.description)
            put("courriel", étudiant.courriel)
            put("adresse", étudiant.adresse)
            put("collège", étudiant.collège)
            put("spécialité", étudiant.spécialité)
            put("disponibilité", étudiant.disponibilité)
            put("bulletinScolaire", étudiant.bulletinScolaire)
            put("Cv", étudiant.Cv)

        }
        db.insert("étudiants", null, values)
        db.setTransactionSuccessful()
        db.endTransaction()
        db.close()
    }

//    private fun ajouterStageÀMesApplications(étudiantId: Int, stageId: Int) {
//        val db = dbHelper.writableDatabase
//        val values = ContentValues().apply {
//            put(COLUMN_ÉTUDIANT_ID, étudiantId)
//            put(COLUMN_STAGE_ID, stageId)
//        }
//
//        // Insert the association into the table linking étudiants to stages (assuming you have such a table)
//        db.insert(TABLE_ÉTUDIANTS_STAGES, null, values)
//
//        db.close()
//    }







//    fun getÉtudiants(): List<Étudiant> {
//        val étudiants = mutableListOf<Étudiant>()
//        val db = dbHelper.readableDatabase
//        val cursor = db.rawQuery("SELECT * FROM ${SQLiteHelper.étudiants.TABLE_NAME}", null)
//
//        while (cursor.moveToNext()) {
//            // Map cursor values to Etudiant properties
//            val étudiant = Étudiant(/* Map cursor values */)
//            étudiants.add(étudiant)
//        }
//
//        cursor.close()
//        db.close()
//        return étudiants
//    }

}