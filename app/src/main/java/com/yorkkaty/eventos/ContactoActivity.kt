package com.yorkkaty.eventos

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.util.Patterns
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast

class ContactoActivity : BaseActivity() {

    private val telefonoWhatsApp = "+34666030923"
    private val emailDestino = "Yorkat@gmail.com"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentInBase(R.layout.activity_contacto)
        mostrarBotonVolver(true)

        findViewById<TextView>(R.id.tvTituloBase)?.text = getString(R.string.contacto_titulo)

        // Acceso admin oculto
        findViewById<View>(R.id.btnVolver)?.setOnLongClickListener {
            startActivity(Intent(this, AdminLoginActivity::class.java))
            true
        }

        val etNombre = findViewById<EditText>(R.id.etNombre)
        val etEmail = findViewById<EditText>(R.id.etEmail)
        val etMensaje = findViewById<EditText>(R.id.etMensaje)
        val btnWhatsApp = findViewById<Button>(R.id.btnEnviarWhatsApp)
        val btnEmail = findViewById<Button>(R.id.btnEnviarEmail)

        btnWhatsApp.setOnClickListener {
            val nombre = etNombre.text.toString().trim()
            val mensaje = etMensaje.text.toString().trim()
            val emailUser = etEmail.text.toString().trim()

            if (nombre.isEmpty() || mensaje.isEmpty()) {
                Toast.makeText(this, "Por favor, completa nombre y mensaje", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val texto = buildString {
                append("Hola, soy $nombre. ")
                append(mensaje)
                if (emailUser.isNotEmpty()) append("\nEmail: $emailUser")
            }

            val numeroSinMas = telefonoWhatsApp.replace("+", "").replace(" ", "")
            val url = "https://wa.me/$numeroSinMas?text=${Uri.encode(texto)}"
            val intent = Intent(Intent.ACTION_VIEW, Uri.parse(url))

            if (intent.resolveActivity(packageManager) != null) {
                startActivity(intent)
            } else {
                Toast.makeText(this, "No se encontró WhatsApp instalado", Toast.LENGTH_SHORT).show()
            }
        }

        btnEmail.setOnClickListener {
            val nombre = etNombre.text.toString().trim()
            val mensaje = etMensaje.text.toString().trim()
            val emailUser = etEmail.text.toString().trim()

            if (nombre.isEmpty() || mensaje.isEmpty()) {
                Toast.makeText(this, "Por favor, completa nombre y mensaje", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (emailUser.isNotEmpty() && !Patterns.EMAIL_ADDRESS.matcher(emailUser).matches()) {
                Toast.makeText(this, "El email que ingresaste no es válido", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val asunto = "Contacto desde la app Eventos York & Katy"
            val cuerpo = """
                Nombre: $nombre
                Email: $emailUser

                Mensaje:
                $mensaje
            """.trimIndent()

            val intent = Intent(Intent.ACTION_SENDTO).apply {
                data = Uri.parse("mailto:$emailDestino")
                putExtra(Intent.EXTRA_SUBJECT, asunto)
                putExtra(Intent.EXTRA_TEXT, cuerpo)
            }

            if (intent.resolveActivity(packageManager) != null) {
                startActivity(intent)
            } else {
                Toast.makeText(this, "No se encontró una app de correo", Toast.LENGTH_SHORT).show()
            }
        }
    }
}










