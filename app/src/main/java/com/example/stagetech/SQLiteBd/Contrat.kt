import android.provider.BaseColumns

object Contrat {

    object EntréeStage : BaseColumns {
        const val NOM_TABLE = "stages"
        const val COLONNE_ID = "idStage"
        const val COLONNE_ID_ENTREPRISE = "clé_étrangère_entreprise"
        const val COLONNE_TITRE = "titre"
        const val COLONNE_LOCALISATION = "localisation"
        const val COLONNE_SALAIRE = "salaire"
        const val COLONNE_DESCRIPTION_POSTE = "description_poste"
        const val COLONNE_TACHES = "taches"
        const val COLONNE_COMPETENCES = "compétences"
        const val COLONNE_MODE_STAGE = "mode_stage"
    }

    object EntréeEntreprise : BaseColumns {
        const val NOM_TABLE = "entreprises"
        const val COLONNE_ID = "idEntreprise"
        const val COLONNE_NOM_ENTREPRISE = "nomEntreprise"
        const val COLONNE_DESCRIPTION_ENTREPRISE = "description_entreprise"
        const val COLONNE_LOGO_ENTREPRISE = "logo_entreprise"
        const val COLONNE_NBR_EMPLOYÉS = "nombre_employés"
        const val COLONNE_EMAILHR = "emailHr"
        const val COLONNE_SITE_WEB = "site_web"
        const val COLONNE_ADRESSE = "adresse"
    }

    object EntréeCandidature : BaseColumns {
        const val NOM_TABLE = "candidatures"
        const val COLONNE_ID = "idCandidature"
        const val COLONNE_ID_STAGE = "idStage"
        const val COLONNE_ID_ÉTUDIANT = "idÉtudiant"
        const val COLONNE_CV = "cv"
        const val COLONNE_RELEVÉ_NOTES = "relevé_notes"
        const val COLONNE_ÉTAT = "état"
    }

    object EntréeÉtudiant : BaseColumns {
        const val NOM_TABLE = "étudiants"
        const val COLONNE_ID = "idÉtudiant"
        const val COLONNE_NOM = "nom"
        const val COLONNE_PRÉNOM = "prénom"
        const val COLONNE_DESCRIPTION = "description"
        const val COLONNE_COURRIEL = "courriel"
        const val COLONNE_ADRESSE = "adresse"
        const val COLONNE_COLLÈGE = "collège"
        const val COLONNE_SPÉCIALITÉ = "spécialité"
        const val COLONNE_DISPONIBILITÉS = "disponibilités"
        const val COLONNE_BULLETIN_SCOLAIRE = "bulletin_scolaire"
        const val COLONNE_CV = "cv"
    }

    /*
    ajouter objet entréeDisponibilité (foreign key - ID étudiant) et PlageHoraire (foreign key id dipo) + enlever "COLONNE_DISPONIBILITÉS de Étudiant
     */
}
