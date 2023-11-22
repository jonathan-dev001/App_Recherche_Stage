package com.example.stagetech.Stage.Modèle.AjoutDeStage

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.fragment.app.Fragment
import com.example.stagetech.R

class VueAjoutStage : Fragment(), IContratVPAjoutStage.IVueAjoutStage {

    private lateinit var présentateur: IContratVPAjoutStage.IPresentateurAjoutStage
    private lateinit var NomEntreprise: EditText
    private lateinit var NomStage: EditText
    private lateinit var Localisation: EditText
    private lateinit var Salaire: EditText
    private lateinit var Description: EditText
    private lateinit var stageId: EditText
    private lateinit var btnPublier: Button

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment

        return inflater.inflate(R.layout.fragment_ajout_stage, container, false)
    }
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        présentateur = PrésentateurAjoutStage(this)
        stageId= view.findViewById(R.id.stageId)
        NomEntreprise = view.findViewById(R.id.NomEntreprise)
        NomStage = view.findViewById(R.id.NomStage)
        Localisation = view.findViewById(R.id.Localisation)
        Salaire = view.findViewById(R.id.Salaire)
        Description = view.findViewById(R.id.Description)
        btnPublier = view.findViewById(R.id.btnPublier)


//        btnPublier.setOnClickListener {
//            val stage = Stage(
//                stageId.text,
//                NomEntreprise.text.toString(),
//                NomStage.text.toString(),
//                Localisation.text.toString(),
//                Salaire.text.toString(),
//                Description.text.toString(),
//            )
//            présentateur.publierStage(stage)
//        }
    }

    override fun afficherConfirmation() {
        Toast.makeText(requireContext(), "Offre de Stage publiée", Toast.LENGTH_SHORT).show()
    }
}
