package desenvolvimento_mobile.to_do.repository

import desenvolvimento_mobile.to_do.data.task.Task
import desenvolvimento_mobile.to_do.data.task.TaskDao

class TaskRepository(private val dao: TaskDao) {
    suspend fun insert(task: Task) = dao.insert(task)
    suspend fun update(task: Task) = dao.update(task)
    suspend fun delete(task: Task) = dao.delete(task)
    suspend fun getAll() = dao.getAll()
    suspend fun search(query: String): List<Task> = dao.search(query)
}