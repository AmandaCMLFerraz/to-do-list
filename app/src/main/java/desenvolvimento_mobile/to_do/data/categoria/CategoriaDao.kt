package desenvolvimento_mobile.to_do.data.categoria

import androidx.room.*

@Dao
interface CategoriaDao {

    @Query("SELECT * FROM categoria_table")
    suspend fun getAll(): List<Categoria>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(categoria: Categoria)

    @Delete
    suspend fun delete(categoria: Categoria)
}
