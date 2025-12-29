package com.yorkkaty.eventos

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.TextView

class AlcoholActivity : BaseActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Inserta el contenido dentro del layout base y muestra el botón volver
        setContentInBase(R.layout.activity_alcohol)
        mostrarBotonVolver(true)

        // Título en la barra superior
        findViewById<TextView>(R.id.tvTituloBase)?.text = getString(R.string.alcohol_titulo)

        // Acceso admin oculto: long-press en el botón Volver
        findViewById<View>(R.id.btnVolver)?.setOnLongClickListener {
            startActivity(Intent(this, AdminLoginActivity::class.java))
            true
        }
    }
}


