package com.yorkkaty.eventos

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.view.inputmethod.InputMethodManager
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.button.MaterialButton
import com.google.android.material.textfield.TextInputEditText
import com.google.firebase.auth.FirebaseAuth
import android.util.Patterns

class AdminLoginActivity : AppCompatActivity() {

    private lateinit var auth: FirebaseAuth
    private lateinit var etEmail: TextInputEditText
    private lateinit var etPassword: TextInputEditText
    private lateinit var btnLogin: MaterialButton
    private lateinit var btnCancelar: MaterialButton
    private lateinit var progress: View

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_admin_login)

        auth = FirebaseAuth.getInstance()

        etEmail = findViewById(R.id.etEmail)
        etPassword = findViewById(R.id.etPassword)
        btnLogin = findViewById(R.id.btnLogin)
        btnCancelar = findViewById(R.id.btnCancelar)
        progress = findViewById(R.id.progress)

        btnLogin.setOnClickListener { loginAdmin() }
        btnCancelar.setOnClickListener { finish() }
    }

    private fun loginAdmin() {
        val email = etEmail.text?.toString()?.trim()?.lowercase().orEmpty()
        val pass = etPassword.text?.toString()?.trim().orEmpty()

        // Validaciones de entrada
        if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            etEmail.error = "Email no válido"
            etEmail.requestFocus()
            return
        }
        if (pass.isEmpty()) {
            etPassword.error = "Ingresa tu contraseña"
            etPassword.requestFocus()
            return
        }

        hideKeyboard()
        setLoading(true)

        auth.signInWithEmailAndPassword(email, pass)
            .addOnCompleteListener { task ->
                setLoading(false)

                if (task.isSuccessful) {
                    val user = auth.currentUser
                    val isAdmin = Admins.isAllowed(user?.email, user?.uid)

                    if (isAdmin) {
                        Toast.makeText(this, "Acceso concedido ✅", Toast.LENGTH_SHORT).show()
                        goToAdminPanel()
                    } else {
                        // No autorizado: cerrar sesión y avisar
                        auth.signOut()
                        etPassword.setText("") // limpiar por seguridad
                        Toast.makeText(this, "No tienes permisos de administrador ❌", Toast.LENGTH_LONG).show()
                    }
                } else {
                    val msg = task.exception?.localizedMessage ?: "Error al iniciar sesión"
                    Toast.makeText(this, msg, Toast.LENGTH_LONG).show()
                }
            }
    }

    private fun goToAdminPanel() {
        val i = Intent(this, AdminPanelActivity::class.java)
        i.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_NEW_TASK)
        startActivity(i)
        finish()
    }

    private fun setLoading(loading: Boolean) {
        progress.visibility = if (loading) View.VISIBLE else View.GONE
        btnLogin.isEnabled = !loading
        btnCancelar.isEnabled = !loading
        etEmail.isEnabled = !loading
        etPassword.isEnabled = !loading
    }

    private fun hideKeyboard() {
        val imm = getSystemService(INPUT_METHOD_SERVICE) as InputMethodManager
        currentFocus?.windowToken?.let { token ->
            imm.hideSoftInputFromWindow(token, 0)
        }
    }
}





