package com.yorkkaty.eventos

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class EventosAdapter(
    private val eventos: MutableList<Evento>,
    private val onClick: ((Evento) -> Unit)? = null
) : RecyclerView.Adapter<EventosAdapter.VH>() {

    class VH(v: View) : RecyclerView.ViewHolder(v) {
        val tvNombre: TextView = v.findViewById(R.id.tvNombre)
        val tvFecha: TextView = v.findViewById(R.id.tvFecha)
        val tvUbicacion: TextView = v.findViewById(R.id.tvUbicacion)
        val tvDescripcion: TextView = v.findViewById(R.id.tvDescripcion)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_evento, parent, false)
        return VH(view)
    }

    override fun onBindViewHolder(holder: VH, position: Int) {
        val e = eventos[position]
        holder.tvNombre.text = e.nombre
        holder.tvFecha.text = e.fecha
        holder.tvUbicacion.text = e.ubicacion
        holder.tvDescripcion.text = e.descripcion

        holder.itemView.setOnClickListener { onClick?.invoke(e) }
    }

    override fun getItemCount(): Int = eventos.size

    // Helpers útiles para actualizar la lista sin recrear el adapter
    fun replaceAll(nuevos: List<Evento>) {
        eventos.clear()
        eventos.addAll(nuevos)
        notifyDataSetChanged()
    }

    fun add(evento: Evento) {
        val pos = eventos.size
        eventos.add(evento)
        notifyItemInserted(pos)
    }

    fun removeAt(pos: Int) {
        if (pos in eventos.indices) {
            eventos.removeAt(pos)
            notifyItemRemoved(pos)
        }
    }
}


