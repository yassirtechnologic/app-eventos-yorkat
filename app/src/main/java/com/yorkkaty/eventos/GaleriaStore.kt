package com.yorkkaty.eventos

import android.content.Context
import android.util.Log
import org.json.JSONArray
import org.json.JSONException

object GaleriaStore {

    private const val TAG = "GaleriaStore"
    private const val PREFS = "gallery_prefs"
    private const val KEY = "uris_v1"
    private const val OLD_KEY = "uris"

    private fun prefs(context: Context) =
        context.getSharedPreferences(PREFS, Context.MODE_PRIVATE)

    /** 📤 Cargar imágenes guardadas (soporta content:// y https://) */
    fun cargar(context: Context): MutableList<String> {
        val prefs = prefs(context)
        val raw = prefs.getString(KEY, null) ?: prefs.getString(OLD_KEY, "[]")
        val lista = mutableListOf<String>()

        try {
            val arr = JSONArray(raw ?: "[]")
            for (i in 0 until arr.length()) {
                val uri = arr.optString(i)
                // ✅ Aceptar tanto URIs locales como remotos
                if (!uri.isNullOrBlank() &&
                    (uri.startsWith("content://") || uri.startsWith("https://"))
                ) {
                    lista.add(uri)
                }
            }
        } catch (e: JSONException) {
            Log.w(TAG, "⚠️ Error leyendo galería: ${e.localizedMessage}")
        } catch (e: Exception) {
            Log.e(TAG, "❌ Excepción inesperada al cargar galería", e)
        }

        Log.i(TAG, "📸 Galería cargada: ${lista.size} imágenes encontradas.")
        return lista
    }

    /** 💾 Guardar lista de URIs */
    fun guardar(context: Context, uris: List<String>) {
        val arr = JSONArray()
        uris.filter { it.isNotBlank() }.forEach { arr.put(it) }

        try {
            prefs(context).edit().putString(KEY, arr.toString()).apply()
            Log.i(TAG, "✅ Galería actualizada con ${uris.size} imágenes.")
        } catch (e: Exception) {
            Log.e(TAG, "❌ Error guardando galería: ${e.localizedMessage}")
        }
    }

    /** 🧹 Borrar todo */
    fun clear(context: Context) {
        try {
            prefs(context).edit().remove(KEY).apply()
            Log.i(TAG, "🧹 Galería limpiada completamente.")
        } catch (e: Exception) {
            Log.e(TAG, "❌ Error limpiando galería: ${e.localizedMessage}")
        }
    }
}



