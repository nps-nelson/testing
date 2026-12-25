package com.example.testing

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        // ERREUR DE COMPILATION INTENTIONNELLE :
        // On essaie d'assigner une String à une variable de type Int
        val intentionalCompilationError: Int = "Ceci va provoquer une erreur de compilation Kotlin !"
    }
}
