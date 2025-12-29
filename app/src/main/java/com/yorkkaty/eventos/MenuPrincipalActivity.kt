package com.yorkkaty.eventos

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class MenuPrincipalActivity : BaseActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Inserta el contenido real dentro del layout_base
        setContentInBase(R.layout.activity_menu_principal)

        // En el menú principal no mostramos el botón volver
        mostrarBotonVolver(false)

        configurarBotonesMenu()
    }

    private fun configurarBotonesMenu() {

        // Mapa de botones con sus Activities correspondientes
        val botones: Map<Int, Class<out AppCompatActivity>> = mapOf(
            R.id.btnInicio to InicioActivity::class.java,
            R.id.btnServicios to ServiciosActivity::class.java,           // NUEVO
            R.id.btnTiposEventos to TiposEventosActivity::class.java,     // NUEVO
            R.id.btnCrear to FormularioActivity::class.java,
            R.id.btnVer to ListaEventosActivity::class.java,
            R.id.btnGaleria to GaleriaActivity::class.java,
            R.id.btnContacto to ContactoActivity::class.java,
            R.id.btnTestimonios to TestimoniosActivity::class.java,
            R.id.btnMenuComida to MenuComidaActivity::class.java
        )

        // Asignación automática de listeners
        botones.forEach { (id, activity) ->
            findViewById<Button>(id).setOnClickListener {
                startActivity(Intent(this, activity))
            }
        }
    }
}










