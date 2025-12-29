package com.yorkkaty.eventos

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.Toast
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.FirebaseApp
import com.google.firebase.appcheck.FirebaseAppCheck
import com.google.firebase.appcheck.debug.DebugAppCheckProviderFactory

class MainActivity : BaseActivity() {

    private val auth by lazy { FirebaseAuth.getInstance() }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentInBase(R.layout.activity_main)

        // Inicializar Firebase y App Check (modo Debug)
        FirebaseApp.initializeApp(this)
        val firebaseAppCheck = FirebaseAppCheck.getInstance()
        firebaseAppCheck.installAppCheckProviderFactory(
            DebugAppCheckProviderFactory.getInstance() // Usa tu token de depuración "TelefonoJorge"
        )

        // No mostramos el botón volver en la pantalla principal
        mostrarBotonVolver(false)
        setTituloBase("Eventos York & Katy")

        // Botón para abrir el menú principal
        val btnAbrirMenu = findViewById<Button>(R.id.btnAbrirMenu)
        btnAbrirMenu.setOnClickListener {
            startActivity(Intent(this, MenuPrincipalActivity::class.java))
        }

        // Acceso oculto al área de administradores
        val logo = findViewById<ImageView>(R.id.imgLogo)
        logo.setOnLongClickListener {
            startActivity(Intent(this, AdminLoginActivity::class.java))
            Toast.makeText(this, "Accediendo como administrador...", Toast.LENGTH_SHORT).show()
            true
        }
    }

    override fun onBackPressed() {
        // En la pantalla principal, salir completamente de la app
        finishAffinity()
    }
}









