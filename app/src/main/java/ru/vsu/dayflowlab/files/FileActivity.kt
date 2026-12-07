package ru.vsu.dayflowlab.files

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.lifecycle.lifecycleScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import ru.vsu.dayflowlab.R
import ru.vsu.dayflowlab.ui.LabActivity
import java.io.IOException

class FileActivity : LabActivity() {
    private lateinit var editor: EditText
    private lateinit var status: TextView
    private lateinit var save: Button
    private lateinit var read: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        screen("Файл заметки")
        label("note.txt · внутреннее хранилище")
        editor = input("Текст заметки", 40000).apply {
            id = R.id.file_text
            minLines = 3
        }
        save = button("Записать файл") { accessFile(write = true) }
        read = button("Прочитать файл") { accessFile(write = false) }
        status = label("")
    }

    private fun accessFile(write: Boolean) {
        val draft = editor.text.toString()
        save.isEnabled = false
        read.isEnabled = false
        editor.isEnabled = false
        lifecycleScope.launch {
            try {
                if (write) {
                    withContext(Dispatchers.IO) { NoteFile.write(applicationContext, draft) }
                    status.text = "Сохранено в note.txt"
                } else {
                    val stored = withContext(Dispatchers.IO) { NoteFile.read(applicationContext) }
                    if (stored != null) editor.setText(stored)
                    status.text = if (stored == null) "Файла пока нет" else "Прочитано из note.txt"
                }
            } catch (_: IOException) {
                status.text = "Не удалось открыть или записать файл"
            } finally {
                save.isEnabled = true
                read.isEnabled = true
                editor.isEnabled = true
            }
        }
    }
}
