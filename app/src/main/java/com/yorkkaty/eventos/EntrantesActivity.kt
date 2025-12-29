package com.yorkkaty.eventos

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.TextView

class EntrantesActivity : BaseActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentInBase(R.layout.activity_entrantes)
        mostrarBotonVolver(true)

        findViewById<TextView>(R.id.tvTituloBase)?.text = "Entrantes"

        findViewById<View>(R.id.btnVolver)?.setOnLongClickListener {
            startActivity(Intent(this, AdminLoginActivity::class.java))
            true
        }
    }
}




