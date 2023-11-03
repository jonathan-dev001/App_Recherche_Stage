package com.example.stagetech

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.stagetech.présentation.vue.RechercheStage


class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)


        if (savedInstanceState == null) {
            supportFragmentManager.beginTransaction()
                .replace(R.id.container, RechercheStage())
                .commit()
        }
}

}