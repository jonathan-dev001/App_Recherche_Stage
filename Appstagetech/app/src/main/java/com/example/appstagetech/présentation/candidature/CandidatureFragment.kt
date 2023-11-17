package com.example.appstagetech.présentation.candidature


import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.example.appstagetech.R
import com.example.appstagetech.données.sourcedonnées

class CandidatureFragment : Fragment(), CandidatureContract.View {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {

        return inflater.inflate(R.layout.fragment_candidature, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val navController = findNavController()
        val presenter = CandidaturePresenter(this, CandidatureModel(sourcedonnées()), navController)


    }
}
