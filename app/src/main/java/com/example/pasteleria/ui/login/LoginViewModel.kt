package com.example.pasteleria.ui.login

import android.app.Application
import androidx.compose.runtime.getValue // <-- IMPORTACIÓN AÑADIDA
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue // <-- IMPORTACIÓN AÑADIDA
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.pasteleria.data.database.BaseDeDatos
import com.example.pasteleria.data.repository.UsuarioRepository
import com.example.pasteleria.utils.SessionManager
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlin.text.trim

class LoginViewModel(application: Application) : AndroidViewModel(application) {

    private val repository: UsuarioRepository

    init {
        val usuarioDao = BaseDeDatos.getDatabase(application).usuarioDao()
        repository = UsuarioRepository(usuarioDao)
    }

    var uiState by mutableStateOf(LoginUiState())
        private set

    fun onCorreoChange(value: String) {
        uiState = uiState.copy(correo = value, mensaje = "")
    }

    fun onClaveChange(value: String) {
        uiState = uiState.copy(clave = value, mensaje = "")
    }

    fun submit(onSuccess: (String) -> Unit) {
        uiState = uiState.copy(isLoading = true, mensaje = "")

        viewModelScope.launch(Dispatchers.IO) {
            val user = repository.buscarUsuario(
                uiState.correo.trim(),
                uiState.clave
            )

            launch(Dispatchers.Main) {
                uiState = uiState.copy(isLoading = false)
                if (user != null) {
                    // Guardamos la sesión del usuario
                    SessionManager.saveSession(getApplication(), user.nombreCompleto)
                    SessionManager.saveUserEmail(getApplication(), user.correo)
                    // Si encontramos el usuario, navegamos. Pasamos el nombre completo.
                    onSuccess(user.nombreCompleto)
                } else {
                    uiState = uiState.copy(mensaje = "Correo o clave incorrectos")
                }
            }
        }
    }
}
