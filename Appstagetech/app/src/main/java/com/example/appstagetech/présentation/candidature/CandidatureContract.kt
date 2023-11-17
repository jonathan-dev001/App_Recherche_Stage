package com.example.appstagetech.présentation.candidature

interface CandidatureContract {
    interface View {

    }

    interface Presenter {
        fun envoyerCandidature(candidature: candidature)
    }

    interface Model {
        fun ajouterCandidature(candidature: candidature)
    }
}
