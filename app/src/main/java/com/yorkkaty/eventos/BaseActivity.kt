package com.yorkkaty.eventos

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageButton
import android.widget.TextView
import androidx.annotation.LayoutRes
import androidx.appcompat.app.AppCompatActivity

open class BaseActivity : AppCompatActivity() {

    private lateinit var contenedor: ViewGroup
    private lateinit var btnVolver: ImageButton
    private lateinit var tvTitulo: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Carga el layout base que contendrá el botón volver y el título
        setContentView(R.layout.layout_base)

        contenedor = findViewById(R.id.contenedorPrincipal)
        btnVolver = findViewById(R.id.btnVolver)
        tvTitulo = findViewById(R.id.tvTituloBase)

        // Acción del botón volver (unificada para todas las pantallas)
        btnVolver.setOnClickListener {
            onBackPressedDispatcher.onBackPressed()
        }
    }

    /**
     * Inserta el layout específico dentro del contenedor principal del layout base.
     * Esto permite que todas las pantallas compartan la barra superior.
     */
    protected fun setContentInBase(@LayoutRes layoutRes: Int) {
        contenedor.removeAllViews()
        LayoutInflater.from(this).inflate(layoutRes, contenedor, true)
    }

    /**
     * Muestra u oculta el botón volver.
     * Si la pantalla es principal (por ejemplo MainActivity), puede ocultarse.
     */
    protected fun mostrarBotonVolver(mostrar: Boolean) {
        if (::btnVolver.isInitialized) {
            btnVolver.visibility = if (mostrar) View.VISIBLE else View.GONE
        }
    }

    /**
     * Cambia el título de la barra superior.
     */
    protected fun setTituloBase(titulo: String?) {
        if (::tvTitulo.isInitialized && !titulo.isNullOrBlank()) {
            tvTitulo.text = titulo
        }
    }

    /**
     * Manejo del botón “Up” del sistema (por si en el futuro se usa en el Manifest).
     */
    override fun onSupportNavigateUp(): Boolean {
        onBackPressedDispatcher.onBackPressed()
        return true
    }
}




