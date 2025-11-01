package desenvolvimento_mobile.to_do.data

import android.content.Context
import androidx.room.*
import desenvolvimento_mobile.to_do.data.categoria.Categoria
import desenvolvimento_mobile.to_do.data.categoria.CategoriaDao
import desenvolvimento_mobile.to_do.data.prioridade.PrioridadeConverter
import desenvolvimento_mobile.to_do.data.task.Task
import desenvolvimento_mobile.to_do.data.task.TaskDao

@Database(
    entities = [Task::class, Categoria::class],
    version = 2,
    exportSchema = false
)
@TypeConverters(PrioridadeConverter::class)
abstract class ToDoDatabase : RoomDatabase() {

    abstract fun taskDao(): TaskDao
    abstract fun categoriaDao(): CategoriaDao

    companion object {
        @Volatile
        private var INSTANCE: ToDoDatabase? = null

        fun getDatabase(context: Context): ToDoDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    ToDoDatabase::class.java,
                    "task_database"
                )
                    .fallbackToDestructiveMigration()
                    .build()
                INSTANCE = instance
                instance
            }
        }
    }
}
