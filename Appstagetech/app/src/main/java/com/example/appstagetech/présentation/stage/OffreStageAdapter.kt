package com.example.appstagetech.présentation.stage

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.BaseAdapter
import android.widget.Button
import android.widget.TextView
import com.example.appstagetech.R

class OffreStageAdapter(
    private var offresStages: List<stage>,
    private val clickListener: OnItemClickListener
) : BaseAdapter() {

    fun actualiserListeStages(nouvellesOffresStages: List<stage>) {
        offresStages = nouvellesOffresStages
        notifyDataSetChanged()
    }

    interface OnItemClickListener {
        fun onItemClick(offreStage: stage)
        fun onDetailsClick(offreStage: stage)
    }

    override fun getCount(): Int {
        return offresStages.size
    }

    override fun getItem(position: Int): Any {
        return offresStages[position]
    }

    override fun getItemId(position: Int): Long {

        return offresStages[position].id.toLong()
    }

    override fun getView(position: Int, convertView: View?, parent: ViewGroup?): View {
        var view = convertView
        val viewHolder: ViewHolder

        if (view == null) {

            view = LayoutInflater.from(parent?.context).inflate(R.layout.item_offre_stage, parent, false)
            viewHolder = ViewHolder(view)
            view.tag = viewHolder
        } else {

            viewHolder = view.tag as ViewHolder
        }


        val offreStage = getItem(position) as stage


        viewHolder.bind(offreStage, clickListener)

        viewHolder.buttonVisualiser.setOnClickListener {
            clickListener.onDetailsClick(offreStage)
        }

        return view!!
    }


    private class ViewHolder(view: View) {
        private val textTitre: TextView = view.findViewById(R.id.textViewStageTitle)
        private val textDescription: TextView = view.findViewById(R.id.textViewStageDescription)
        private val textSalaire: TextView = view.findViewById(R.id.textViewStageSalaire)
        val buttonVisualiser: Button = view.findViewById(R.id.buttonVisualiserStage)

        fun bind(offreStage: stage, clickListener: OnItemClickListener) {

            textTitre.text = offreStage.titre
            textDescription.text = offreStage.description
            textSalaire.text = "Salaire : ${offreStage.salaire}"

            //
            buttonVisualiser.setOnClickListener {
                clickListener.onItemClick(offreStage)
            }
        }
    }
}



