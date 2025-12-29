package com.yorkkaty.eventos

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.ImageView
import android.widget.TextView

class PresentacionActivity : BaseActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentInBase(R.layout.activity_presentacion)
        mostrarBotonVolver(true)

        // Acceso admin oculto
        findViewById<View>(R.id.btnVolver)?.setOnLongClickListener {
            startActivity(Intent(this, AdminLoginActivity::class.java))
            true
        }

        // Config opcional (por si quieres setear CD o textos por código)
        findViewById<ImageView>(R.id.ivPresentacion)?.contentDescription =
            getString(R.string.cd_presentacion)

        findViewById<TextView>(R.id.tvTituloPresentacion)?.text =
            getString(R.string.presentacion_titulo)
    }
}




