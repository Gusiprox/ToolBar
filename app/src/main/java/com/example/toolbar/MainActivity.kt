package com.example.toolbar

import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {

    companion object{
        val MSG_NAVEGAR = "Opcion navegar"
        val MSG_CONFIGURAR = "Opcion configurar"
        val MSG_SALIR = "Opcion salir"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        val toolbar = findViewById<Toolbar>(R.id.toolbar)
        toolbar.setTitle(R.string.app_name)

        setSupportActionBar(toolbar)

    }

    override fun onCreateOptionsMenu(menu: Menu?): Boolean {
        menuInflater.inflate(R.menu.menu_main, menu)
        return true;
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        when (item.itemId) {

            R.id.id_navegar -> {
                navegar(MSG_NAVEGAR);
                return true
            }

            R.id.id_configurar -> {
                navegar(MSG_CONFIGURAR);
                return true
            }

            R.id.id_salir -> {
                navegar(MSG_SALIR);
                return true
            }
        }
        return super.onOptionsItemSelected(item);
    }

    fun navegar(msg: String){
        val textMsg = findViewById<TextView>(R.id.mensaje)

        textMsg.text = msg
    }
}