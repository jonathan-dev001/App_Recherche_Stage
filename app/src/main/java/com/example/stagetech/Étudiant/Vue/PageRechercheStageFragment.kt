package com.example.stagetech.Étudiant.Vue

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.appcompat.widget.SearchView
import androidx.fragment.app.Fragment
import androidx.navigation.NavController
import androidx.navigation.Navigation
import androidx.recyclerview.widget.RecyclerView
import com.example.EmploiTech.Model.DescriptionStage
import com.example.stagetech.R
import com.example.stagetech.Étudiant.Présentateur.PrésentateurÉtudiant

/**
 * A simple [Fragment] subclass.
 * Use the [PageRechercheStageFragment.newInstance] factory method to
 * create an instance of this fragment.
 */
class PageRechercheStageFragment : Fragment() {
    lateinit var navControlleur: NavController
    private lateinit var recyclerView: RecyclerView
    private lateinit var searchView: SearchView
    private var maListdeStage = ArrayList<DescriptionStage>()
    private lateinit var présentateur: PrésentateurÉtudiant



    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_page_recherche_stage, container, false)
    }

    override
    fun onViewCreated(view: View,savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        navControlleur = Navigation.findNavController( view )


    }


}