package com.example.proyectofinal

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.fragment.app.commit
import androidx.fragment.app.replace
import com.google.android.material.bottomnavigation.BottomNavigationView

class Reserva : AppCompatActivity() {


    private lateinit var nav: BottomNavigationView

    private val onnavega= BottomNavigationView.OnNavigationItemSelectedListener {
            item ->
        when (item.itemId) {
            R.id.fr4 -> {
                supportFragmentManager.commit {
                    replace<Registro>(R.id.contenedorP2)
                    setReorderingAllowed(true)
                    addToBackStack("replacement")
                }
                true
            }

            R.id.fr5-> {
                supportFragmentManager.commit {
                    replace<DatosGuardados>(R.id.contenedorP2)
                    setReorderingAllowed(true)
                    addToBackStack("replacement")
                }
                true
            }



            else ->
                false
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContentView(R.layout.activity_reserva)

        nav=findViewById(R.id.menuP2)
        nav.setOnNavigationItemSelectedListener(onnavega)

        supportFragmentManager.commit {
            replace<Registro>(R.id.contenedorP2)
            setReorderingAllowed(true)
            addToBackStack("replacement")
        }



    }
}