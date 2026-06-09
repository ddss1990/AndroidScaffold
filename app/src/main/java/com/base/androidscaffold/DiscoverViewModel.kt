package com.base.androidscaffold

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.base.androidscaffold.data.FeaturedPostRepository
import com.base.androidscaffold.data.NetworkResult
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class DiscoverViewModel(
    private val featuredPostRepository: FeaturedPostRepository,
    private val loadDispatcher: CoroutineDispatcher = Dispatchers.Main.immediate,
) : ViewModel() {
    private val _uiState = MutableStateFlow(DiscoverUiState())
    val uiState: StateFlow<DiscoverUiState> = _uiState.asStateFlow()

    fun loadFeaturedPost() {
        _uiState.update { it.copy(featuredPostState = NetworkResult.Loading) }
        viewModelScope.launch(loadDispatcher) {
            val result = featuredPostRepository.loadFeaturedPostTitle()
            _uiState.update { it.copy(featuredPostState = result) }
        }
    }
}

class DiscoverViewModelFactory(
    private val featuredPostRepository: FeaturedPostRepository,
    private val dispatcher: CoroutineDispatcher = Dispatchers.Main.immediate,
) : ViewModelProvider.Factory {
    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(DiscoverViewModel::class.java)) {
            return DiscoverViewModel(
                featuredPostRepository = featuredPostRepository,
                loadDispatcher = dispatcher,
            ) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class: ${modelClass.name}")
    }
}

