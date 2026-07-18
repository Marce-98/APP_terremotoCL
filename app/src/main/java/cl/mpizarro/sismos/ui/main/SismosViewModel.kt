package cl.mpizarro.sismos.ui.main

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import cl.mpizarro.sismos.data.model.Sismo
import cl.mpizarro.sismos.data.repository.SismosRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import java.io.IOException

/** Estados posibles de la pantalla principal. */
sealed interface SismosUiState {
    data object Cargando : SismosUiState
    data class Exito(val sismos: List<Sismo>) : SismosUiState
    data class Error(val esProblemaDeRed: Boolean) : SismosUiState
}

class SismosViewModel(
    private val repository: SismosRepository = SismosRepository()
) : ViewModel() {

    private val _uiState = MutableStateFlow<SismosUiState>(SismosUiState.Cargando)
    val uiState: StateFlow<SismosUiState> = _uiState.asStateFlow()

    /** Lista completa sin filtrar, cacheada en memoria. */
    private var todos: List<Sismo> = emptyList()

    /** Magnitud mínima seleccionada en los chips (0.0 = todos). */
    private var magnitudMinima = 0.0

    init {
        cargarSismos()
    }

    fun cargarSismos() {
        viewModelScope.launch {
            _uiState.value = SismosUiState.Cargando
            try {
                todos = repository.obtenerSismosRecientes()
                emitirFiltrados()
            } catch (e: IOException) {
                _uiState.value = SismosUiState.Error(esProblemaDeRed = true)
            } catch (e: Exception) {
                _uiState.value = SismosUiState.Error(esProblemaDeRed = false)
            }
        }
    }

    fun filtrarPorMagnitud(minima: Double) {
        magnitudMinima = minima
        if (todos.isNotEmpty()) emitirFiltrados()
    }

    private fun emitirFiltrados() {
        val filtrados = todos.filter { it.magnitude.value >= magnitudMinima }
        _uiState.value = SismosUiState.Exito(filtrados)
    }
}
