package com.yorkkaty.eventos

import android.content.Intent
import android.os.Bundle
import android.view.View

class TerneraActivity : BaseActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentInBase(R.layout.activity_ternera)
        mostrarBotonVolver(true)

        // Acceso admin oculto
        findViewById<View>(R.id.btnVolver)?.setOnLongClickListener {
            startActivity(Intent(this, AdminLoginActivity::class.java))
            true
        }
    }
}



