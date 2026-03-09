package com.example.loginlocal.ui

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.example.loginlocal.R
import com.example.loginlocal.session.SessionManager
import com.example.loginlocal.ui.LoginActivity

class HomeActivity : AppCompatActivity() {

    private lateinit var session: SessionManager

    companion object {
        private const val TAG = "AuthHome"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        session = SessionManager(this)

        if (!session.isLoggedIn()) {
            Log.w(TAG, "Sin sesión, redirigiendo a Login")
            goLogin()
            return
        }

        setContentView(R.layout.activity_home)

        val name = session.getName()
        val email = session.getEmail()

        findViewById<TextView>(R.id.tvWelcome).text = "Bienvenido, $name"
        findViewById<TextView>(R.id.tvEmail).text = "Email: $email"

        findViewById<Button>(R.id.btnLogout).setOnClickListener {
            Log.i(TAG, "Logout")
            session.logout()
            goLogin()
        }
    }

    private fun goLogin() {
        startActivity(Intent(this, LoginActivity::class.java))
        finish()
    }
}