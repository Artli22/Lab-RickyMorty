package com.limaa.lab9moviles.ui.theme.ViewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.compose.viewModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class EstadosViewModel: ViewModel() {
    private val _state = MutableStateFlow(PantallasStates())
    val state = _state.asStateFlow()

    init {
        cambiarEstado()
    }

    fun cambiarEstado(){

        _state.update {
            PantallasStates(isloading = true, isError = false, showData = false)
        }

        viewModelScope.launch {
            delay(1500)
        }
        val numRandom = (0..10).random()

        if (numRandom % 2 == 0) {
            _state.update { stateClass -> stateClass.copy(
                isloading = false,
                isError = false,
                showData = true,
            ) }
        } else {
            _state.update { stateClass -> stateClass.copy(
                isloading = false,
                isError = true,
                showData = false,
            ) }
        }
    }
}