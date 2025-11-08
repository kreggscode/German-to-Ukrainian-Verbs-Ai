package com.kreggscode.german_ukrainianverbs.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.kreggscode.german_ukrainianverbs.data.repository.VerbRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val repository: VerbRepository
) : ViewModel() {
    
    init {
        initializeData()
    }
    
    private fun initializeData() {
        viewModelScope.launch {
            repository.initializeSampleData()
        }
    }
}
