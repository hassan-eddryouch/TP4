package com.example.tp4

import android.os.Bundle
import android.widget.ListView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import android.widget.Toast

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets }
        val listV = findViewById<ListView>(R.id.listFr)
        val fruits = listOf(
            Fruit(name = getString(R.string.p), calories = getString(R.string.pm),
                img = R.drawable.pomme
            ),
            Fruit(name = getString(R.string.b), calories = getString(R.string.bn),
                img = R.drawable.banane),
            Fruit(name = getString(R.string.o), calories = getString(R.string.or),
                img = R.drawable.orange))
        val adapter = MyAdapter(context = this, fruit = fruits)
        listV.adapter = adapter
        listV.setOnItemClickListener { _, _, position, _ ->
            val fruit = fruits[position]
            Toast.makeText(
                this,
                "Fruit : ${fruit.name} → ${fruit.calories}",
                Toast.LENGTH_SHORT
            ).show()
        }
    }
}
