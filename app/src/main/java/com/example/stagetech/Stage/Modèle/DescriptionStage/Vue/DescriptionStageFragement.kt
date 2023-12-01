package com.example.stagetech.Stage.Modèle.DescriptionStage.Vue

import android.app.AlertDialog
import android.content.Intent
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.activity.OnBackPressedCallback
import androidx.navigation.NavController
import androidx.navigation.fragment.findNavController
import com.example.stagetech.R
import com.example.stagetech.Stage.Modèle.RechercheStage.Modèle.Stage
import com.example.stagetech.Stage.Modèle.DescriptionStage.pésentateur.DescriptionStagePrésentateur
import com.example.stagetech.Stage.Modèle.DescriptionStage.pésentateur.IDescriptionStage
import com.example.stagetech.sourceDeDonnées.StageRepository
import android.net.Uri
import com.example.stagetech.sourceDeDonnées.EntrepriseRepository


class DescriptionStageFragement : Fragment(), IDescriptionStage.Vue {

    private lateinit var présentateur: IDescriptionStage.Présentateur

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

    private var stageId: Int = -1

    lateinit var navControlleur: NavController
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)


        val callback = object : OnBackPressedCallback(true) {
            override fun handleOnBackPressed() {
                // Handle back button press here
                // For example, navigate up or perform custom logic
                navigateUpOrCustomLogic()
            }
        }

        requireActivity().onBackPressedDispatcher.addCallback(this, callback)

    }
    private fun navigateUpOrCustomLogic() {
        if (!findNavController().navigateUp()) {

            requireActivity().finish()
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {

        val view = inflater.inflate(R.layout.fragment_description_stage, container, false)

        présentateur = DescriptionStagePrésentateur(this, StageRepository(requireContext()))

        stageId = arguments?.getInt("idStage") ?: -1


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
            //présentateur.onPostulerClicked(stageId)

        }

        val EnvoyerCourrielHR: Button = view?.findViewById(R.id.EnvoyerCourrielHR)!!
        EnvoyerCourrielHR.setOnClickListener {
            envoyerCourriel(nomEntreprise.toString().lowercase())
        }

        return view
    }

    private fun envoyerCourriel(nomEntreprise : String) {
        val intent = Intent(Intent.ACTION_SENDTO).apply {
            data = Uri.parse("mailto:") // Use the "mailto:" scheme
            putExtra(Intent.EXTRA_EMAIL, arrayOf(getEmailByNomEntreprise(nomEntreprise))) // Specify recipient email
            putExtra(Intent.EXTRA_SUBJECT, "Sujet") // Specify email subject
            putExtra(Intent.EXTRA_TEXT, "email") // Specify email body
        }

        // Verify that there's an activity to handle the intent
        if (intent.resolveActivity(requireActivity().packageManager) != null) {
            startActivity(intent)
        } else {
            // Handle the case where no email app is available
            Toast.makeText(requireContext(), "Courriel introuvable", Toast.LENGTH_SHORT).show()
        }
    }

    private fun getEmailByNomEntreprise(nomEntreprise : String): String {
        val dbHelper = EntrepriseRepository(requireContext())
        return dbHelper.getEmailRH(nomEntreprise)
    }

    override fun showStageDetails(stage: Stage) {
        titreStage.text = stage.titreStage
        logoEntreprise.setImageResource(stage.logoEntreprise)
        nomEntreprise.text = stage.nomEntreprise
        address.text = stage.localisation
        salaire.text = stage.salaire.toString()
        DescriptionPoste.text = stage.descriptionPoste
        tachesAfaire.text = stage.taches
        competences.text = stage.competences
        modeStage.text = stage.modeStage

    }

    override fun showStageNotFound() {
        AlertDialog.Builder(requireContext())
            .setTitle("Erreur")
            .setMessage("Erreur, Stage introuvable!!")
            .setNegativeButton("OK", null)
            .show()

    }


    override fun afficherDetailsStage(offreStage: Stage) {
        val bundle = Bundle()
        offreStage.idStage?.let { bundle.putInt("stageId", it) }
        navControlleur.navigate(R.id.action_pageRechercheStageFragment_to_DescriptionStageFragement, bundle)
    }



}