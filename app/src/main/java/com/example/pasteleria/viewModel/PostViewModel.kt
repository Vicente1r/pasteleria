package com.example.pasteleria.viewModel

import androidx.annotation.VisibleForTesting
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.pasteleria.data.model.Post
import com.example.pasteleria.data.repository.PostRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

// ViewModel que mantiene el estado de los datos obtenidos
class PostViewModel : ViewModel() {
    private val repository = PostRepository()

    // Flujo mutable que contiene la lista de posts.
    // Se marca como 'internal' para que sea accesible desde los tests del mismo módulo.
    // @VisibleForTesting es una buena práctica para indicar que se usa en pruebas.
    @VisibleForTesting
    internal val _postList = MutableStateFlow<List<Post>>(emptyList())

    // Flujo público de solo lectura para la UI
    val postList: StateFlow<List<Post>> = _postList

    // Se llama automáticamente al iniciar el ViewModel
    init {
        fetchPosts()
    }

    // Función que obtiene los datos en segundo plano usando corutinas
    private fun fetchPosts() {
        viewModelScope.launch {
            try {
                _postList.value = repository.getPosts()
            } catch (e: Exception) {
                // Es importante manejar los errores, por ejemplo, loggeándolos
                println("Error al obtener datos: ${e.localizedMessage}")
            }
        }
    }
}
