package com.yorkkaty.eventos

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView

data class Categoria(val titulo: String, val imgRes: Int, val desc: String, val key: String)

class MenuComidaActivity : BaseActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentInBase(R.layout.activity_menu_comida)
        mostrarBotonVolver(true)

        // Acceso admin oculto (long-press en el botón volver)
        findViewById<android.view.View>(R.id.btnVolver)?.setOnLongClickListener {
            startActivity(Intent(this, AdminLoginActivity::class.java))
            true
        }

        renderCategorias(cargarCategorias())
    }

    private fun cargarCategorias(): List<Categoria> = listOf(
        // Comienzo del menú
        Categoria(getString(R.string.presentacion_titulo), R.drawable.presentacion, getString(R.string.presentacion_desc), "presentacion"),
        Categoria(getString(R.string.entrantes_titulo),    R.drawable.entrantes,    getString(R.string.entrantes_desc),    "entrantes"),
        Categoria(getString(R.string.ensaladas_titulo),    R.drawable.ensaladas,    getString(R.string.ensaladas_desc),    "ensaladas"),
        Categoria(getString(R.string.pollo_titulo),        R.drawable.pollo,        getString(R.string.pollo_desc),        "pollo"),
        Categoria(getString(R.string.pescado_titulo),      R.drawable.pescado,      getString(R.string.pescado_desc),      "pescado"),
        Categoria(getString(R.string.cerdo_titulo),        R.drawable.cerdo,        getString(R.string.cerdo_desc),        "cerdo"),
        Categoria(getString(R.string.ternera_titulo),      R.drawable.ternera,      getString(R.string.ternera_desc),      "ternera"),
        Categoria(getString(R.string.marisco_titulo),      R.drawable.marisco,      getString(R.string.marisco_desc),      "marisco"),
        // 🔁 Movido aquí: Veganos/Celíacos (va con la comida)
        Categoria(getString(R.string.veganos_celiacos_titulo), R.drawable.vegano_celiacos, getString(R.string.veganos_celiacos_desc), "veganos"),
        // Bebidas / Alcohol al final
        Categoria(getString(R.string.bebidas_titulo),      R.drawable.bebidas,      getString(R.string.bebidas_desc),      "bebidas"),
        Categoria(getString(R.string.alcohol_titulo),      R.drawable.alcohol,      getString(R.string.alcohol_desc),      "alcohol"),
        // Postres
        Categoria(getString(R.string.pasteles_titulo),     R.drawable.pasteles,     getString(R.string.pasteles_desc),     "pasteles")
    )

    private fun renderCategorias(items: List<Categoria>) {
        val contenedor = findViewById<LinearLayout>(R.id.layoutListaPlatos)
        val inflater = LayoutInflater.from(this)

        items.forEach { cat ->
            val card = inflater.inflate(R.layout.item_plato, contenedor, false)
            card.findViewById<ImageView>(R.id.imgPlato).setImageResource(cat.imgRes)
            card.findViewById<TextView>(R.id.tvNombrePlato).text = cat.titulo
            card.findViewById<TextView>(R.id.tvDescripcionPlato).text = cat.desc
            card.setOnClickListener { abrirDetalle(cat.key) }
            contenedor.addView(card)
        }
    }

    private fun abrirDetalle(key: String) {
        val intent = when (key) {
            "presentacion" -> Intent(this, PresentacionActivity::class.java)
            "entrantes"    -> Intent(this, EntrantesActivity::class.java)
            "ensaladas"    -> Intent(this, EnsaladasActivity::class.java)
            "pollo"        -> Intent(this, PolloActivity::class.java)
            "pescado"      -> Intent(this, PescadoActivity::class.java)
            "cerdo"        -> Intent(this, CerdoActivity::class.java)
            "ternera"      -> Intent(this, TerneraActivity::class.java)
            "marisco"      -> Intent(this, MariscoActivity::class.java)
            "veganos"      -> Intent(this, VeganosCeliacosActivity::class.java)
            "bebidas"      -> Intent(this, BebidasActivity::class.java)
            "alcohol"      -> Intent(this, AlcoholActivity::class.java)
            "pasteles"     -> Intent(this, PastelesActivity::class.java)
            else -> null
        }
        intent?.let { startActivity(it) }
    }
}







