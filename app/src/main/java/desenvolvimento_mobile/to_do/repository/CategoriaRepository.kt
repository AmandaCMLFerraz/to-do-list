package desenvolvimento_mobile.to_do.repository

import desenvolvimento_mobile.to_do.data.categoria.Categoria
import desenvolvimento_mobile.to_do.data.categoria.CategoriaDao

class CategoriaRepository(private val dao: CategoriaDao) {

    suspend fun getAll(): List<Categoria> = dao.getAll()

    suspend fun addCategoria(nome: String) {
        dao.insert(Categoria(nome = nome))
    }

    suspend fun deleteCategoria(categoria: Categoria) {
        dao.delete(categoria)
    }
}
