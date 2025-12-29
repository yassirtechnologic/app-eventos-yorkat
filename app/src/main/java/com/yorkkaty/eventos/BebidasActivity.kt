package com.yorkkaty.eventos

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.TextView

class BebidasActivity : BaseActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Inserta el contenido dentro del layout base
        setContentInBase(R.layout.activity_bebidas)
        mostrarBotonVolver(true)

        // Título superior
        findViewById<TextView>(R.id.tvTituloBase)?.text = "Bebidas"

        // Acceso admin oculto (mantén presionado el botón volver)
        findViewById<View>(R.id.btnVolver)?.setOnLongClickListener {
            startActivity(Intent(this, AdminLoginActivity::class.java))
            true
        }
    }
}


