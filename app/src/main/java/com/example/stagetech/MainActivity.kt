package com.example.stagetech

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.KeyEventDispatcher.Component
import com.example.stagetech.présentation.vue.RechercheStage
import com.example.stagetech.présentation.vue.VueDescriptionTravail


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)


        if (savedInstanceState == null) {
            //supportFragmentManager.beginTransaction()
              // .replace(R.id.container, VueDescriptionTravail())
                //.commit()
        }
}

}