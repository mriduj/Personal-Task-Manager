package com.example.personaltaskmanager

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.personaltaskmanager.adapter.TaskAdapter
import com.example.personaltaskmanager.database.TaskDatabase
import com.example.personaltaskmanager.network.QuoteResponse
import com.example.personaltaskmanager.network.RetrofitClient
import com.example.personaltaskmanager.utils.PrefsHelper
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response
import java.util.concurrent.Executors

class HomeActivity : AppCompatActivity() {

    private lateinit var tvGreeting:  TextView
    private lateinit var tvQuote:     TextView
    private lateinit var tvTaskCount: TextView
    private lateinit var tvEmpty:     TextView
    private lateinit var recyclerView: RecyclerView
    private lateinit var btnAddTask:  Button
    private lateinit var btnLogout:   Button
    private lateinit var adapter:     TaskAdapter
    private lateinit var db:          TaskDatabase
    private lateinit var prefs:       PrefsHelper

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_home)

        db    = TaskDatabase.getInstance(this)
        prefs = PrefsHelper(this)

        tvGreeting  = findViewById(R.id.tvGreeting)
        tvQuote     = findViewById(R.id.tvQuote)
        tvTaskCount = findViewById(R.id.tvTaskCount)
        tvEmpty     = findViewById(R.id.tvEmpty)
        recyclerView = findViewById(R.id.recyclerView)
        btnAddTask  = findViewById(R.id.btnAddTask)
        btnLogout   = findViewById(R.id.btnLogout)

        tvGreeting.text = "Hi, ${prefs.getUsername()} 👋"

        adapter = TaskAdapter(this, emptyList())
        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = adapter

        btnAddTask.setOnClickListener {
            startActivity(Intent(this, AddTaskActivity::class.java))
        }

        btnLogout.setOnClickListener {
            prefs.logout()
            Intent(this, LoginActivity::class.java).also {
                it.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
                startActivity(it)
                finish()
            }
        }

        fetchQuote()
    }

    override fun onResume() {
        super.onResume()
        loadTasks()  // refresh list every time we come back here
    }

    private fun loadTasks() {
        Executors.newSingleThreadExecutor().execute {
            val tasks        = db.taskDao().getAllTasks()
            val totalCount   = db.taskDao().getTotalCount()
            val pendingCount = db.taskDao().getPendingCount()

            runOnUiThread {
                adapter.updateTasks(tasks)

                tvTaskCount.text = "$totalCount task(s) | $pendingCount pending"

                if (tasks.isEmpty()) {
                    tvEmpty.visibility      = View.VISIBLE
                    recyclerView.visibility = View.GONE
                } else {
                    tvEmpty.visibility      = View.GONE
                    recyclerView.visibility = View.VISIBLE
                }
            }
        }
    }

    private fun fetchQuote() {
        RetrofitClient.apiService.getRandomQuote()
            .enqueue(object : Callback<List<QuoteResponse>> {
                override fun onResponse(
                    call: Call<List<QuoteResponse>>,
                    response: Response<List<QuoteResponse>>
                ) {
                    if (response.isSuccessful && !response.body().isNullOrEmpty()) {
                        val q = response.body()!![0]
                        tvQuote.text = "\"${q.quote}\" — ${q.author}"
                    }
                }
                override fun onFailure(call: Call<List<QuoteResponse>>, t: Throwable) {
                    tvQuote.text = "Keep going — every task completed is progress! 💪"
                }
            })
    }
}