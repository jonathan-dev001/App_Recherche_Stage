package com.example.stagetech

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import androidx.appcompat.widget.SearchView
import android.widget.Toast
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.EmploiTech.Model.DescriptionStage
import com.example.EmploiTech.Presentateur.StageAdapter
import java.util.Locale

class MainActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var searchView: SearchView
    private var maListdeStage = ArrayList<DescriptionStage>()
    private lateinit var adapter: StageAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        recyclerView = findViewById(R.id.recyclerView)
        searchView = findViewById(R.id.searchView)

        recyclerView.setHasFixedSize(true)
        recyclerView.layoutManager = LinearLayoutManager(this)
        ajouterStageàList()
        adapter = StageAdapter(maListdeStage)
        recyclerView.adapter = adapter

        searchView.setOnQueryTextListener(object : SearchView.OnQueryTextListener {
            override fun onQueryTextSubmit(query: String?): Boolean {
                return false
            }

            override fun onQueryTextChange(newText: String?): Boolean {
                filtreMaList(newText)
                return true
            }

        })
    }

    private fun filtreMaList(query: String?) {

        if (query != null) {
            val filteredList = ArrayList<DescriptionStage>()
            for (i in maListdeStage) {
                if (i.titrePoste.lowercase(Locale.ROOT).contains(query)) {
                    filteredList.add(i)
                }
            }

            if (filteredList.isEmpty()) {
                Toast.makeText(this, "poste ou stage introuvable", Toast.LENGTH_SHORT).show()
            } else {
                adapter.setFilteredList(filteredList)
            }
        }
    }

    private fun ajouterStageàList() {
        maListdeStage.add(DescriptionStage("Développeur Java", R.drawable.cwp, "CWP Energy"," Compétences techniques recherchées : programmation en Java"))
        maListdeStage.add(DescriptionStage("Développeur Front-End", R.drawable.workland, "WORKLAND"," Compétences techniques recherchées : programmation en HTML, CSS, REACTJS, JAVASCRIPT"))
        maListdeStage.add(DescriptionStage("Programmeurc Python", R.drawable.p, "Projuris","   Compétences techniques recherchées : programmation en Python" ))
        //    maListdeStage.add(DescriptionStage("Python", R.drawable.python,""))
        //  maListdeStage.add(DescriptionStage("HTML", R.drawable.html,""))
        //   maListdeStage.add(DescriptionStage("Swift", R.drawable.swift,""))
        //     maListdeStage.add(DescriptionStage("C#", R.drawable.csharp,""))
        //    maListdeStage.add(DescriptionStage("JavaScript", R.drawable.javascript,""))
    }
}