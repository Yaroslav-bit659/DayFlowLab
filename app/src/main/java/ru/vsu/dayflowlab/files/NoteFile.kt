package ru.vsu.dayflowlab.files

import android.content.Context
import android.util.AtomicFile
import java.io.File
import java.io.FileNotFoundException

object NoteFile {
    private fun file(context: Context) = AtomicFile(File(context.filesDir, "note.txt"))

    @Synchronized
    fun write(context: Context, text: String) {
        val file = file(context)
        val output = file.startWrite()
        try {
            output.write(text.toByteArray(Charsets.UTF_8))
            file.finishWrite(output)
        } catch (error: Exception) {
            file.failWrite(output)
            throw error
        }
    }

    @Synchronized
    fun read(context: Context): String? = try {
        file(context).openRead().bufferedReader(Charsets.UTF_8).use { it.readText() }
    } catch (_: FileNotFoundException) {
        null
    }
}
