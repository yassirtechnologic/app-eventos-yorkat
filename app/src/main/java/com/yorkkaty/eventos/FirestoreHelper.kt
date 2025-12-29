package com.yorkkaty.eventos.utils

import android.content.Context
import android.net.Uri
import android.util.Log
import com.google.firebase.FirebaseApp
import com.google.firebase.Timestamp
import com.google.firebase.appcheck.FirebaseAppCheck
import com.google.firebase.appcheck.playintegrity.PlayIntegrityAppCheckProviderFactory
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.Query
import com.google.firebase.storage.FirebaseStorage
import java.util.UUID

object FirestoreHelper {

    private val firestore = FirebaseFirestore.getInstance()
    private val storage = FirebaseStorage.getInstance()
    private const val TAG = "FirestoreHelper"

    /** 🚀 Inicializar App Check (una sola vez) */
    fun initAppCheck(context: Context) {
        try {
            if (FirebaseApp.getApps(context).isEmpty()) {
                FirebaseApp.initializeApp(context)
                Log.d(TAG, "✅ Firebase inicializado")
            }
            val appCheck = FirebaseAppCheck.getInstance()
            appCheck.installAppCheckProviderFactory(
                PlayIntegrityAppCheckProviderFactory.getInstance()
            )
            Log.d(TAG, "✅ App Check activo")
        } catch (e: Exception) {
            Log.w(TAG, "⚠️ Error al inicializar App Check: ${e.localizedMessage}")
        }
    }

    /** 🔼 Subir imagen al Storage y guardar su URL en Firestore */
    fun subirImagen(
        context: Context,
        uri: Uri,
        onSuccess: (String) -> Unit,
        onError: (Exception) -> Unit
    ) {
        try {
            val auth = FirebaseAuth.getInstance()
            val user = auth.currentUser

            // 🔐 Asegurar autenticación (admin o anónimo)
            if (user == null) {
                Log.w(TAG, "⚠️ Usuario no autenticado, iniciando sesión anónima...")
                auth.signInAnonymously()
                    .addOnSuccessListener {
                        Log.d(TAG, "✅ Sesión anónima iniciada correctamente.")
                        subirImagen(context, uri, onSuccess, onError)
                    }
                    .addOnFailureListener { e ->
                        Log.e(TAG, "❌ No se pudo autenticar anónimamente.", e)
                        onError(e)
                    }
                return
            }

            initAppCheck(context)

            val fileName = "galeria/${UUID.randomUUID()}"
            val ref = storage.reference.child(fileName)

            Log.d(TAG, "🚀 Iniciando subida de imagen...")

            ref.putFile(uri)
                .addOnSuccessListener {
                    ref.downloadUrl.addOnSuccessListener { downloadUrl ->
                        val data = hashMapOf(
                            "url" to downloadUrl.toString(),
                            "timestamp" to Timestamp.now(),
                            "uid" to user.uid
                        )

                        // 📁 Guardar en colección "galeria"
                        firestore.collection("galeria")
                            .add(data)
                            .addOnSuccessListener {
                                Log.d(TAG, "✅ Imagen guardada en Firestore: $downloadUrl")
                                onSuccess(downloadUrl.toString())
                            }
                            .addOnFailureListener { e ->
                                Log.e(TAG, "❌ Error guardando URL en Firestore", e)
                                onError(e)
                            }
                    }
                }
                .addOnFailureListener { e ->
                    Log.e(TAG, "❌ Error al subir imagen", e)
                    onError(e)
                }

        } catch (e: Exception) {
            Log.e(TAG, "❌ Excepción al subir imagen", e)
            onError(e)
        }
    }

    /** ☁️ Obtener imágenes desde Firestore (ordenadas por fecha descendente) */
    fun obtenerImagenes(
        context: Context,
        onResult: (List<String>) -> Unit,
        onError: (Exception) -> Unit
    ) {
        try {
            initAppCheck(context)

            firestore.collection("galeria")
                .orderBy("timestamp", Query.Direction.DESCENDING)
                .get()
                .addOnSuccessListener { result ->
                    val urls = result.documents.mapNotNull { it.getString("url") }
                    Log.d(TAG, "✅ ${urls.size} imágenes cargadas desde Firestore")
                    onResult(urls)
                }
                .addOnFailureListener { e ->
                    Log.e(TAG, "❌ Error al obtener imágenes", e)
                    onError(e)
                }

        } catch (e: Exception) {
            Log.e(TAG, "❌ Excepción al obtener imágenes", e)
            onError(e)
        }
    }

    /** 🗑 Eliminar imagen tanto del Firestore como del Storage */
    fun eliminarImagen(
        url: String,
        onSuccess: () -> Unit,
        onError: (Exception) -> Unit
    ) {
        try {
            firestore.collection("galeria")
                .whereEqualTo("url", url)
                .get()
                .addOnSuccessListener { query ->
                    if (!query.isEmpty) {
                        val docId = query.documents[0].id
                        firestore.collection("galeria").document(docId).delete()
                            .addOnSuccessListener {
                                val ref = storage.getReferenceFromUrl(url)
                                ref.delete()
                                    .addOnSuccessListener {
                                        Log.d(TAG, "🗑 Imagen eliminada correctamente: $url")
                                        onSuccess()
                                    }
                                    .addOnFailureListener { e ->
                                        Log.e(TAG, "⚠️ Error al eliminar del Storage", e)
                                        onError(e)
                                    }
                            }
                            .addOnFailureListener { e ->
                                Log.e(TAG, "⚠️ Error al eliminar de Firestore", e)
                                onError(e)
                            }
                    } else {
                        Log.w(TAG, "⚠️ No se encontró el documento para eliminar: $url")
                        onSuccess()
                    }
                }
                .addOnFailureListener { e ->
                    Log.e(TAG, "❌ Error buscando imagen para eliminar", e)
                    onError(e)
                }
        } catch (e: Exception) {
            Log.e(TAG, "❌ Excepción al eliminar imagen", e)
            onError(e)
        }
    }
}









