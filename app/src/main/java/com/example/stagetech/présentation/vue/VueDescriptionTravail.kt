package com.example.stagetech.présentation.vue

import android.content.Intent
import android.net.Uri
import androidx.fragment.app.Fragment
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.Toast
import com.example.stagetech.présentation.présenteur.IContratVPDescriptionTravail
import com.example.stagetech.R
import com.example.stagetech.présentation.présenteur.PrésentateurDescriptionTravail

class VueDescriptionTravail : Fragment(), IContratVPDescriptionTravail.IVueDescriptionTravail {
    private lateinit var présentateur: IContratVPDescriptionTravail.IPresenteurDescriptionTravail

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_description_travail, container, false)

        présentateur = PrésentateurDescriptionTravail(this)

        return view
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val boutonCourriel = view.findViewById<Button>(R.id.Courriel)
        val boutonPostuler = view.findViewById<Button>(R.id.postuler)

        boutonCourriel.setOnClickListener {
            val IntentCourriel = Intent(Intent.ACTION_SENDTO)
            IntentCourriel.data = Uri.parse("mailto:1856194@crosemont.qc.ca")
            startActivity(IntentCourriel)
        }

        boutonPostuler.setOnClickListener {
            présentateur.BoutonPostulerCliqué()
        }
    }

    override fun ConfirmationPostuler() {
        Toast.makeText(requireContext(), "Postulation confirmée", Toast.LENGTH_SHORT).show()
    }
}
