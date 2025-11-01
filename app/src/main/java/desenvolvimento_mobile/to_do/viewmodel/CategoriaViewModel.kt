package desenvolvimento_mobile.to_do.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import desenvolvimento_mobile.to_do.data.categoria.Categoria
import desenvolvimento_mobile.to_do.repository.CategoriaRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class CategoriaViewModel(private val repository: CategoriaRepository) : ViewModel() {

    private val _categorias = MutableStateFlow<List<Categoria>>(emptyList())
    val categorias = _categorias.asStateFlow()

    fun loadCategorias() {
        viewModelScope.launch {
            _categorias.value = repository.getAll()
        }
    }

    fun addCategoria(nome: String) {
        viewModelScope.launch {
            repository.addCategoria(nome)
            loadCategorias()
        }
    }

    fun deleteCategoria(categoria: Categoria) {
        viewModelScope.launch {
            repository.deleteCategoria(categoria)
            loadCategorias()
        }
    }
}
