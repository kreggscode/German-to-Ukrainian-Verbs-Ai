package com.kreggscode.german_ukrainianverbs.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.kreggscode.german_ukrainianverbs.data.model.UkrainianVerbPair
import com.kreggscode.german_ukrainianverbs.data.repository.VerbRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import javax.inject.Inject

@HiltViewModel
class UkrainianVerbsViewModel @Inject constructor(
    private val repository: VerbRepository
) : ViewModel() {
    
    private val _searchQuery = MutableStateFlow("")
    
    val verbs: StateFlow<List<UkrainianVerbPair>> = _searchQuery
        .flatMapLatest { query ->
            if (query.isEmpty()) {
                repository.getAllUkrainianVerbs()
            } else {
                repository.searchUkrainianVerbs(query)
            }
        }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )
    
    fun searchVerbs(query: String) {
        _searchQuery.value = query
    }
}
