package com.example.stagetech.Entreprise.OffresCréées

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.stagetech.R
import com.example.stagetech.Stage.Modèle.RechercheStage.Modèle.Stage

class StageCrééAdapter(
    private var listestagesCréés: List<Stage>,
    private val clickListener: (Stage) -> Unit
) : RecyclerView.Adapter<StageCrééAdapter.StageCrééViewHolder>() {

    class StageCrééViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val logoEntreprise: ImageView = itemView.findViewById(R.id.logoEntreprise)
        val titreStage: TextView = itemView.findViewById(R.id.titreStage)
        val nomEntreprise: TextView = itemView.findViewById(R.id.nomEntreprise)
        val address: TextView = itemView.findViewById(R.id.address)
        val modeStage: TextView = itemView.findViewById(R.id.modeStage)
        var buttonVoirPlus: Button = itemView.findViewById(R.id.buttonVoirPlus)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): StageCrééViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.un_stage_item, parent, false)
        return StageCrééViewHolder(view)
    }

    override fun onBindViewHolder(holder: StageCrééViewHolder, position: Int) {
        val stageCliqué = listestagesCréés[position]

        holder.logoEntreprise.setImageResource(stageCliqué.logoEntreprise)
        holder.titreStage.text = stageCliqué.titreStage
        holder.nomEntreprise.text = stageCliqué.nomEntreprise?.nomEntreprise
        holder.address.text = stageCliqué.localisation
        holder.modeStage.text = stageCliqué.modeStage

        holder.buttonVoirPlus.setOnClickListener {
            clickListener.invoke(stageCliqué)
        }
    }

    fun MiseAjourListe(newList: List<Stage>?) {
        listestagesCréés = newList ?: emptyList()
        notifyDataSetChanged()
    }

    override fun getItemCount(): Int {
        return listestagesCréés.size
    }
}
