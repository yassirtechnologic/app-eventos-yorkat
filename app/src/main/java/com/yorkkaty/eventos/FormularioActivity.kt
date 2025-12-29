package com.yorkkaty.eventos

import android.content.Intent
import android.os.Bundle
import android.view.inputmethod.InputMethodManager
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import com.google.firebase.auth.FirebaseAuth

class FormularioActivity : BaseActivity() {

    private val auth by lazy { FirebaseAuth.getInstance() }
    private val storage by lazy { EventoStorage(this) }

    private lateinit var etNombre: EditText
    private lateinit var etFecha: EditText
    private lateinit var etUbicacion: EditText
    private lateinit var etDescripcion: EditText
    private lateinit var btnGuardar: Button

    private var isSaving = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Inserta el contenido del formulario dentro del layout base
        setContentInBase(R.layout.formulario_evento)
        mostrarBotonVolver(true)
        setTituloBase("Reserva tu evento")

        initViews()
        btnGuardar.setOnClickListener { onGuardar() }
    }

    private fun initViews() {
        etNombre = findViewById(R.id.etNombre)
        etFecha = findViewById(R.id.etFecha)
        etUbicacion = findViewById(R.id.etUbicacion)
        etDescripcion = findViewById(R.id.etDescripcion)
        btnGuardar = findViewById(R.id.btnGuardar)
    }

    private fun onGuardar() {
        if (isSaving) return

        val nombre = etNombre.text.toString().trim()
        val fecha = etFecha.text.toString().trim()
        val ubicacion = etUbicacion.text.toString().trim()
        val descripcion = etDescripcion.text.toString().trim()

        when {
            nombre.isEmpty() -> {
                etNombre.error = "Ingresa el nombre del evento"
                etNombre.requestFocus()
                return
            }
            fecha.isEmpty() -> {
                etFecha.error = "Ingresa la fecha"
                etFecha.requestFocus()
                return
            }
            ubicacion.isEmpty() -> {
                etUbicacion.error = "Ingresa la ubicación"
                etUbicacion.requestFocus()
                return
            }
            descripcion.isEmpty() -> {
                etDescripcion.error = "Describe el evento"
                etDescripcion.requestFocus()
                return
            }
        }

        hideKeyboard()
        setSaving(true)

        val evento = Evento(
            nombre = nombre,
            fecha = fecha,
            ubicacion = ubicacion,
            descripcion = descripcion
        )

        try {
            storage.guardarEvento(evento)
            Toast.makeText(this, "Evento reservado con éxito ✅", Toast.LENGTH_SHORT).show()
            setResult(RESULT_OK)
            finish()
        } catch (e: Exception) {
            setSaving(false)
            Toast.makeText(
                this,
                "Error al guardar: ${e.localizedMessage ?: "error desconocido"}",
                Toast.LENGTH_LONG
            ).show()
        }
    }

    private fun setSaving(saving: Boolean) {
        isSaving = saving
        btnGuardar.isEnabled = !saving
        etNombre.isEnabled = !saving
        etFecha.isEnabled = !saving
        etUbicacion.isEnabled = !saving
        etDescripcion.isEnabled = !saving
    }

    private fun hideKeyboard() {
        val imm = getSystemService(INPUT_METHOD_SERVICE) as InputMethodManager
        currentFocus?.windowToken?.let {
            imm.hideSoftInputFromWindow(it, 0)
        }
    }
}











