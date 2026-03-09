package com.example.loginlocal.ui



import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.loginlocal.R
import com.example.loginlocal.data.UserStore
import com.example.loginlocal.session.SessionManager
import com.example.loginlocal.ui.HomeActivity
import com.example.loginlocal.ui.RegisterActivity

class LoginActivity : AppCompatActivity() {

    private lateinit var session: SessionManager
    private lateinit var store: UserStore

    companion object {
        private const val TAG = "AuthLogin"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        session = SessionManager(this)
        store = UserStore(this)

        if (session.isLoggedIn()) {
            Log.i(TAG, "Sesión activa, redirigiendo a Home")
            goHome()
            return
        }

        setContentView(R.layout.activity_login)

        val etEmail = findViewById<EditText>(R.id.etEmail)
        val etPassword = findViewById<EditText>(R.id.etPassword)

        findViewById<Button>(R.id.btnLogin).setOnClickListener {
            val email = etEmail.text.toString().trim()
            val password = etPassword.text.toString()

            if (email.isBlank()) {
                etEmail.error = "Campo requerido"
                return@setOnClickListener
            }
            if (!android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
                etEmail.error = "Correo inválido"
                return@setOnClickListener
            }
            if (password.length < 6) {
                etPassword.error = "Mínimo 6 caracteres"
                return@setOnClickListener
            }

            val user = store.login(email, password)
            if (user != null) {
                Log.i(TAG, "Login OK: ${user.email}")
                session.saveSession(user.email, user.fullName)
                goHome()
            } else {
                Log.w(TAG, "Login fallido (credenciales)")
                Toast.makeText(this, "Credenciales incorrectas", Toast.LENGTH_SHORT).show()
            }
        }

        findViewById<Button>(R.id.btnGoRegister).setOnClickListener {
            startActivity(Intent(this, RegisterActivity::class.java))
        }
    }

    private fun goHome() {
        startActivity(Intent(this, HomeActivity::class.java))
        finish()
    }
}