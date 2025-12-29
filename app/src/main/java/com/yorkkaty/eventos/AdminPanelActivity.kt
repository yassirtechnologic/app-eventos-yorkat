package com.yorkkaty.eventos

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import com.google.android.material.button.MaterialButton
import com.google.firebase.auth.FirebaseAuth

class AdminPanelActivity : BaseActivity() {

    private val auth: FirebaseAuth by lazy { FirebaseAuth.getInstance() }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Carga el layout dentro de la base y muestra el botón de volver
        setContentInBase(R.layout.activity_admin_panel)
        mostrarBotonVolver(true)

        // --- Validación de acceso del administrador ---
        val user = auth.currentUser
        val email = user?.email
        val uid = user?.uid

        if (!Admins.isAllowed(email, uid)) {
            Toast.makeText(this, "Acceso denegado ❌", Toast.LENGTH_LONG).show()
            finish()
            return
        }

        // --- Navegación a secciones ---
        val botones = mapOf(
            R.id.btnCrearEvento to FormularioActivity::class.java,
            R.id.btnVerEventos to ListaEventosActivity::class.java,
            R.id.btnGaleria to GaleriaActivity::class.java,
            R.id.btnTestimonios to TestimoniosActivity::class.java
        )

        botones.forEach { (id, destino) ->
            findViewById<MaterialButton>(id).setOnClickListener {
                startActivity(Intent(this, destino))
            }
        }

        // --- Cerrar sesión ---
        findViewById<MaterialButton>(R.id.btnLogout).setOnClickListener {
            auth.signOut()
            Toast.makeText(this, "Sesión cerrada correctamente ✅", Toast.LENGTH_SHORT).show()
            finish()
        }
    }
}



