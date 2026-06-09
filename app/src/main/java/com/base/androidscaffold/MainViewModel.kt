package com.base.androidscaffold

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.base.androidscaffold.data.CounterRepository
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class MainViewModel(
    private val repository: CounterRepository,
    private val loadDispatcher: CoroutineDispatcher = Dispatchers.Main.immediate,
) : ViewModel() {
    private val _uiState = MutableStateFlow(MainUiState())
    val uiState: StateFlow<MainUiState> = _uiState.asStateFlow()

    init {
        viewModelScope.launch(loadDispatcher) {
            val title = repository.loadTitle()
            _uiState.update { it.copy(title = title, loaded = true) }
        }
    }

    fun increment() {
        _uiState.update { it.copy(counter = repository.nextCounter(it.counter)) }
    }
}

