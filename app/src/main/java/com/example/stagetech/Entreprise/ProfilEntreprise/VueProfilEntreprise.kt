package com.example.stagetech.Entreprise.ProfilEntreprise

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.example.stagetech.Entité.Entreprise
import com.example.stagetech.Entreprise.ProfilEntreprise.IContratVPProfilEntreprise
import com.example.stagetech.Entreprise.ProfilEntreprise.PrésentateurProfilEntreprise
import com.example.stagetech.R
import com.example.stagetech.Stage.Modèle.RechercheStage.Modèle.Stage
import com.example.stagetech.sourceDeDonnées.sourcedonnées

class VueProfilEntreprise : Fragment(), IContratVPProfilEntreprise.IVueProfilEntreprise {
    private lateinit var NomEntreprise: EditText
    private lateinit var DescriptionEntreprise: EditText
    private lateinit var NombreEmployés: EditText
    private lateinit var EmailHR: EditText
    private lateinit var SiteWeb: EditText
    private lateinit var Adresse: EditText
    private lateinit var btnModifier: Button
    private lateinit var btnVoirStages: Button
    private val présentateur: IContratVPProfilEntreprise.IPresentateurProfilEntreprise = PrésentateurProfilEntreprise(this, sourcedonnées())
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
        ): View? {
        val view = inflater.inflate(R.layout.fragment_profil_entreprise, container, false)

        NomEntreprise = view.findViewById(R.id.ProfilNomEntreprise)
        DescriptionEntreprise = view.findViewById(R.id.DescriptionEntreprise)
        NombreEmployés = view.findViewById(R.id.ProfilNombreEmployés)
        EmailHR = view.findViewById(R.id.EmailHR)
        SiteWeb = view.findViewById(R.id.SiteWeb)
        Adresse = view.findViewById(R.id.Adresse)
        btnModifier = view.findViewById(R.id.btnModifier)
        btnVoirStages = view.findViewById(R.id.btnVoirStages)

        btnVoirStages.setOnClickListener {
            findNavController().navigate(R.id.action_vueProfilEntreprise_to_vueMesStagesCréés)
        }
        btnModifier.setOnClickListener {
            val NouveauNomEntreprise = NomEntreprise.text.toString()
            val NouvelleDescriptionEntreprise = DescriptionEntreprise.text.toString()
            val NouveauNombreEmployers = NombreEmployés.text.toString()
            val emailHR = EmailHR.text.toString()
            val NouveauSiteWeb = SiteWeb.text.toString()
            val NouvelleAdresse = Adresse.text.toString()

            présentateur.modifierInformationsEntreprise(
                NouveauNomEntreprise,
                NouvelleDescriptionEntreprise,
                NouveauNombreEmployers,
                emailHR,
                NouveauSiteWeb,
                NouvelleAdresse
            )
        }
        return view
    }
    override fun InformationsEntreprise(entreprise: Entreprise) {
        NomEntreprise.setText(entreprise.nomEntreprise)
        DescriptionEntreprise.setText(entreprise.descriptionEntreprise)
        NombreEmployés.setText(entreprise.nombreEmployés.toString())
        EmailHR.setText(entreprise.emailHR)
        SiteWeb.setText(entreprise.siteWeb)
        Adresse.setText(entreprise.adresse)
    }

    override fun voirStagesCréés(listestagesCréés: Stage?) {
        TODO("Not yet implemented")
    }

}
