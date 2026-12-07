package ru.vsu.dayflowlab

import android.content.Intent
import android.os.Bundle
import ru.vsu.dayflowlab.camera.CameraActivity
import ru.vsu.dayflowlab.files.FileActivity
import ru.vsu.dayflowlab.room.TasksActivity
import ru.vsu.dayflowlab.ui.LabActivity

class MainActivity : LabActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        screen("DayFlow Lab", back = false)
        button("Файл заметки") { startActivity(Intent(this, FileActivity::class.java)) }
        button("Снимок с камеры") { startActivity(Intent(this, CameraActivity::class.java)) }
        button("Задачи и теги · Room") { startActivity(Intent(this, TasksActivity::class.java)) }
    }
}
