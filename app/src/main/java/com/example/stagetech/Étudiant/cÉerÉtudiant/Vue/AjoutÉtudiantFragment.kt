package com.example.stagetech.Étudiant.cÉerÉtudiant.Vue

import android.app.AlertDialog
import android.os.Bundle
import android.util.Log
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.OnBackPressedCallback
import androidx.navigation.fragment.findNavController
import com.example.stagetech.Entité.Étudiant
import com.example.stagetech.R
import com.example.stagetech.Stage.Modèle.DescriptionStage.Modèle.DescriptionStageModèle
import com.example.stagetech.Stage.Modèle.DescriptionStage.pésentateur.DescriptionStagePrésentateur
import com.example.stagetech.Stage.Modèle.DescriptionStage.pésentateur.IDescriptionStage
import com.example.stagetech.sourceDeDonnées.sourcedonnées
import com.example.stagetech.sourceDeDonnées.ÉtudiantRepository
import com.example.stagetech.Étudiant.cÉerÉtudiant.Présentateur.IÉtudiant
import com.example.stagetech.Étudiant.cÉerÉtudiant.Présentateur.ÉtudiantPrésentateur



class AjoutÉtudiantFragment : Fragment(), IÉtudiant.Vue {


    private lateinit var présentateurÉtudiant: IÉtudiant.Présentateur

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val callback = object : OnBackPressedCallback(true) {
            override fun handleOnBackPressed() {
                navigateUpOrCustomLogic()
            }
        }
        requireActivity().onBackPressedDispatcher.addCallback(this, callback)
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_ajoutetudiant, container, false)

        return view
    }


    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)


        val repository = ÉtudiantRepository(requireContext())
        présentateurÉtudiant = ÉtudiantPrésentateur(repository,this)


        val ajouterEtudiant: Button = view.findViewById(R.id.btnAjouterEtudiant)

        ajouterEtudiant.setOnClickListener {
            val nom = view.findViewById<EditText>(R.id.editTextName).text.toString()
            val prenom = view.findViewById<EditText>(R.id.editTextprenom).text.toString()
            val courriel = view.findViewById<EditText>(R.id.editTextEmail).text.toString()
            val étudiant = Étudiant(null, nom, prenom, "", courriel,"","","","","","")
            (présentateurÉtudiant as ÉtudiantPrésentateur).ajouterÉtudiant(étudiant)
        }



    }




    override fun VoirÉtudiants(étudiants: List<Étudiant>) {
        for (étudiant in étudiants) {
            Log.d(
                "étudiant",
                "ID: ${étudiant.idÉtudiant}, Nom: ${étudiant.nom}, Prénom: ${étudiant.prénom}" +
                        "description: ${étudiant.description}, courriel: ${étudiant.courriel}, adresse: ${étudiant.adresse}" +
                        "collège: ${étudiant.collège}, spécialité: ${étudiant.spécialité}, disponibilité: ${étudiant.disponibilité}" +
                        "bulletin Scolaire: ${étudiant.bulletinScolaire}, Cv: ${étudiant.Cv}"
            )
        }
    }

    override fun afficherUnÉtudiant(étudiant: Étudiant) {
        Log.d(
            "unÉtudiant",
            "ID: ${étudiant.idÉtudiant}, Nom: ${étudiant.nom}, Prénom: ${étudiant.prénom}" +
                    "description: ${étudiant.description}, courriel: ${étudiant.courriel}, adresse: ${étudiant.adresse}" +
                    "collège: ${étudiant.collège}, spécialité: ${étudiant.spécialité}, disponibilité: ${étudiant.disponibilité}" +
                    "bulletin Scolaire: ${étudiant.bulletinScolaire}, Cv: ${étudiant.Cv}"
        )
    }

    override fun ApresAjoutEtudiant() {
        TODO("Not yet implemented")
    }


    override fun affichermessageErreur(message: String) {
    AlertDialog.Builder(requireContext())
        .setTitle("Erreur")
        .setMessage("Erreur, Champs vide ou incorrect!!")
        .setNegativeButton("OK", null)
        .show()
}

    override fun affichermessageSucces() {
        AlertDialog.Builder(requireContext())
            .setTitle("Succès")
            .setMessage("Création de compte avec succès!")
            .setPositiveButton("OK", null)
            .show()    }

    override fun affichermessageCreationcompteAvecSucces(étudiant: Étudiant) {
        Toast.makeText(context, "Création de compte avec success!", Toast.LENGTH_SHORT).show()
    }
    private fun navigateUpOrCustomLogic() {
        if (!findNavController().navigateUp()) {

            requireActivity().finish()
        }
    }

}
