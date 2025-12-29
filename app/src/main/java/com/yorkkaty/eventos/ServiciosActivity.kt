package com.yorkkaty.eventos

import android.os.Bundle

class ServiciosActivity : BaseActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Inserta dentro del layout base
        setContentInBase(R.layout.activity_servicios)

        // Mostrar el botón volver en esta pantalla
        mostrarBotonVolver(true)

        // Cambiar título en la barra superior
        setTitle("Servicios")
    }
}

