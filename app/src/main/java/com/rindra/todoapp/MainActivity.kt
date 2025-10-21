package com.rindra.todoapp

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.floatingactionbutton.FloatingActionButton
import com.rindra.todoapp.adapter.TaskAdapter
import com.rindra.todoapp.model.Task

class MainActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
//        recyclerView = findViewById(R.id.recyclerView)
//        recyclerView.layoutManager = LinearLayoutManager(this)
//
//        val tasks = listOf<Task>(
//            Task(1, "Learn new things"),
//            Task(2, "Learn new things"),
//            Task(3, "Learn new things"),
//            Task(4, "Learn new things"),
//            Task(5, "Learn new things"),
//            Task(6, "Learn new things"),
//        )
//
//        taskAdapter = TaskAdapter(tasks)
//        recyclerView.adapter = taskAdapter
//
//        addTaskButton = findViewById(R.id.fabAddTask)
//        addTaskButton.setOnClickListener {
//            val intent = Intent(this, AddTaskActivity::class.java)
//            startActivity(intent)
//        }

        recyclerView = findViewById(R.id.recyclerView)
        recyclerView.layoutManager = LinearLayoutManager(this)

        val tasks = listOf<Task>(
            Task(1, "Mamafa trano"),
            Task(2, "Manao projet"),
            Task(id=3, "Misakafo")
        )

        val adapter = TaskAdapter(tasks)
        recyclerView.adapter = adapter
    }
}