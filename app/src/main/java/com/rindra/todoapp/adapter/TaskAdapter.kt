package com.rindra.todoapp.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.rindra.todoapp.model.Task
import com.rindra.todoapp.R

//class TaskAdapter(private val items: List<Task>):
//    RecyclerView.Adapter<TaskAdapter.TaskViewHolder>()
//{
//    override fun onCreateViewHolder(
//        parent: ViewGroup,
//        viewType: Int
//    ): TaskViewHolder {
//        val view = LayoutInflater.from(parent.context)
//            .inflate(R.layout.task_item, parent, false)
//        return TaskViewHolder(view)
//    }
//
//    override fun onBindViewHolder(
//        holder: TaskViewHolder,
//        position: Int
//    ) {
//        holder.textView.text = items[position].title
//    }
//
//    override fun getItemCount(): Int {
//        return items.count()
//    }
//
//    class TaskViewHolder(view: View): RecyclerView.ViewHolder(view){
//        val textView: TextView = view.findViewById(R.id.textView)
//    }
//}

class TaskAdapter(val items:List<Task>):
    RecyclerView.Adapter<TaskAdapter.TaskViewHolder>(){
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): TaskViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.task_item_layout, parent, false)
        return TaskViewHolder(view)
    }

    override fun onBindViewHolder(
        holder: TaskViewHolder,
        position: Int
    ) {
        holder.titleView.text = items[position].title
    }

    override fun getItemCount(): Int {
        return items.count()
    }

    class TaskViewHolder(view: View): RecyclerView.ViewHolder(view){
        val titleView: TextView = view.findViewById(R.id.taskTitle)
    }
}