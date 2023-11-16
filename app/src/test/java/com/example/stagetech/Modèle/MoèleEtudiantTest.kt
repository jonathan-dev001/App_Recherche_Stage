package com.example.stagetech.Modèle

import com.example.stagetech.Entité.Dispo
import com.example.stagetech.Entité.Étudiant
import junit.framework.TestCase.assertEquals
import org.junit.Test
import org.junit.runner.RunWith
import org.mockito.junit.MockitoJUnitRunner

@RunWith(MockitoJUnitRunner::class)
class MoèleEtudiantTest {

    @Test
    fun `étant donné un Modèle Étudiant nouvellement instancié lorsqu'on récupère son prénom, on obtient Chrysler`(){
        val modèle = Étudiant()

        val prénom = modèle.prénom

        assertEquals( "Chrysler", prénom )

    }

    @Test
    fun `étant donné un Modèle Étudiant nouvellement instancié lorsqu'on récupère son état, on obtient invisible`() {
        val modèle = Étudiant()

        val cv = modèle.Cv

        assertEquals( Dispo.invisible, cv )
    }



}