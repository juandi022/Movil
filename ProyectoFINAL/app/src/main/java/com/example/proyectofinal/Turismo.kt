package com.example.proyectofinal

import android.content.ClipData
import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.fragment.app.Fragment
import androidx.fragment.app.commit
import androidx.fragment.app.replace
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.bottomnavigation.BottomNavigationMenuView
import com.google.android.material.bottomnavigation.BottomNavigationView

class Turismo : AppCompatActivity() {

    private lateinit var nav: BottomNavigationView

    private val onnavega= BottomNavigationView.OnNavigationItemSelectedListener {
            item ->
        when (item.itemId) {
            R.id.fr1 -> {
                supportFragmentManager.commit {
                    replace<CiudadFragment>(R.id.contenedorP)
                    setReorderingAllowed(true)
                    addToBackStack("replacement")
                }
                true
            }

            R.id.fr2-> {
                supportFragmentManager.commit {
                    replace<PlayaFragment>(R.id.contenedorP)
                    setReorderingAllowed(true)
                    addToBackStack("replacement")
                }
                true
            }
            R.id.fr3-> {
                supportFragmentManager.commit {
                    replace<RuralFragment>(R.id.contenedorP)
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
        setContentView(R.layout.activity_turismo)

        nav=findViewById(R.id.menuP)
        nav.setOnNavigationItemSelectedListener(onnavega)

        supportFragmentManager.commit {
            replace<CiudadFragment>(R.id.contenedorP)
            setReorderingAllowed(true)
            addToBackStack("replacement")
        }


    }
}