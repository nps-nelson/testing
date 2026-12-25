package com.example.testing

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import android.util.Log

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        // Erreur corrigée : variable de type String correcte
        val successMessage: String = "Application compilée avec succès !"
        Log.d("TestingApp", successMessage)
    }
}
