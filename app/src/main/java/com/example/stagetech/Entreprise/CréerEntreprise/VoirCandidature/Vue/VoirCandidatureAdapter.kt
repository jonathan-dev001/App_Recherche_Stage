package com.example.stagetech.Entreprise.CréerEntreprise.VoirCandidature.Vue

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.stagetech.Entité.Candidature
import com.example.stagetech.R
import com.example.stagetech.Stage.Modèle.RechercheStage.Modèle.Stage
import com.example.stagetech.Stage.Modèle.RechercheStage.Vue.UnStageAdaptateur

class VoirCandidatureAdapter(var maList: List<Candidature>,
private val clickListener: OnItemClickListener
) : RecyclerView.Adapter<VoirCandidatureAdapter.StageViewHolder>() {
    inner class StageViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val nomCandidat : TextView = itemView.findViewById(R.id.NomCandidat)
        val prenomCandidat : TextView = itemView.findViewById(R.id.prenomCandidat)
        val cvCandidat : TextView = itemView.findViewById(R.id.cvCandidat)
        val bulletinCandidat : TextView = itemView.findViewById(R.id.bulletinCandidat)
        var boutonAccepter : Button = itemView.findViewById(R.id.btnAccepter)
        var boutonRefuser : Button = itemView.findViewById(R.id.btnRefuser)

    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VoirCandidatureAdapter.StageViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.canditature_entreprise, parent , false)
        return StageViewHolder(view)
    }

    override fun onBindViewHolder(holder: VoirCandidatureAdapter.StageViewHolder, position: Int) {
        holder.nomCandidat.text = maList[position].etudiant.nom
        holder.prenomCandidat.text = maList[position].etudiant.prénom
        holder.cvCandidat.text = maList[position].cv
        holder.bulletinCandidat.text = maList[position].relevé_notes
        holder.boutonAccepter = holder.itemView.findViewById(R.id.btnAccepter)
        holder.boutonRefuser = holder.itemView.findViewById(R.id.btnRefuser)

        // Obtenir l'offre de stage à la position actuelle
        val offreCandidatureSpecific = getItem(position) as Candidature
    }

    override fun getItemCount(): Int {
        return maList.size
    }
    fun setFilteredList(maList: List<Candidature>){
        this.maList = maList
        notifyDataSetChanged()
    }
    interface OnItemClickListener {
        fun onItemClick(maList: Candidature)
        fun onDetailsClick(maList: Candidature)
    }
    fun getItem(position: Int): Any {
        return maList[position]
    }

    override fun getItemId(position: Int): Long {
        return maList[position].id_stage.toLong()
    }
}