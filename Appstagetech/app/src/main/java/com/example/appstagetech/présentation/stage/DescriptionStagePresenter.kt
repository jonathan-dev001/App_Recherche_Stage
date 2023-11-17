package com.example.appstagetech.présentation.stage

class DescriptionStagePresenter(
    private val view: DescriptionStageContract.View,
    private val model: DescriptionStageContract.Model
) : DescriptionStageContract.Presenter {

    override fun loadStageDetails(stageId: Int) {
        val stage = model.getStageById(stageId)
        if (stage != null) {
            view.showStageDetails(stage)
        } else {
            view.showStageNotFound()
        }
    }

    override fun onStageClicked(offreStage: stage) {
        view.afficherDetailsStage(offreStage)
    }

    override fun onPostulerClicked(stageId: Int) {
        view.afficherPageCandidature(stageId)
    }
}

