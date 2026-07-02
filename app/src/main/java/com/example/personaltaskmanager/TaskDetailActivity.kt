package com.example.personaltaskmanager

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import com.example.personaltaskmanager.database.TaskDatabase
import java.text.SimpleDateFormat
import java.util.*
import java.util.concurrent.Executors

class TaskDetailActivity : AppCompatActivity() {

    private lateinit var tvPriority:   TextView
    private lateinit var tvTitle:      TextView
    private lateinit var tvDesc:       TextView
    private lateinit var tvStatus:     TextView
    private lateinit var tvDate:       TextView
    private lateinit var btnMarkDone:  Button
    private lateinit var btnDelete:    Button
    private lateinit var btnBack:      TextView
    private lateinit var db:           TaskDatabase

    private var taskId   = -1
    private var isDone   = false
    private var priority = "Medium"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_task_detail)

        db = TaskDatabase.getInstance(this)

        // Read data from Intent
        taskId   = intent.getIntExtra("TASK_ID", -1)
        val title = intent.getStringExtra("TASK_TITLE") ?: ""
        val desc  = intent.getStringExtra("TASK_DESC")  ?: ""
        priority  = intent.getStringExtra("TASK_PRIORITY") ?: "Medium"
        isDone    = intent.getBooleanExtra("TASK_DONE", false)
        val date  = intent.getLongExtra("TASK_DATE", 0L)

        // Find views
        tvPriority  = findViewById(R.id.tvPriority)
        tvTitle     = findViewById(R.id.tvDetailTitle)
        tvDesc      = findViewById(R.id.tvDetailDesc)
        tvStatus    = findViewById(R.id.tvDetailStatus)
        tvDate      = findViewById(R.id.tvDetailDate)
        btnMarkDone = findViewById(R.id.btnMarkDone)
        btnDelete   = findViewById(R.id.btnDelete)
        btnBack     = findViewById(R.id.btnBack)

        // Fill views
        tvTitle.text = title
        tvDesc.text  = if (desc.isEmpty()) "No description added." else desc

        // Format date
        val sdf = SimpleDateFormat("dd MMM yyyy, hh:mm a", Locale.getDefault())
        tvDate.text = "Created: ${sdf.format(Date(date))}"

        // Priority badge
        tvPriority.text = "  $priority Priority  "
        val priorityColour = when (priority) {
            "High" -> ContextCompat.getColor(this, R.color.taskHigh)
            "Low"  -> ContextCompat.getColor(this, R.color.taskLow)
            else   -> ContextCompat.getColor(this, R.color.taskMedium)
        }
        tvPriority.setBackgroundColor(priorityColour)

        updateStatusLabel()

        btnBack.setOnClickListener { finish() }
        btnMarkDone.setOnClickListener { markDone() }
        btnDelete.setOnClickListener   { deleteTask() }
    }

    private fun updateStatusLabel() {
        if (isDone) {
            tvStatus.text = "Status: ✅ Completed"
            tvStatus.setTextColor(ContextCompat.getColor(this, R.color.taskDone))
            btnMarkDone.isEnabled = false
            btnMarkDone.alpha     = 0.5f
        } else {
            tvStatus.text = "Status: ⏳ Pending"
            tvStatus.setTextColor(ContextCompat.getColor(this, R.color.taskPending))
        }
    }

    private fun markDone() {
        Executors.newSingleThreadExecutor().execute {
            val task = db.taskDao().getTaskById(taskId)
            task?.let {
                it.isDone = true
                db.taskDao().update(it)
                runOnUiThread {
                    isDone = true
                    updateStatusLabel()
                    Toast.makeText(this, "Task completed! 🎉", Toast.LENGTH_SHORT).show()
                }
            }
        }
    }

    private fun deleteTask() {
        Executors.newSingleThreadExecutor().execute {
            val task = db.taskDao().getTaskById(taskId)
            task?.let {
                db.taskDao().delete(it)
                runOnUiThread {
                    Toast.makeText(this, "Task deleted", Toast.LENGTH_SHORT).show()
                    finish()
                }
            }
        }
    }
}