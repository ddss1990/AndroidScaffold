package com.base.androidscaffold

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.base.androidscaffold.data.CounterRepository
import com.base.androidscaffold.di.MainDispatcher
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class MainViewModel @Inject constructor(
    private val repository: CounterRepository,
    @param:MainDispatcher private val loadDispatcher: CoroutineDispatcher,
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

