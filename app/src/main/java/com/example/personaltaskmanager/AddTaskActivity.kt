package com.example.personaltaskmanager

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.personaltaskmanager.database.TaskDatabase
import com.example.personaltaskmanager.model.Task
import java.util.concurrent.Executors

class AddTaskActivity : AppCompatActivity() {

    private lateinit var etTitle:   EditText
    private lateinit var etDesc:    EditText
    private lateinit var btnSave:   Button
    private lateinit var btnBack:   TextView
    private lateinit var btnHigh:   Button
    private lateinit var btnMedium: Button
    private lateinit var btnLow:    Button
    private lateinit var db:        TaskDatabase

    private var selectedPriority = "Medium"  // default

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_add_task)

        db       = TaskDatabase.getInstance(this)
        etTitle  = findViewById(R.id.etTaskTitle)
        etDesc   = findViewById(R.id.etTaskDesc)
        btnSave  = findViewById(R.id.btnSaveTask)
        btnBack  = findViewById(R.id.btnBack)
        btnHigh  = findViewById(R.id.btnHigh)
        btnMedium = findViewById(R.id.btnMedium)
        btnLow   = findViewById(R.id.btnLow)

        btnBack.setOnClickListener { finish() }

        // Priority selection
        btnHigh.setOnClickListener {
            selectedPriority = "High"
            highlightPriority(btnHigh)
            Toast.makeText(this, "Priority set to High", Toast.LENGTH_SHORT).show()
        }
        btnMedium.setOnClickListener {
            selectedPriority = "Medium"
            highlightPriority(btnMedium)
            Toast.makeText(this, "Priority set to Medium", Toast.LENGTH_SHORT).show()
        }
        btnLow.setOnClickListener {
            selectedPriority = "Low"
            highlightPriority(btnLow)
            Toast.makeText(this, "Priority set to Low", Toast.LENGTH_SHORT).show()
        }

        btnSave.setOnClickListener { saveTask() }
    }

    private fun highlightPriority(selected: Button) {
        // Reset all to half opacity, selected to full
        listOf(btnHigh, btnMedium, btnLow).forEach { it.alpha = 0.4f }
        selected.alpha = 1.0f
    }

    private fun saveTask() {
        val title = etTitle.text.toString().trim()
        val desc  = etDesc.text.toString().trim()

        if (title.isEmpty()) {
            etTitle.error = "Title is required"
            etTitle.requestFocus()
            return
        }

        val task = Task(
            title       = title,
            description = desc,
            priority    = selectedPriority
        )

        Executors.newSingleThreadExecutor().execute {
            db.taskDao().insert(task)
            runOnUiThread {
                Toast.makeText(this, "Task saved! ✅", Toast.LENGTH_SHORT).show()
                finish()
            }
        }
    }
}