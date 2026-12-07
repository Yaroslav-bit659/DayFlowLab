package ru.vsu.dayflowlab.room

import android.content.Intent
import android.os.Bundle
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import kotlinx.coroutines.launch
import ru.vsu.dayflowlab.R

class TasksActivity : PlannerActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val tagId = intent.getLongExtra("tagId", 0)
        val filtered = tagId > 0
        val title = if (filtered) "Тег «${intent.getStringExtra("tagName")}»" else "Задачи и теги"
        screen(title)
        if (!filtered) {
            addField("Название задачи", R.id.task_input, "Добавить задачу") { name ->
                dao.addTask(Task(title = name))
            }
        }
        val list = group()
        val tasks = if (filtered) dao.tasksForTag(tagId) else dao.allTasks()
        lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                tasks.collect { rows ->
                    list.removeAllViews()
                    if (rows.isEmpty()) label("Пока нет задач", parent = list)
                    rows.forEach { task ->
                        button(task.title, list) {
                            startActivity(Intent(this@TasksActivity, TaskDetailsActivity::class.java)
                                .putExtra("taskId", task.id))
                        }
                    }
                }
            }
        }
    }
}
