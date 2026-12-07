package ru.vsu.dayflowlab.room

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Transaction
import kotlinx.coroutines.flow.Flow

@Dao
abstract class TaskDao {
    @Insert
    abstract suspend fun addTask(task: Task): Long

    @Query("SELECT * FROM tasks WHERE id = :id")
    abstract fun observeTask(id: Long): Flow<Task?>

    @Query("SELECT * FROM tasks WHERE parentId IS NULL ORDER BY id DESC")
    abstract fun allTasks(): Flow<List<Task>>

    @Query("SELECT * FROM tasks WHERE parentId = :taskId ORDER BY id")
    abstract fun children(taskId: Long): Flow<List<Task>>

    @Query("SELECT tags.* FROM tags JOIN task_tags ON tags.id = task_tags.tagId WHERE task_tags.taskId = :taskId ORDER BY tags.name")
    abstract fun tagsForTask(taskId: Long): Flow<List<Tag>>

    @Query("SELECT tasks.* FROM tasks JOIN task_tags ON tasks.id = task_tags.taskId WHERE task_tags.tagId = :tagId ORDER BY tasks.id DESC")
    abstract fun tasksForTag(tagId: Long): Flow<List<Task>>

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    abstract suspend fun insertTag(tag: Tag): Long

    @Query("SELECT id FROM tags WHERE name = :name")
    abstract suspend fun tagId(name: String): Long

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    abstract suspend fun insertLink(link: TaskTag): Long

    @Transaction
    open suspend fun attachTag(taskId: Long, name: String): Boolean {
        insertTag(Tag(name = name))
        return insertLink(TaskTag(taskId, tagId(name))) != -1L
    }
}
