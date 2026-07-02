package com.example.personaltaskmanager.database

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import com.example.personaltaskmanager.model.Task

@Dao
interface TaskDao {

    @Insert
    fun insert(task: Task)

    @Update
    fun update(task: Task)

    @Delete
    fun delete(task: Task)

    @Query("SELECT * FROM tasks ORDER BY created_at DESC")
    fun getAllTasks(): List<Task>

    @Query("SELECT * FROM tasks WHERE id = :taskId")
    fun getTaskById(taskId: Int): Task?

    @Query("SELECT COUNT(*) FROM tasks WHERE is_done = 0")
    fun getPendingCount(): Int

    @Query("SELECT COUNT(*) FROM tasks")
    fun getTotalCount(): Int
}