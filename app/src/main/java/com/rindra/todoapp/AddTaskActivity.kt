package com.rindra.todoapp

import android.os.Bundle
import android.widget.EditText
import android.widget.ImageButton
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.AppCompatButton
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class AddTaskActivity : AppCompatActivity() {

    private lateinit var closeAddTask: ImageButton
    private lateinit var titleInput: EditText
    private lateinit var addTaskButton: AppCompatButton

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_add_task)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        closeAddTask = findViewById(R.id.closeAddTask)
        closeAddTask.setOnClickListener {
            finish()
        }

        titleInput = findViewById(R.id.title)
        addTaskButton = findViewById(R.id.addTaskButton)

        addTaskButton.setOnClickListener {
            addTask()
        }
    }

    private fun addTask(){
        Toast.makeText(this, titleInput.text.toString(), Toast.LENGTH_SHORT).show()
    }
}