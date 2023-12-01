package com.example.stagetech.Étudiant.AccueilÉtudiant

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import androidx.activity.OnBackPressedCallback
import androidx.navigation.NavController
import androidx.navigation.Navigation
import androidx.navigation.findNavController
import androidx.navigation.fragment.findNavController
import com.example.stagetech.R


class accueilApp : Fragment() {
    private lateinit var navControlleur: NavController
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
       // navControlleur = findNavController()

       // navControlleur = Navigation.findNavController(requireView())
       //val navControlleur = Navigation.findNavController(requireView())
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
        val view =  inflater.inflate(R.layout.fragment_accueil_app, container, false)

        //navControlleur = view.findNavController()


       // setupOnBackPressedCallback()
     return view
}
    override
    fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)


        navControlleur = view.findNavController()

        val btnAjouterEtudiant = activity?.findViewById<Button>(R.id.btnAjouterEtudiant)
        btnAjouterEtudiant?.setOnClickListener( View.OnClickListener {
            navControlleur.navigate(R.id.action_accueilApp_to_ajoutÉtudiantFragment)
        })


        val btnAjouterEntreprise = activity?.findViewById<Button>(R.id.btnAjouterEntreprise)
        btnAjouterEtudiant?.setOnClickListener( View.OnClickListener {
            navControlleur.navigate(R.id.action_accueilApp_to_ajoutÉtudiantFragment)
        })

    }

    private fun setupOnBackPressedCallback() {
        val callback = object : OnBackPressedCallback(true) {
            override fun handleOnBackPressed() {
                // Handle back button press here
                // For example, navigate up or perform custom logic
                navigateUpOrCustomLogic()
            }
        }

        requireActivity().onBackPressedDispatcher.addCallback(viewLifecycleOwner, callback)
    }

        private fun navigateUpOrCustomLogic() {
        if (!findNavController().navigateUp()) {

            requireActivity().finish()
        }
    }

}