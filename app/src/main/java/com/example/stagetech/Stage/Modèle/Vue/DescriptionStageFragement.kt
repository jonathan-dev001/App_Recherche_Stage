package com.example.stagetech.Stage.Modèle.Vue

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.navigation.NavController
import androidx.navigation.Navigation
import androidx.navigation.fragment.navArgs
import androidx.recyclerview.widget.RecyclerView
import com.example.stagetech.R
import com.example.stagetech.Stage.Modèle.Modèle.DescriptionStageModèle
import com.example.stagetech.Stage.Modèle.Modèle.Stage
import com.example.stagetech.Stage.Modèle.pésentateur.DescriptionStagePrésentateur
import com.example.stagetech.Stage.Modèle.pésentateur.IDescriptionStage
import com.example.stagetech.Stage.Modèle.pésentateur.ITrouverStagePresentateur
import com.example.stagetech.sourceDeDonnées.sourcedonnées

class DescriptionStageFragement : Fragment(), IDescriptionStage.Vue {

    private lateinit var présentateur: IDescriptionStage.Présentateur
    private lateinit var modèle: IDescriptionStage.Modèle

    private lateinit var textViewidStage: TextView

    private lateinit var textViewStageTitle: TextView
    private lateinit var textViewStageDescription: TextView
    private lateinit var textViewStageSalaire: TextView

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


        textViewidStage = view.findViewById(R.id.idStage)
        textViewStageTitle = view?.findViewById(R.id.textViewStageTitle)!!
        textViewStageDescription = view?.findViewById(R.id.textViewStageDescription)!!
        textViewStageSalaire = view?.findViewById(R.id.textViewStageSalaire)!!






        présentateur.loadStageDetails(stageId)

        val buttonPostuler: Button = view?.findViewById(R.id.buttonPostuler)!!
        buttonPostuler.setOnClickListener {
            présentateur.onPostulerClicked(stageId)
        }


        // Inflate the layout for this fragment
        return view
    }

    override fun showStageDetails(stage: Stage) {
        textViewStageTitle.text = stage.titreStage
        textViewStageDescription.text = stage.description
        textViewStageSalaire.text = stage.salaire.toString()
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