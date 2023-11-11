package com.example.stagetech.Étudiant.Présentateur

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.EmploiTech.Model.DescriptionStage
import com.example.stagetech.Entité.Étudiant
import com.example.stagetech.R

class PrésentateurÉtudiant (var maList: List<DescriptionStage>) :
    RecyclerView.Adapter<PrésentateurÉtudiant.StageViewHolder>() {
    inner class StageViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val logoEntreprise : ImageView = itemView.findViewById(R.id.logoEntreprise)
        val titreStage : TextView = itemView.findViewById(R.id.titreStage)
        val nomEntreprise : TextView = itemView.findViewById(R.id.nomEntreprise)
        val descriptionStage : TextView = itemView.findViewById(R.id.descriptionStage)
        val buttonVoirPlus : Button = itemView.findViewById(R.id.buttonVoirPlus)
    }

    fun setFilteredList(maList: List<DescriptionStage>){
        this.maList = maList
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): StageViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.un_stage_item, parent , false)
        return StageViewHolder(view)
    }

    override fun onBindViewHolder(holder: StageViewHolder, position: Int) {
        holder.logoEntreprise.setImageResource(maList[position].logoEntreprise)
        holder.titreStage.text = maList[position].titrePoste
        holder.nomEntreprise.text = maList[position].nomEntreprise
        holder.descriptionStage.text = maList[position].descriptionStage
    }

    override fun getItemCount(): Int {
        return maList.size
    }



}