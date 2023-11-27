package com.example.stagetech.Stage.Modèle.DescriptionStage.Vue

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.navigation.NavController
import androidx.navigation.fragment.findNavController
import com.example.stagetech.R
import com.example.stagetech.Stage.Modèle.DescriptionStage.Modèle.DescriptionStageModèle
import com.example.stagetech.Stage.Modèle.RechercheStage.Modèle.Stage
import com.example.stagetech.Stage.Modèle.DescriptionStage.pésentateur.DescriptionStagePrésentateur
import com.example.stagetech.Stage.Modèle.DescriptionStage.pésentateur.IDescriptionStage
import com.example.stagetech.sourceDeDonnées.sourcedonnées

class DescriptionStageFragement : Fragment(), IDescriptionStage.Vue {

    private lateinit var présentateur: IDescriptionStage.Présentateur
    private lateinit var modèle: IDescriptionStage.Modèle

    private lateinit var idStage: TextView

    private lateinit var titreStage: TextView
    private lateinit var logoEntreprise: ImageView
    private lateinit var nomEntreprise: TextView
    private lateinit var address: TextView
    private lateinit var salaire: TextView
    private lateinit var DescriptionPoste: TextView
    private lateinit var tachesAfaire: TextView
    private lateinit var modeStage: TextView
    private lateinit var competences: TextView

    lateinit var navControlleur: NavController
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {

        val view = inflater.inflate(R.layout.fragment_description_stage, container, false)
        modèle = DescriptionStageModèle(sourcedonnées())
        présentateur = DescriptionStagePrésentateur(this, modèle)

        val stageId = arguments?.getInt("idStage") ?: -1


        idStage = view.findViewById(R.id.idStage)
        titreStage = view.findViewById(R.id.titreStage)
        logoEntreprise = view.findViewById(R.id.logoEntreprise)
        nomEntreprise = view.findViewById(R.id.nomEntreprise)
        address = view.findViewById(R.id.address)
        salaire = view.findViewById(R.id.salaire)
        DescriptionPoste = view.findViewById(R.id.DescriptionPoste)
        tachesAfaire = view.findViewById(R.id.tachesAfaire)
        competences = view.findViewById(R.id.competences)
        modeStage = view.findViewById(R.id.modeStage)


        présentateur.loadStageDetails(stageId)

        val buttonPostuler: Button = view?.findViewById(R.id.buttonPostuler)!!
        buttonPostuler.setOnClickListener {
            présentateur.onPostulerClicked(stageId)
        }


        // Inflate the layout for this fragment
        return view
    }

    override fun showStageDetails(stage: Stage) {
        titreStage.text = stage.titreStage
        logoEntreprise.setImageResource(stage.logoEntreprise)
        nomEntreprise.text = stage.nomEntreprise?.nomEntreprise
        address.text = stage.localisation
        salaire.text = stage.salaire.toString()
        DescriptionPoste.text = stage.descriptionPoste
        tachesAfaire.text = stage.taches
        competences.text = stage.competences
        modeStage.text = stage.modeStage

    }

    override fun showStageNotFound() {
        TODO("Not yet implemented")
    }


    override fun afficherDetailsStage(offreStage: Stage) {
        val bundle = Bundle()
        bundle.putInt("stageId", offreStage.idStage)
        navControlleur.navigate(R.id.action_pageRechercheStageFragment_to_DescriptionStageFragement, bundle)
    }

    override fun afficherPageCandidature(stageId: Int) {
        TODO("Not yet implemented")
    }

}