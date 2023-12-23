package com.example.stagetech.Stage.Modèle.RechercheStage.pésentateur

import com.example.stagetech.Stage.Modèle.RechercheStage.Modèle.Stage
import com.example.stagetech.sourceDeDonnées.SourceDonneesDistante
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.GlobalScope
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class TrouverStagePrésentateur(
    private val vue: ITrouverStagePresentateur.Vue,
    private val sourceDonneesDistante: SourceDonneesDistante
): ITrouverStagePresentateur.Présentateur {



    override suspend fun getAllStages() {
        GlobalScope.launch {
            try {
                //   val allStages = repository.getAllStages()
                val allStages = sourceDonneesDistante.obtenirStages()
                withContext(Dispatchers.Main) {
                    vue.afficherListeStages(allStages)
                }
                // Log.d("Presenter", "allStages size: ${allStages.size}")
                // Update the view with the list of stages
            } catch (e: Exception) {
                e.printStackTrace()
            }
            //    override fun showAllStages() {
//        val allStages = repository.getAllStages()
//        vue.showAllStages(allStages)}

        }
    }


    override fun searchByTitle(title: String) {
        GlobalScope.launch(Dispatchers.IO) {
            try {

                val stagesTitre = sourceDonneesDistante.rechercheStagesParTitre(title)

                withContext(Dispatchers.Main) {
                    vue.afficherListeStages(stagesTitre)
                }
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }

    override fun searchByCompany(company: String) {
        GlobalScope.launch(Dispatchers.IO) {
            try {
                val stagesWithCompany = sourceDonneesDistante.rechercheStagesParCompagnie(company)
                withContext(Dispatchers.Main) {
                    vue.afficherListeStages(stagesWithCompany)
                }
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }


    //
//    override fun afficherTousStages(offresStages: List<Stage>) {
//        val stages = repository.getAllStages()
//       // val stages = repository.getAllStages()
//        vue.afficherTousStages(stages)
//    }


    override fun onStageSelected(stageId: Int) {
        vue.showDetailsFragment(stageId)
    }

    override fun onStageClicked(offreStage: Stage) {
        vue.afficherDetailsStage(offreStage)
    }

    override fun onStageDetailsClicked(offreStage: Stage) {
        vue.afficherDetailsStage(offreStage)
    }

//    override fun voirTousLesStages() {
//       // val stages = repository.voirTousLesStages()
//        val stages = repository.getAllStages()
//        vue.afficherListeStages(stages)
//    }




}