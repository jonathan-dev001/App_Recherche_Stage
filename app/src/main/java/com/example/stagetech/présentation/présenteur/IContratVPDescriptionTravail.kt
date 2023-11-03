package com.example.stagetech.présentation.présenteur

interface IContratVPDescriptionTravail {

    interface IVueDescriptionTravail {
        fun ConfirmationPostuler()

    }
    interface IPresenteurDescriptionTravail {
        fun BoutonCourrielCliqué()
        fun BoutonPostulerCliqué()
    }
}
