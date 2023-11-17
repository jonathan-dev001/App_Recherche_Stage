package com.example.appstagetech.présentation.stage


import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.navigation.NavController
import com.example.appstagetech.R
import com.example.appstagetech.données.sourcedonnées

class DescriptionStageFragment : Fragment(), DescriptionStageContract.View {

    private lateinit var presenter: DescriptionStageContract.Presenter
    private lateinit var model: DescriptionStageContract.Model

    private lateinit var textViewStageTitle: TextView
    private lateinit var textViewStageDescription: TextView
    private lateinit var textViewStageSalaire: TextView
    private lateinit var navController: NavController

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_description_stage, container, false)


        model = DescriptionStageModel(sourcedonnées())
        presenter = DescriptionStagePresenter(this, model)

        //
        val stageId = arguments?.getInt("stageId") ?: -1


        textViewStageTitle = view.findViewById(R.id.textViewStageTitle)
        textViewStageDescription = view.findViewById(R.id.textViewStageDescription)
        textViewStageSalaire = view.findViewById(R.id.textViewStageSalaire)


        presenter.loadStageDetails(stageId)

        val buttonPostuler: Button = view.findViewById(R.id.buttonPostuler)
        buttonPostuler.setOnClickListener {
            presenter.onPostulerClicked(stageId)
        }

        return view
    }

    override fun afficherPageCandidature(stageId: Int) {
        val bundle = Bundle()
        bundle.putInt("stageId", stageId)

        navController.navigate(R.id.action_descriptionStageFragment_to_candidatureFragment, bundle)
    }

    override fun showStageDetails(stage: stage) {

        textViewStageTitle.text = stage.titre
        textViewStageDescription.text = stage.description
        textViewStageSalaire.text = "Salaire : $${stage.salaire}"
    }

    override fun showStageNotFound() {

    }

    override fun afficherDetailsStage(offreStage: stage) {
        val bundle = Bundle()
        bundle.putInt("stageId", offreStage.id)


        navController.navigate(R.id.action_rechercheStageFragment_to_descriptionStageFragment, bundle)
    }

}
