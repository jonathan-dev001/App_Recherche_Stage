package com.example.stagetech.Stage.Modèle.Vue

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.navigation.NavController
import androidx.navigation.Navigation
import androidx.navigation.fragment.navArgs
import androidx.recyclerview.widget.RecyclerView
import com.example.stagetech.R
import com.example.stagetech.Stage.Modèle.Modèle.Stage
import com.example.stagetech.Stage.Modèle.pésentateur.ITrouverStagePresentateur

class DescriptionStageFragement : Fragment(), ITrouverStagePresentateur.Vue {

    private lateinit var textViewidStage: TextView
  //  private val arg_idStage : DescriptionStageFragementArgs by navArgs()
    lateinit var navControlleur: NavController
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {

        val stageId = arguments?.getInt("idStage") ?: -1
        //val textViewStageDescription : TextView = itemView.findViewById(R.id.textViewStageDescription)


        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_description_stage, container, false)
    }





    override fun afficherDetailsStage(offreStage: Stage) {
        val bundle = Bundle()
        bundle.putInt("stageId", offreStage.idStage)

        // Utilisez le NavController pour naviguer vers le fragment de détails
        navControlleur.navigate(R.id.action_pageRechercheStageFragment_to_descriptionStage2, bundle)
    }

}