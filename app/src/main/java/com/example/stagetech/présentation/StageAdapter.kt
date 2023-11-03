package com.example.stagetech.présentation

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.TextView
import com.example.stagetech.Entité.Stage
import com.example.stagetech.R

class StageAdapter(context: Context, resource: Int, stages: List<Stage>) :
    ArrayAdapter<Stage>(context, resource, stages) {

    override fun getView(position: Int, convertView: View?, parent: ViewGroup): View {
        val view = convertView ?: LayoutInflater.from(context)
            .inflate(R.layout.list_item_stage, parent, false)

        val stage = getItem(position)

        val titleTextView = view.findViewById<TextView>(R.id.textViewStageTitle)
        val descriptionTextView = view.findViewById<TextView>(R.id.textViewStageDescription)

        titleTextView.text = stage?.nomStage
        descriptionTextView.text = stage?.description

        return view
    }
}