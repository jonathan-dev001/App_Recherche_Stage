package com.example.stagetech.présentation.présenteur

class PrésentateurDescriptionTravail(var vue: IContratVPDescriptionTravail.IVueDescriptionTravail) :
    IContratVPDescriptionTravail.IPresenteurDescriptionTravail {

    override fun BoutonCourrielCliqué() {

    }

    override fun BoutonPostulerCliqué() {
        vue.ConfirmationPostuler()
    }
}