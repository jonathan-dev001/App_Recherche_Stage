package com.example.stagetech.sourceDeDonnées

import android.content.Context
import android.util.Log
import com.example.stagetech.sourceDeDonnées.SQLiteHelper.entreprises.COLUMN_EMAIL_HR
import com.example.stagetech.sourceDeDonnées.SQLiteHelper.entreprises.COLUMN_NOM

class EntrepriseRepository (private val context: Context){

    private val dbHelper = SQLiteHelper(context)

    fun getEmailRH(nomEntreprise : String): String {
        val db = dbHelper.readableDatabase

        val cursor = db.query(
            "entreprises",
            arrayOf(COLUMN_EMAIL_HR),
            "$COLUMN_NOM  = ?",
            arrayOf(nomEntreprise),
            null,
            null,
            null
        )

        var hrEmail = ""

        if (cursor.moveToFirst()) {
            val columnIndex = cursor.getColumnIndex(COLUMN_EMAIL_HR)
            hrEmail = cursor.getString(columnIndex)
        }

        cursor.close()
        db.close()
        Log.d("EmailDebug", "Company: $nomEntreprise, HR Email: $hrEmail")

        return hrEmail
    }

}