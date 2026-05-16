package com.example.bea

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import androidx.appcompat.app.AppCompatActivity

class SplashActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_splash)


        // Ocultar barras del sistema (Modo Inmersivo)
        androidx.core.view.WindowCompat.setDecorFitsSystemWindows(window, false)
        androidx.core.view.WindowInsetsControllerCompat(window, window.decorView).apply {
            hide(androidx.core.view.WindowInsetsCompat.Type.systemBars())
            systemBarsBehavior = androidx.core.view.WindowInsetsControllerCompat.BEHAVIOR_SHOW_TRANSIENT_BARS_BY_SWIPE
        }

        // Temporizador de 3 segundos (3000 milisegundos)
        Handler(Looper.getMainLooper()).postDelayed({

            // Creamos un "Intent" (una ruta) para ir de esta pantalla a MainActivity
            val intent = Intent(this, MainActivity::class.java)
            startActivity(intent)

            // Cerramos la pantalla Splash para que el usuario no pueda volver a ella presionando "Atrás"
            finish()

        }, 3000)
    }
}