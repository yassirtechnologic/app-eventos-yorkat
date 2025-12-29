package com.yorkkaty.eventos

import android.os.Bundle

class PastelesActivity : BaseActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentInBase(R.layout.activity_pasteles)
        mostrarBotonVolver(true)
        // Sin lógica extra: hereda el back unificado y (opcional) el acceso admin por long-press.
    }
}





