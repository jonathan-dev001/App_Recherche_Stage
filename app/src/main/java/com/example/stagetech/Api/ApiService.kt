package com.example.stagetech.Api

import com.example.stagetech.Entité.Candidature
import com.example.stagetech.Entité.Entreprise
import com.example.stagetech.Entité.Étudiant
import com.example.stagetech.Stage.Modèle.RechercheStage.Modèle.Stage
import retrofit2.Call
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Path

interface ApiService {

    @GET("/stages")
    fun obtenirStages(): Call<List<Stage>>

    @POST("/entreprises/{id}/stages")
    fun creerStage(@Path("id") entrepriseId: Int, @Body stage: Stage): Call<Stage>

    @PUT("/stages/{id}")
    fun mettreAJourStage(@Path("id") stageId: Int, @Body stage: Stage): Call<Stage>

    @DELETE("/stages/{id}")
    fun supprimerStage(@Path("id") stageId: Int): Call<Void>

    @GET("/stages/{id}")
    fun obtenirStagesId(@Path("id") stageId: Int): Call<Stage>

    @POST("/entreprises")
    fun creerEntreprise(@Body entreprise: Entreprise): Call<Entreprise>

    @GET("/entreprises")
    fun obtenirEntreprises(): Call<List<Entreprise>>

    @PUT("/entreprises/{id}")
    fun mettreAJourEntreprise(@Path("id") entrepriseId: Int, @Body entreprise: Entreprise): Call<Entreprise>

    @DELETE("/entreprises/{id}")
    fun supprimerEntreprise(@Path("id") entrepriseId: Int): Call<Void>

    @GET("/entreprises/{id}")
    fun obtenirEntreprisesId(@Path("id") entrepriseId: Int): Call<Entreprise>

    @GET("/entreprises/{id}/stages")
    fun obtenirStagesParEntreprisesId(@Path("id") entrepriseId: Int): Call<List<Stage>>


    @GET("/etudiants")
    fun obtenirEtudiants(): Call<List<Étudiant>>

    @POST("/etudiants")
    fun creerEtudiant(@Body etudiant: Étudiant): Call<Étudiant>

    @PUT("/etudiants/{id}")
    fun mettreAJourEtudiant(@Path("id") etudiantId: Int, @Body etudiant: Étudiant): Call<Étudiant>

    @DELETE("/etudiants/{id}")
    fun supprimerEtudiant(@Path("id") etudiantId: Int): Call<Void>

    @POST("/candidatures")
    fun creerCandidature(@Body candidature: Candidature): Call<Candidature>

    @PUT("etudiant/{id}/candidatures/{id}")
    fun mettreAJourCandidature(@Path("id") etudiantId: Int, @Path("id") candidatureId: Int, @Body candidature: Candidature): Call<Candidature>

    @GET("/etudiants/{id}")
    fun obtenirEtudiantsId(@Path("id") stageId: Int): Call<Étudiant>

    @GET("/candidatures")
    fun obtenirCandidatures(): Call<List<Candidature>>

    @GET("/candidatures/{id}")
    fun obtenirCandidaturesId(@Path("id") stageId: Int): Call<Candidature>

    @GET("/entreprises/{id}/stages/{id_stage}/candidatures")
    fun obtenirCandidaturesParStage(@Path("id") entrepriseId: Int, @Path("id_stage") stageId: Int): Call<List<Candidature>>

    @GET("/etudiant/{id}/candidatures")
    fun obtenirCandidaturesParEtudiant(@Path("id") etudiantId: Int): Call<List<Candidature>>

    //  fun modifierEtatCandidature(candidatureId: Int, nouvelEtat: String): Any

    @DELETE("/entreprises/{id_entreprise}/stages/{id_stage}/candidature/{id}")
    fun supprimerCandidature(id_entreprise: Int, id_stage: Int, candidatureId: Int): Boolean

}
