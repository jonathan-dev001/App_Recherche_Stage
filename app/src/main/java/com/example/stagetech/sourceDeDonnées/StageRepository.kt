package com.example.stagetech.sourceDeDonnées

import android.content.ContentValues
import android.content.Context
import com.example.stagetech.R
import com.example.stagetech.Stage.Modèle.RechercheStage.Modèle.Stage



class StageRepository (private val context: Context){


    private val dbHelper = SQLiteHelper(context)

    fun ajouterStage(stage: Stage) {
        val db = dbHelper.writableDatabase
        val values = ContentValues().apply {
            put("titreStage", stage.titreStage)
            put("nomEntreprise", stage.nomEntreprise)
            put("logoEntreprise", stage.logoEntreprise)
            put("localisation", stage.localisation)
            put("salaire", stage.salaire)
            put("descriptionPoste", stage.descriptionPoste)
            put("taches", stage.taches)
            put("competences", stage.competences)
            put("modeStage", stage.modeStage)


        }
        db.insert("stages", null, values)
        db.close()

}

    fun getImageResourceIdFromCompanyName(companyName: String): Int {
        return when (companyName.toLowerCase()) {
            "cwp" -> R.drawable.cwp
            "workland" -> R.drawable.workland
            "apple" -> R.drawable.apple
            "giro" -> R.drawable.giro
            // Add more cases for other companies as needed
            else -> R.drawable.default_logo // Default image for unknown companies
        }}

}