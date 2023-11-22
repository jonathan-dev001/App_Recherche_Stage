package com.example.stagetech.Stage.Modèle.RechercheStage.Vue

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.stagetech.Stage.Modèle.RechercheStage.Modèle.Stage
import com.example.stagetech.R

class UnStageAdaptateur (var maList: List<Stage>,
                         private val clickListener: OnItemClickListener
) : RecyclerView.Adapter<UnStageAdaptateur.StageViewHolder>(){

    inner class StageViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val logoEntreprise : ImageView = itemView.findViewById(R.id.logoEntreprise)
        val titreStage : TextView = itemView.findViewById(R.id.titreStage)
        val nomEntreprise : TextView = itemView.findViewById(R.id.nomEntreprise)
        val address : TextView = itemView.findViewById(R.id.address)
        val modeStage : TextView = itemView.findViewById(R.id.modeStage)
        var buttonVoirPlus : Button = itemView.findViewById(R.id.buttonVoirPlus)
        var enregistrerStage_btn : Button = itemView.findViewById(R.id.enregistrerStage_btn)

    }


    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): StageViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.un_stage_item, parent , false)
        return StageViewHolder(view)
    }



    override fun onBindViewHolder(holder: StageViewHolder, position: Int) {
        holder.logoEntreprise.setImageResource(maList[position].logoEntreprise)
        holder.titreStage.text = maList[position].titreStage
        holder.nomEntreprise.text = maList[position].nomEntreprise?.nomEntreprise
        holder.address.text = maList[position].localisation
        holder.modeStage.text = maList[position].modeStage
        holder.buttonVoirPlus = holder.itemView.findViewById(R.id.buttonVoirPlus)
        holder.enregistrerStage_btn = holder.itemView.findViewById(R.id.enregistrerStage_btn)



        // Obtenir l'offre de stage à la position actuelle
        val offreStageSpecific = getItem(position) as Stage
//
        holder.buttonVoirPlus.setOnClickListener {clickListener.onDetailsClick(offreStageSpecific)
//
//
        }
//            clickListener.onDetailsClick(offreStageSpecific)
        }








    override fun getItemCount(): Int {
        return maList.size
    }
    fun setFilteredList(maList: List<Stage>){
        this.maList = maList
        notifyDataSetChanged()
    }


    interface OnItemClickListener {
        fun onItemClick(maList: Stage)
        fun onDetailsClick(maList: Stage)
    }
     fun getItem(position: Int): Any {
        return maList[position]
    }

    override fun getItemId(position: Int): Long {
        return maList[position].idStage.toLong()
    }








}