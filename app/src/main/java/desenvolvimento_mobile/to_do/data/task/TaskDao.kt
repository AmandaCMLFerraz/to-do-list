package desenvolvimento_mobile.to_do.data.task

import androidx.room.*

@Dao
interface TaskDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(task: Task)

    @Update
    suspend fun update(task: Task)

    @Delete
    suspend fun delete(task: Task)

    @Query("SELECT * FROM task_table ORDER BY id DESC")
    suspend fun getAll(): List<Task>

    @Query(
        """
        SELECT * FROM task_table 
        WHERE titulo LIKE '%' || :query || '%' 
        OR descricao LIKE '%' || :query || '%' 
        OR categoria LIKE '%' || :query || '%' 
        OR prioridade LIKE '%' || :query || '%'
        ORDER BY id DESC
        """
    )
    suspend fun search(query: String): List<Task>
}
