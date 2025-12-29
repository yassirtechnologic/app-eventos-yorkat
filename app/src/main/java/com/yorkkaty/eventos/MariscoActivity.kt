package com.yorkkaty.eventos

import android.os.Bundle
import android.widget.TextView

class MariscoActivity : BaseActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentInBase(R.layout.activity_marisco)
        mostrarBotonVolver(true)

        findViewById<TextView>(R.id.tvTituloBase)?.text = "Mariscos"
    }
}





