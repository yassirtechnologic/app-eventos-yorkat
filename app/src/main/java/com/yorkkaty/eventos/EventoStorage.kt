package com.yorkkaty.eventos

import android.content.Context
import java.io.File
import java.nio.charset.Charset
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken

/**
 * Persistencia local de eventos en JSON (almacenamiento interno).
 * - Seguro ante archivos vacíos/corruptos
 * - Lectura/Escritura UTF-8
 * - Métodos utilitarios para editar/eliminar
 */
class EventoStorage(private val context: Context) {

    private val fileName = "eventos.json"
    private val gson = Gson()
    private val lock = Any()

    private fun file(): File = File(context.filesDir, fileName)

    fun guardarEvento(evento: Evento) {
        synchronized(lock) {
            val eventos = obtenerEventos().toMutableList()
            eventos.add(evento)
            escribirLista(eventos)
        }
    }

    fun obtenerEventos(): List<Evento> {
        synchronized(lock) {
            return try {
                val f = file()
                if (!f.exists() || f.length() == 0L) return emptyList()
                val json = f.readText(Charset.forName("UTF-8"))
                val type = object : TypeToken<List<Evento>>() {}.type
                gson.fromJson<List<Evento>>(json, type) ?: emptyList()
            } catch (e: Exception) {
                emptyList()
            }
        }
    }

    fun eliminarEvento(index: Int): Boolean {
        synchronized(lock) {
            val eventos = obtenerEventos().toMutableList()
            if (index !in eventos.indices) return false
            eventos.removeAt(index)
            escribirLista(eventos)
            return true
        }
    }

    fun reemplazarEvento(index: Int, evento: Evento): Boolean {
        synchronized(lock) {
            val eventos = obtenerEventos().toMutableList()
            if (index !in eventos.indices) return false
            eventos[index] = evento
            escribirLista(eventos)
            return true
        }
    }

    fun limpiarTodo() {
        synchronized(lock) {
            if (file().exists()) file().delete()
        }
    }

    private fun escribirLista(eventos: List<Evento>) {
        val json = gson.toJson(eventos)
        file().writeText(json, Charsets.UTF_8)
    }
}

