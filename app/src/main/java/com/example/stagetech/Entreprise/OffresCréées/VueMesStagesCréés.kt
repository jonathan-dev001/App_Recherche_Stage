package com.example.stagetech.Entreprise.OffresCréées

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.RecyclerView
import com.example.stagetech.R
import com.example.stagetech.Stage.Modèle.RechercheStage.Modèle.Stage
import com.example.stagetech.sourceDeDonnées.sourcedonnées

class VueMesStagesCréés : Fragment(), IContratVPMesStagesCréés.IVueMesStagesCréés {

    private lateinit var recyclerView: RecyclerView
    private lateinit var adaptateur: StageCrééAdapter

    private val présentateur: IContratVPMesStagesCréés.IPresentateurMesStagesCréés =
        PrésentateurMesStagesCréés(this, sourcedonnées())

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_mes_offres_creer, container, false)
        recyclerView = view.findViewById(R.id.OffreDeStage)
        adaptateur = StageCrééAdapter(emptyList()) {}
        recyclerView.adapter = adaptateur
        présentateur.obtenirStagesCréés()

        return view
    }

    override fun afficherStagesCréés(listestagesCréés: List<Stage>?) {
        adaptateur.MiseAjourListe(listestagesCréés)
    }
}
