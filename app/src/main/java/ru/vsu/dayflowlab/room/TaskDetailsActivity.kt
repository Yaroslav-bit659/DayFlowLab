package ru.vsu.dayflowlab.room

import android.content.Intent
import android.os.Bundle
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import kotlinx.coroutines.launch
import ru.vsu.dayflowlab.R

class TaskDetailsActivity : PlannerActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val id = intent.getLongExtra("taskId", 0)
        if (id <= 0) { finish(); return }
        screen("Карточка задачи")
        val title = label("", 22)
        label("Подзадачи", 20)
        val children = group()
        addField("Название подзадачи", R.id.child_input, "Добавить подзадачу") { name ->
            dao.addTask(Task(title = name, parentId = id))
        }
        label("Теги", 20)
        val tags = group()
        addField("Название тега", R.id.tag_input, "Привязать тег") { name ->
            if (!dao.attachTag(id, name)) message("Этот тег уже привязан")
        }
        lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                launch {
                    dao.observeTask(id).collect { task ->
                        if (task == null) finish() else title.text = task.title
                    }
                }
                launch {
                    dao.children(id).collect { rows ->
                        children.removeAllViews()
                        if (rows.isEmpty()) label("Подзадач пока нет", parent = children)
                        rows.forEach { label("•  ${it.title}", parent = children) }
                    }
                }
                launch {
                    dao.tagsForTask(id).collect { rows ->
                        tags.removeAllViews()
                        if (rows.isEmpty()) label("Тегов пока нет", parent = tags)
                        rows.forEach { tag ->
                            button("#${tag.name} · показать задачи", tags) {
                                startActivity(Intent(this@TaskDetailsActivity, TasksActivity::class.java)
                                    .putExtra("tagId", tag.id).putExtra("tagName", tag.name))
                            }
                        }
                    }
                }
            }
        }
    }
}
