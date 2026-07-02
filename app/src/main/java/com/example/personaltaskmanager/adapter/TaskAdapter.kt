package com.example.personaltaskmanager.adapter

import android.content.Context
import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import com.example.personaltaskmanager.R
import com.example.personaltaskmanager.TaskDetailActivity
import com.example.personaltaskmanager.model.Task

class TaskAdapter(
    private val context: Context,
    private var tasks: List<Task>
) : RecyclerView.Adapter<TaskAdapter.TaskViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): TaskViewHolder {
        val view = LayoutInflater.from(context)
            .inflate(R.layout.item_task, parent, false)
        return TaskViewHolder(view)
    }

    override fun onBindViewHolder(holder: TaskViewHolder, position: Int) {
        val task = tasks[position]

        holder.tvTitle.text    = task.title
        holder.tvDesc.text     = if (task.description.isEmpty()) "No description" else task.description
        holder.tvPriority.text = "${task.priority} Priority"
        holder.tvStatus.text   = if (task.isDone) "✅" else "⏳"

        // Priority colour on the strip and text
        val colour = when (task.priority) {
            "High"   -> ContextCompat.getColor(context, R.color.taskHigh)
            "Low"    -> ContextCompat.getColor(context, R.color.taskLow)
            else     -> ContextCompat.getColor(context, R.color.taskMedium)
        }
        holder.viewStrip.setBackgroundColor(colour)
        holder.tvPriority.setTextColor(colour)

        // Open detail screen on tap
        holder.itemView.setOnClickListener {
            Intent(context, TaskDetailActivity::class.java).apply {
                putExtra("TASK_ID",       task.id)
                putExtra("TASK_TITLE",    task.title)
                putExtra("TASK_DESC",     task.description)
                putExtra("TASK_PRIORITY", task.priority)
                putExtra("TASK_DONE",     task.isDone)
                putExtra("TASK_DATE",     task.createdAt)
                context.startActivity(this)
            }
        }
    }

    override fun getItemCount() = tasks.size

    fun updateTasks(newTasks: List<Task>) {
        tasks = newTasks
        notifyDataSetChanged()
    }

    class TaskViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvTitle:    TextView = itemView.findViewById(R.id.tvItemTitle)
        val tvDesc:     TextView = itemView.findViewById(R.id.tvItemDesc)
        val tvPriority: TextView = itemView.findViewById(R.id.tvItemPriority)
        val tvStatus:   TextView = itemView.findViewById(R.id.tvItemStatus)
        val viewStrip:  View     = itemView.findViewById(R.id.viewPriorityStrip)
    }
}