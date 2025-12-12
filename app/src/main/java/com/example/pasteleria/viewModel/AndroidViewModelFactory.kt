// RegistroViewModelFactory.kt
package com.example.pasteleria.viewModel

import android.app.Application
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider

/**
 * Factory específica para RegistroViewModel.
 * Esto es necesario porque RegistroViewModel hereda de AndroidViewModel y necesita el objeto Application.
 */
class RegistroViewModelFactory(
    private val application: Application
) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(RegistroViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return RegistroViewModel(application) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}