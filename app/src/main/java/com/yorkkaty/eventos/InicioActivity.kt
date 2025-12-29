package com.yorkkaty.eventos

import android.content.Intent
import android.os.Bundle
import android.widget.ImageView
import com.google.firebase.auth.FirebaseAuth

class InicioActivity : BaseActivity() {

    private val auth by lazy { FirebaseAuth.getInstance() }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Inserta el contenido en el layout base
        setContentInBase(R.layout.activity_inicio)

        // ✅ Mostrar botón volver y título superior
        mostrarBotonVolver(true)
        setTituloBase("Eventos York & Katy")

        // 🔙 Acción del botón volver → regresar directamente al menú principal
        findViewById<ImageView>(R.id.btnVolver)?.setOnClickListener {
            startActivity(Intent(this, MenuPrincipalActivity::class.java))
            finish()
        }

        // 🔐 Acceso oculto a login de administradores (mantén presionado el logo)
        findViewById<ImageView>(R.id.logoInicio)?.setOnLongClickListener {
            startActivity(Intent(this, AdminLoginActivity::class.java))
            true
        }
    }
}






