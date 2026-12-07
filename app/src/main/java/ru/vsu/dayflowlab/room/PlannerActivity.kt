package ru.vsu.dayflowlab.room

import android.database.sqlite.SQLiteException
import android.widget.Button
import android.widget.EditText
import androidx.lifecycle.lifecycleScope
import kotlinx.coroutines.launch
import ru.vsu.dayflowlab.ui.LabActivity

abstract class PlannerActivity : LabActivity() {
    protected val dao by lazy { PlannerDatabase.get(this).tasks() }

    protected fun addField(hint: String, id: Int, actionText: String, add: suspend (String) -> Unit) {
        val field: EditText = input(hint, 120).apply {
            this.id = id
            setSingleLine(true)
        }
        lateinit var submit: Button
        submit = button(actionText) {
            val value = field.text.toString().trim()
            if (value.isEmpty()) {
                field.error = hint
                return@button
            }
            submit.isEnabled = false
            field.isEnabled = false
            lifecycleScope.launch {
                try {
                    add(value)
                    field.text.clear()
                } catch (_: SQLiteException) {
                    message("Не удалось сохранить данные")
                } finally {
                    field.isEnabled = true
                    submit.isEnabled = true
                }
            }
        }
    }
}
