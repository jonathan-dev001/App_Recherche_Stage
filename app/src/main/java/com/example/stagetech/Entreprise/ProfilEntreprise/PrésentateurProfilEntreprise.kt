package com.example.stagetech.Entreprise.ProfilEntreprise
import com.example.stagetech.Entité.Entreprise
import com.example.stagetech.sourceDeDonnées.sourcedonnées

class PrésentateurProfilEntreprise(
    private val vue: IContratVPProfilEntreprise.IVueProfilEntreprise,
    private val sourceDonnees: sourcedonnées
) : IContratVPProfilEntreprise.IPresentateurProfilEntreprise {

    private lateinit var entreprise: Entreprise

    override fun InformationsEntreprise(idEntreprise: Int) {
        entreprise = sourceDonnees.getEntrepriseById(idEntreprise) ?: return
        vue.InformationsEntreprise(entreprise)
    }
    override fun modifierInformationsEntreprise(
        nouveauNom: String,
        nouvelleDescription: String,
        nouveauNombreEmployés: String,
        nouvelEmailHR: String,
        nouveauSiteWeb: String,
        nouvelleAdresse: String
    ) {
        entreprise.apply {
            nomEntreprise = nouveauNom
            descriptionEntreprise = nouvelleDescription
            nombreEmployés = nouveauNombreEmployés.toIntOrNull() ?: 0
            emailHR = nouvelEmailHR
            siteWeb = nouveauSiteWeb
            adresse = nouvelleAdresse
        }

        vue.InformationsEntreprise(entreprise)
    }
}
