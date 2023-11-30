package com.example.stagetech.sourceDeDonnées

import com.example.stagetech.Entité.Candidature
import com.example.stagetech.Entité.Entreprise
import com.example.stagetech.Entité.Étudiant
import com.example.stagetech.Stage.Modèle.RechercheStage.Modèle.Stage
import com.example.stagetech.R

class sourcedonnées {
    private var listestagesCréés: MutableList<Stage> = mutableListOf()
    private val listesDeStage: MutableList<Stage> = mutableListOf()
    private val listesDEntreprises: MutableList<Entreprise> = mutableListOf()
    private val listesDEtudiants: MutableList<Étudiant> = mutableListOf()
    private val listesDeCandidatures: MutableList<Candidature> = mutableListOf()

    init {

        // Exemple : Ajout de quelques entreprises fictives
        ajouterEntreprise(Entreprise(1, "CWP Energy", "Notre spécialité, c'est d'optimiser! Et nous sommes fiers de notre expertise." +
                " Nous mettons à profit notre intelligence collective pour impacter la vie des gens en améliorant l'efficacité de la mobilité urbaine." +
                " Nos solutions logicielles innovantes et nos services experts dans les domaines du transport collectif et des opérations postales sont " +
                "reconnus partout dans le monde.", R.drawable.giro, 300,"HR@giro.ca", "https://www.CWPEnergy.com./","Montréal, QC",

            ))
        ajouterEntreprise(Entreprise(2, "workland", "Notre spécialité, c'est d'optimiser! Et nous sommes fiers de notre expertise." +
                " Nous mettons à profit notre intelligence collective pour impacter la vie des gens en améliorant l'efficacité de la mobilité urbaine." +
                " Nos solutions logicielles innovantes et nos services experts dans les domaines du transport collectif et des opérations postales sont " +
                "reconnus partout dans le monde.", R.drawable.giro, 300,"HR@giro.ca", "https://www.workland.com/","Montréal, QC",
            ))
        ajouterEntreprise(Entreprise(3, "Apple", "Notre spécialité, c'est d'optimiser! Et nous sommes fiers de notre expertise." +
                " Nous mettons à profit notre intelligence collective pour impacter la vie des gens en améliorant l'efficacité de la mobilité urbaine." +
                " Nos solutions logicielles innovantes et nos services experts dans les domaines du transport collectif et des opérations postales sont " +
                "reconnus partout dans le monde.", R.drawable.giro, 300,"HR@giro.ca", "https://www.Apple.com/","Montréal, QC",

            )
                )
        ajouterEntreprise(Entreprise(4, "GIRO", "Notre spécialité, c'est d'optimiser! Et nous sommes fiers de notre expertise." +
                " Nous mettons à profit notre intelligence collective pour impacter la vie des gens en améliorant l'efficacité de la mobilité urbaine." +
                " Nos solutions logicielles innovantes et nos services experts dans les domaines du transport collectif et des opérations postales sont " +
                "reconnus partout dans le monde.", R.drawable.giro, 300,"HR@giro.ca", "https://www.giro.com.mx/","Montréal, QC" ,
           ))

        // Exemple : Ajout de quelques offres de stage fictives
        ajouterOffreStage(
            Stage(1,"Analyste développeur Python", getEntrepriseById(1), R.drawable.cwp, "Montréal, QC", 1.0,"Nous recherchons actuellement un développeur ou une développeuse " +
                    "de logiciels intermédiaire/sénior pour compléter notre équipe de Montréal.\n" +
                "\n" +
                "Tu souhaites rejoindre l'équipe d'un leader mondial en technologie?", "De développer de nouvelles fonctionnalités dans les applications",
                "Tu aimes et connais bien la programmation web ou la programmation orienté objet","hybrid")
                )
        ajouterOffreStage(
            Stage(2, "Développeur(euse)logiciel Java", getEntrepriseById(2), R.drawable.workland, "Montréal, QC", 2.0,"Nous recherchons actuellement un développeur\n ou une développeuse de logiciels intermédiaire/sénior pour compléter notre" +
                    " équipe de Montréal.\n" +
                "\n" +
                "Tu souhaites rejoindre l'équipe d'un leader mondial en technologie?", "De développer de nouvelles fonctionnalités dans les applications",
                "Tu aimes et connais bien la programmation web ou la programmation orienté objet","télétravail")
                    )
        ajouterOffreStage(
            Stage(3, "Développeur C#", getEntrepriseById(3), R.drawable.p, "Montréal, QC", 2.0,"Nous recherchons actuellement un développeur ou une développeuse\n" +
                    " de logiciels intermédiaire/sénior pour compléter notre équipe de Montréal.\n" +
                "\n" +
                "Tu souhaites rejoindre l'équipe d'un leader mondial en technologie?","De développer de nouvelles fonctionnalités dans les applications",
                "Tu aimes et connais bien la programmation web ou la programmation orienté objet", "hybrid")
                    )
        ajouterOffreStage(
            Stage(4, " Stagiaire en développement logiciel", getEntrepriseById(4), R.drawable.giro, "Montréal, QC", 2.0,"GIRO est à la recherche de plusieurs stagiaires en développement de logiciel" +
                    " pour la session d'hiver 2024. Chez GIRO, tu feras partie intégrante d’une équipe de développement et collaborera avec des experts logiciels qui ont une riche expertise dans le domaine du transport en commun et des services postaux. " +
                    "Viens grandir et apprendre parmi nous ! Et qui sait ? Peut-être que tu tomberas en amour avec notre domaine d’expertise et désireras y débuter ta carrière .", "De développer de nouvelles fonctionnalités dans les applications",
                "Tu aimes et connais bien la programmation web ou la programmation orienté objet","hybrid"
        ))

        //étudiants
        ajouterEtudiant(
            Étudiant(1,"Dupont", "Alice", "Étudiant en informatique profil web", "alice.dupont@gmail.com",
                "475 rue bourdaloue, laval, qc", "Collège Rosemont", "Application web - c# & spring boot", "Lundi et mardi de 14h à 17h",
                "alicenotes.png", "alicecv.pdf")
        )

        ajouterEtudiant(
            Étudiant(2, "Tremblay", "Bob", "Étudiant en génie logiciel", "bob.tremblay@hotmail.com",
                    "356 rue chambly, Montréal, QC", "ÉTS", "Sciences de données - python", "Mercredi de midi à 15h", "bobnotes.png", "bobcv.pdf")
        )

        ajouterEtudiant(
            Étudiant(3, "Dussault", "Magalie", "Étudiante en génie logiciel", "mag@gmail.com",
                "876 rue masson, Montréal, QC", "Polytechnique", "Développement logiciel - java", "Jeudi de midi à 15h", "magnotes.png", "magcv.pdf")
        )

        ajouterEtudiant(
            Étudiant(4, "Eljebrine", "Sami", "Étudiant en techniques informatique", "samij@gmail.com",
                "356 rue lajoie, Montréal, QC", "Ahuntsic", "Développement logiciel - java, spring boot", "Mardi de 10h à 15h", "saminotes.png", "samicv.pdf")
        )

        //candidatures
        ajouterCandidature(
            Candidature("1", 3, listesDEtudiants[0], listesDEtudiants[0].Cv, listesDEtudiants[0].bulletinScolaire , "Accepté" )
        )

        ajouterCandidature(
            Candidature("2", 1, listesDEtudiants[1], listesDEtudiants[1].Cv , listesDEtudiants[1].bulletinScolaire, "En Attente"  )
        )

        ajouterCandidature(
            Candidature("3", 2, listesDEtudiants[2], listesDEtudiants[2].Cv , listesDEtudiants[2].bulletinScolaire, "En Attente"  )
        )

        ajouterCandidature(
            Candidature("4", 4, listesDEtudiants[3], listesDEtudiants[3].Cv , listesDEtudiants[3].bulletinScolaire, "Accepté"  )
        )
    }


    fun ajouterEntreprise(entreprise: Entreprise) {
        listesDEntreprises.add(entreprise)
    }

    fun obtenirEntreprises(): List<Entreprise> {
        return listesDEntreprises
    }

    fun rechercherStages(query: String): List<Stage> {
        // Implémentez la logique de recherche en fonction de la query
        return listesDeStage.filter { it.titreStage.contains(query, ignoreCase = true) }
    }


    fun ajouterEtudiant(etudiant: Étudiant) {
        listesDEtudiants.add(etudiant)
    }

    fun obtenirEtudiant(): List<Étudiant> {
        return listesDEtudiants
    }

    fun getNomEtudiantById(etuId: Int): String? {
        val etudiant = listesDEtudiants.find { it.idÉtudiant == etuId }
        return etudiant?.nom
    }

    fun ajouterCandidature(candidature: Candidature) {
        listesDeCandidatures.add(candidature)
    }

    fun obtenirCandidature(): List<Candidature> {
        return listesDeCandidatures
    }

    fun getCandidatureÉtat(candCode: String): String? {
        val candidature = listesDeCandidatures.find { it.code == candCode }
        return candidature?.état
    }

    fun rechercherCandidatureParCodeStage(codeStage: String): List<Candidature> {
        return listesDeCandidatures.filter { it.code == codeStage }
    }

    fun rechercherCandidatureParCodeÉtudiant(codeÉtudiant: Int): List<Candidature> {
        return listesDeCandidatures.filter { it.etudiant.idÉtudiant == codeÉtudiant }
    }


    fun getDescriptionStageById(stageId: Int): String? {
        val stage = listesDeStage.find { it.idStage == stageId }
        return stage?.descriptionPoste
    }
    fun getNomEntrepriseById(stageId: Int): String? {
        val entreprise = listesDEntreprises.find { it.idEntreprise == stageId }
        return entreprise?.nomEntreprise
    }


    fun ajouterOffreStage(stage: Stage) {
        listesDeStage.add(stage)
    }


    fun obtenirOffresStages(): List<Stage> {
        return listesDeStage
    }



    fun getOffreStageById(id: Int): Stage? {
        return listesDeStage.find { it.idStage == id }
    }

    fun getStagesCréésParEntreprise(idEntreprise: Int): List<Stage> {
        return listestagesCréés.filter { it.nomEntreprise?.idEntreprise == idEntreprise }
    }
    fun getEntrepriseById(id: Int): Entreprise? {
        return listesDEntreprises.find { it.idEntreprise == id }
    }




}