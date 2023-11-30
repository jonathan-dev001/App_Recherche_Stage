package com.example.stagetech.Entreprise.CréerEntreprise.VoirCandidature.Présentateur

import com.example.stagetech.Entité.Candidature


interface IVoirCandidaturePresentateur {
        interface Vue {
            fun afficherListeCandidature(offresCandidature: List<Candidature>){}
            fun afficherDetailsCandidature(offreCandidature: Candidature){}
        }

        interface Présentateur {
            fun afficherListeCandidature(offresCandidature: List<Candidature>){}
            fun onCandidatureClicked(offreCandidature: Candidature){}
            fun onCandidatureDetailsClicked(offreCandidature: Candidature){}
        }

}