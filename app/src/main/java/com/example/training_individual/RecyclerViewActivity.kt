package com.example.training_individual

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class RecyclerViewActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var skills: List<Skills>



    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_recycler_view)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        recyclerView = findViewById<RecyclerView>(R.id.my_skills_list)
        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.setHasFixedSize(true)
        getData()


    }

    private fun getData(){
        skills = arrayListOf<Skills>(
            Skills(image = R.drawable.ic_text,title = "Dart", subtitle = "Programing language"),
            Skills(image = R.drawable.ic_image,title = "Flutter", subtitle = "Cross platform"),
            Skills(title = "MVVM", subtitle = "Architecture pattern"),
            Skills(image = R.drawable.ic_edit,title = "Clean Architecture", subtitle = "Design pattern"),
            Skills(image = R.drawable.ic_list,title = "Firebase", subtitle = "Act like Backend server"),
            Skills(image = R.drawable.ic_camera,title = "Stripe", subtitle = "Payment gateway"),
            Skills(image = R.drawable.ic_checkbox,title = "Hive", subtitle = "Local Database"),
            Skills(image = R.drawable.ic_launcher_background,title = "SqlLite", subtitle = "Local Database"),
            Skills(image = R.drawable.ic_launcher_foreground,title = "Room", subtitle = "Local Database"),
            Skills(image = R.drawable.ic_rating,title = "Github", subtitle = "Version Control"),
            Skills(image = R.drawable.ic_camera,title = "Kotlin", subtitle = "Programming language"),
            Skills(image = R.drawable.ic_toggle,title = "XML", subtitle = "Text Markup language"),
            Skills(image = R.drawable.ic_time,title = "Dart", subtitle = "Flutter"),
            Skills(image = R.drawable.ic_text,title = "Dart", subtitle = "Flutter"),
            Skills(image = R.drawable.ic_text,title = "Dart", subtitle = "Flutter"),
            Skills(title = "Dart", subtitle = "Flutter"),
            Skills(title = "Dart", subtitle = "Flutter"),
            Skills(image = R.drawable.ic_text,title = "Dart", subtitle = "Flutter"),
)
        recyclerView.adapter = SkillsRecyclerAdapter(skills)

    }


}