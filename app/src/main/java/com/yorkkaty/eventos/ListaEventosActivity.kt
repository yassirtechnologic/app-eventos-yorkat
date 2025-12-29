package com.yorkkaty.eventos

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.TextView
import androidx.recyclerview.widget.ItemTouchHelper
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.firebase.auth.FirebaseAuth

class ListaEventosActivity : BaseActivity() {

    private lateinit var rvEventos: RecyclerView
    private lateinit var tvEmpty: TextView
    private lateinit var adapter: EventosAdapter
    private lateinit var storage: EventoStorage
    private val auth by lazy { FirebaseAuth.getInstance() }

    // Lista que el adapter va a mostrar y que podremos mutar (borrado por swipe)
    private val data: MutableList<Evento> = mutableListOf()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Inserta el contenido en el layout base con botón back unificado
        setContentInBase(R.layout.activity_lista_eventos)
        mostrarBotonVolver(true)

        storage = EventoStorage(this)

        rvEventos = findViewById(R.id.rvEventos)
        tvEmpty = findViewById(R.id.tvEmpty)
        rvEventos.layoutManager = LinearLayoutManager(this)

        val isAdmin = Admins.isAllowed(auth.currentUser?.email, auth.currentUser?.uid)

        // ➕ Crear evento (solo admin)
        findViewById<Button>(R.id.btnCrearEvento)?.apply {
            visibility = if (isAdmin) View.VISIBLE else View.GONE
            setOnClickListener {
                startActivity(Intent(this@ListaEventosActivity, FormularioActivity::class.java))
            }
        }

        // Adapter
        adapter = EventosAdapter(data)
        rvEventos.adapter = adapter

        // Borrado por swipe (solo admin)
        if (isAdmin) attachSwipeToDelete()

        // Cargar datos iniciales
        cargarEventos()
    }

    override fun onResume() {
        super.onResume()
        // Recalcular permisos por si cambió el usuario
        val isAdmin = Admins.isAllowed(auth.currentUser?.email, auth.currentUser?.uid)
        findViewById<Button>(R.id.btnCrearEvento)?.visibility = if (isAdmin) View.VISIBLE else View.GONE

        // Habilitar o quitar el swipe según rol actual
        rvEventos.itemAnimator = rvEventos.itemAnimator // mantiene animaciones
        rvEventos.setOnTouchListener(null) // limpia listeners anteriores
        rvEventos.adapter = adapter
        if (isAdmin) attachSwipeToDelete()

        cargarEventos()
    }

    private fun cargarEventos() {
        val nuevos = storage.obtenerEventos()
        data.clear()
        data.addAll(nuevos)
        adapter.notifyDataSetChanged()

        tvEmpty.visibility = if (data.isEmpty()) View.VISIBLE else View.GONE
    }

    private fun attachSwipeToDelete() {
        val callback = object : ItemTouchHelper.SimpleCallback(0, ItemTouchHelper.LEFT or ItemTouchHelper.RIGHT) {
            override fun onMove(
                recyclerView: RecyclerView,
                viewHolder: RecyclerView.ViewHolder,
                target: RecyclerView.ViewHolder
            ): Boolean = false

            override fun onSwiped(viewHolder: RecyclerView.ViewHolder, direction: Int) {
                val pos = viewHolder.bindingAdapterPosition
                // Borra del storage (si existe) y de la lista visible
                if (pos in data.indices) {
                    storage.eliminarEvento(pos)
                    data.removeAt(pos)
                    adapter.notifyItemRemoved(pos)
                    tvEmpty.visibility = if (data.isEmpty()) View.VISIBLE else View.GONE
                } else {
                    adapter.notifyDataSetChanged()
                }
            }
        }
        ItemTouchHelper(callback).attachToRecyclerView(rvEventos)
    }
}






