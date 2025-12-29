package com.yorkkaty.eventos

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.LinearLayout
import android.widget.TextView

class TestimoniosActivity : BaseActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentInBase(R.layout.activity_testimonios)
        mostrarBotonVolver(true)

        // Acceso oculto a Admin
        findViewById<View>(R.id.btnVolver)?.setOnLongClickListener {
            startActivity(Intent(this, AdminLoginActivity::class.java))
            true
        }

        val layoutTestimonios = findViewById<LinearLayout>(R.id.layoutListaTestimonios)
        val tvEmpty = findViewById<TextView>(R.id.tvEmptyTestimonios)

        val listaTestimonios = listOf(
            Triple("Juan Pérez", "08/08/2025", "Excelente servicio, la comida espectacular."),
            Triple("María López", "05/08/2025", "Decoración impecable y atención de primera."),
            Triple("Carlos Gómez", "02/08/2025", "Todo salió perfecto, gracias a York y Katy.")
        )

        if (listaTestimonios.isNotEmpty()) {
            tvEmpty.visibility = View.GONE
            for ((nombre, fecha, texto) in listaTestimonios) {
                val view = layoutInflater.inflate(R.layout.item_testimonio, layoutTestimonios, false)
                view.findViewById<TextView>(R.id.tvNombreCliente).text = nombre
                view.findViewById<TextView>(R.id.tvFechaTestimonio).text = fecha
                view.findViewById<TextView>(R.id.tvTextoTestimonio).text = texto
                layoutTestimonios.addView(view)
            }
        } else {
            tvEmpty.visibility = View.VISIBLE
        }
    }
}






