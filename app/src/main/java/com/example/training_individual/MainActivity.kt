package com.example.training_individual

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import android.widget.ArrayAdapter
import android.widget.ListView
import android.widget.Toast
import com.example.training_individual.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val listView = findViewById<ListView>(R.id.list_view)
        val skills = arrayOf("dart","MVVM","MVC","clean architecture","Flutter")
        val listAdapter = ArrayAdapter(this,R.layout.text,skills)
        listView.adapter = listAdapter
        listView.setOnItemClickListener{parent,view,index,id->
            val skill = parent.getItemAtPosition(index) as String
            Toast.makeText(this,"You selected $skill",Toast.LENGTH_SHORT).show()
        }

    }
}