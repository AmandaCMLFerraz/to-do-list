package desenvolvimento_mobile.to_do.data.categoria

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "categoria_table")
data class Categoria(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val nome: String
)