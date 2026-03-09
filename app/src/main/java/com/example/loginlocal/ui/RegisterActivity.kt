package com.example.loginlocal.ui

import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.loginlocal.R
import com.example.loginlocal.data.UserStore

class RegisterActivity : AppCompatActivity() {

    companion object {
        private const val TAG = "AuthRegister"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_register)

        val store = UserStore(this)

        val etEmail = findViewById<EditText>(R.id.etEmail)
        val etName = findViewById<EditText>(R.id.etName)
        val etPass = findViewById<EditText>(R.id.etPassword)
        val etPass2 = findViewById<EditText>(R.id.etPassword2)

        findViewById<Button>(R.id.btnCreate).setOnClickListener {
            val email = etEmail.text.toString().trim()
            val name = etName.text.toString().trim()
            val p1 = etPass.text.toString()
            val p2 = etPass2.text.toString()

            if (email.isBlank() || name.isBlank() || p1.isBlank() || p2.isBlank()) {
                Toast.makeText(this, "Complete todos los campos", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            if (!android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
                etEmail.error = "Correo inválido"
                return@setOnClickListener
            }
            if (p1.length < 6) {
                etPass.error = "Mínimo 6 caracteres"
                return@setOnClickListener
            }
            if (p1 != p2) {
                etPass2.error = "No coincide"
                return@setOnClickListener
            }
            if (store.userExists(email)) {
                Toast.makeText(this, "Ese correo ya está registrado", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val ok = store.register(email, p1, name)
            if (ok) {
                Log.i(TAG, "Usuario creado: $email")
                Toast.makeText(this, "Cuenta creada. Ahora inicia sesión.", Toast.LENGTH_SHORT).show()
                finish() // vuelve al login
            } else {
                Log.e(TAG, "No se pudo crear usuario (registro)")
                Toast.makeText(this, "No se pudo crear la cuenta", Toast.LENGTH_SHORT).show()
            }
        }
    }
}