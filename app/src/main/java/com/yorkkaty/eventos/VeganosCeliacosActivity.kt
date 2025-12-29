package com.yorkkaty.eventos

import android.content.Intent
import android.os.Bundle
import android.view.View

class VeganosCeliacosActivity : BaseActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentInBase(R.layout.activity_veganos_celiacos)
        mostrarBotonVolver(true)

        // Acceso admin oculto
        findViewById<View>(R.id.btnVolver)?.setOnLongClickListener {
            startActivity(Intent(this, AdminLoginActivity::class.java))
            true
        }
    }
}


