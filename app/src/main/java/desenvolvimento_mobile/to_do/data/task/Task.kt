package desenvolvimento_mobile.to_do.data.task

import androidx.room.Entity
import androidx.room.PrimaryKey
import desenvolvimento_mobile.to_do.data.prioridade.Prioridade

@Entity(tableName = "task_table")
data class Task(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val titulo: String,
    val descricao: String,
    val categoria: String,
    val prioridade: Prioridade,
    val concluida: Boolean = false
)