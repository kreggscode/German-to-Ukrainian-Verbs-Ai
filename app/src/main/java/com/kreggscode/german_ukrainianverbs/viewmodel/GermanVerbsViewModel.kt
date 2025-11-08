package com.kreggscode.german_ukrainianverbs.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.kreggscode.german_ukrainianverbs.data.model.GermanVerb
import com.kreggscode.german_ukrainianverbs.data.repository.VerbRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class GermanVerbsViewModel @Inject constructor(
    private val repository: VerbRepository
) : ViewModel() {
    
    private val _searchQuery = MutableStateFlow("")
    
    val verbs: StateFlow<List<GermanVerb>> = _searchQuery
        .flatMapLatest { query ->
            if (query.isEmpty()) {
                repository.getAllGermanVerbs()
            } else {
                repository.searchGermanVerbs(query)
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
