package com.example.stagetech.Étudiant.Vue

import android.content.ActivityNotFoundException
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.navigation.NavController
import androidx.navigation.Navigation

import com.example.stagetech.R

/**
 * A simple [Fragment] subclass.
 * Use the [VueÉtudiant.newInstance] factory method to
 * create an instance of this fragment.
 */
class VueÉtudiant : Fragment() {

    lateinit var navControlleur: NavController

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment

        return inflater.inflate(R.layout.fragment_profile_etudiant, container, false)
    }

    override
    fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        navControlleur = Navigation.findNavController( view )

        val buttonTrouverunStage = activity?.findViewById<Button>(R.id.btnTrouverStage)
        buttonTrouverunStage?.setOnClickListener( View.OnClickListener {
            navControlleur.navigate(R.id.action_vueÉtudiant_to_pageRechercheStageFragment)
        })

       /* val buttonVoirDescriptionStage = activity?.findViewById<Button>(R.id.voir_description_stage)
        buttonVoirDescriptionStage?.setOnClickListener(View.OnClickListener {
            navControlleur.navigate(R.id.action_vueÉtudiant_to_descriptionTravail)
        })*/

        val buttonPublierStage = activity?.findViewById<Button>(R.id.btnCreationStage)

        buttonPublierStage?.setOnClickListener(View.OnClickListener {
            navControlleur.navigate(R.id.action_vueÉtudiant_to_vueAjoutStage)
        })

        val buttonEnvoyerEmail = activity?.findViewById<Button>(R.id.envoyer_email)
        buttonEnvoyerEmail?.setOnClickListener(View.OnClickListener {
            val intent = Intent(Intent.ACTION_SENDTO)
            intent.data = Uri.parse("mailto:")

            try {
                startActivity(intent)
            } catch (e: ActivityNotFoundException) {
                // Gérer l'exception si aucune application de messagerie n'est trouvée
                Toast.makeText(context, "Aucune application de messagerie n'est installée", Toast.LENGTH_SHORT).show()
            }
        })

    }







}