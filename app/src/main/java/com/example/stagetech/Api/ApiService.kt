package com.example.stagetech.Api
import com.example.stagetech.Entité.Entreprise
import com.example.stagetech.Entité.Étudiant
import com.example.stagetech.Stage.Modèle.RechercheStage.Modèle.Stage
import retrofit2.Call
import retrofit2.http.*

interface ApiService {
    @GET("/OffreStage")
    fun obtenirStages(): Call<List<Stage>>

    @GET("/OffreStage/{code}")
    fun obtenirStageParCode(@Path("code") code: String): Call<Stage>

    @POST("/OffreStage")
    fun creerStage(@Body stage: Stage): Call<Void>

    @PUT("/OffreStage/{code}")
    fun miseAJourStage(@Path("code") code: String, @Body stage: Stage): Call<Stage>

    @DELETE("/OffreStage/{code}")
    fun supprimerStage(@Path("code") code: String): Call<Void>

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


}