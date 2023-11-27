package com.example.stagetech.Api

import com.example.stagetech.Entité.Candidature
import com.example.stagetech.Entité.Entreprise
import com.example.stagetech.Entité.Étudiant
import com.example.stagetech.Stage.Modèle.RechercheStage.Modèle.Stage
import retrofit2.Call
import retrofit2.http.GET

interface ApiService {

    @GET("stages")
    fun obtenirStages(): Call<List<Stage>>

    @GET("entreprises")
    fun obtenirEntreprises(): Call<List<Entreprise>>

    @GET("etudiants")
    fun obtenirEtudiants(): Call<List<Étudiant>>

    @GET("candidatures")
    fun obtenirCandidatures(): Call<List<Candidature>>

    // Autres méthodes à ajouter éventuellement comment avec post - put - delete
}
