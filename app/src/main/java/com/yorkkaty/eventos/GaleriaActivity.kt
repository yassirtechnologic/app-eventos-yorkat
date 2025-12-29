package com.yorkkaty.eventos

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.TextView
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.recyclerview.widget.GridLayoutManager
import com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import com.yorkkaty.eventos.utils.FirestoreHelper

class GaleriaActivity : BaseActivity() {

    private val auth by lazy { FirebaseAuth.getInstance() }
    private lateinit var adapter: GaleriaAdapter
    private lateinit var addFab: ExtendedFloatingActionButton
    private val items = mutableListOf<String>()

    /** 📸 Selector de imágenes */
    private val pickImageLauncher =
        registerForActivityResult(ActivityResultContracts.GetMultipleContents()) { uris ->
            if (!uris.isNullOrEmpty()) subirImagenesAFirebase(uris)
        }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentInBase(R.layout.activity_galeria)
        mostrarBotonVolver(true)
        setTituloBase("Galería")

        // 🔐 Acceso oculto al login de admin (mantener presionado el título)
        findViewById<TextView>(R.id.tvTituloGaleria)?.setOnLongClickListener {
            startActivity(Intent(this, AdminLoginActivity::class.java))
            true
        }

        val recycler = findViewById<androidx.recyclerview.widget.RecyclerView>(R.id.recyclerView)
        recycler.layoutManager = GridLayoutManager(this, 3)

        adapter = GaleriaAdapter(
            items,
            onClick = { uri -> ImagenCompletaActivity.abrir(this, uri) },
            onLongClick = { index ->
                if (isAdmin()) remover(index)
                else Toast.makeText(this, R.string.accion_solo_admin, Toast.LENGTH_SHORT).show()
            }
        )
        recycler.adapter = adapter

        addFab = findViewById(R.id.fabAdd)
        addFab.setOnClickListener {
            if (isAdmin()) pickImageLauncher.launch("image/*")
            else Toast.makeText(this, R.string.accion_solo_admin, Toast.LENGTH_SHORT).show()
        }
    }

    override fun onStart() {
        super.onStart()
        val currentUser = auth.currentUser
        if (currentUser == null) {
            // ✅ Iniciar sesión anónima automática
            auth.signInAnonymously()
                .addOnSuccessListener {
                    actualizarUiAdmin()
                    cargarImagenesDesdeFirestore()
                }
                .addOnFailureListener {
                    Toast.makeText(this, "Error iniciando sesión anónima ❌", Toast.LENGTH_SHORT).show()
                }
        } else {
            actualizarUiAdmin()
            cargarImagenesDesdeFirestore()
        }
    }

    /** ✅ Verifica si el usuario actual es administrador */
    private fun isAdmin(): Boolean {
        val user = auth.currentUser
        val admins = listOf(
            "mquintana2111@gmail.com",
            "carvajalyork89@gmail.com",
            "yorkat@gmail.com"
        )
        return user?.email in admins
    }

    /** 👁 Control visual del botón según el rol */
    private fun actualizarUiAdmin() {
        if (::addFab.isInitialized) {
            if (isAdmin()) {
                addFab.show()
                addFab.isEnabled = true
            } else {
                addFab.hide()
                addFab.isEnabled = false
            }
        }
    }

    /** ☁️ Cargar imágenes desde Firestore */
    private fun cargarImagenesDesdeFirestore() {
        FirestoreHelper.obtenerImagenes(
            context = this,
            onResult = { urls ->
                runOnUiThread {
                    items.clear()
                    items.addAll(urls)
                    adapter.notifyDataSetChanged()
                }
            },
            onError = { e ->
                runOnUiThread {
                    Toast.makeText(
                        this,
                        "Error al cargar imágenes ❌: ${e.localizedMessage ?: "Desconocido"}",
                        Toast.LENGTH_SHORT
                    ).show()
                }
            }
        )
    }

    /** 🚀 Subir imágenes al Storage y guardar en Firestore */
    private fun subirImagenesAFirebase(uris: List<Uri>) {
        uris.forEach { uri ->
            FirestoreHelper.subirImagen(
                context = this,
                uri = uri,
                onSuccess = {
                    Toast.makeText(this, "Imagen subida correctamente ✅", Toast.LENGTH_SHORT).show()
                    cargarImagenesDesdeFirestore()
                },
                onError = { e ->
                    Toast.makeText(
                        this,
                        "Error al subir imagen ❌: ${e.localizedMessage ?: "Desconocido"}",
                        Toast.LENGTH_SHORT
                    ).show()
                }
            )
        }
    }

    /** 🗑 Eliminar imagen (Storage + Firestore) */
    private fun remover(index: Int) {
        if (index in items.indices) {
            val url = items[index]
            FirestoreHelper.eliminarImagen(
                url = url,
                onSuccess = {
                    runOnUiThread {
                        items.removeAt(index)
                        adapter.notifyDataSetChanged()
                        Toast.makeText(this, "Imagen eliminada correctamente ✅", Toast.LENGTH_SHORT).show()
                    }
                },
                onError = { e ->
                    runOnUiThread {
                        Toast.makeText(
                            this,
                            "Error al eliminar imagen ❌: ${e.localizedMessage ?: "Desconocido"}",
                            Toast.LENGTH_SHORT
                        ).show()
                    }
                }
            )
        }
    }
}


























