package com.yorkkaty.eventos

import android.os.Bundle

class TiposEventosActivity : BaseActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentInBase(R.layout.activity_tipos_eventos)
        mostrarBotonVolver(true)
        setTitle("Tipos de Eventos")
    }
}

