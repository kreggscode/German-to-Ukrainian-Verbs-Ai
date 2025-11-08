package com.kreggscode.german_ukrainianverbs.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.kreggscode.german_ukrainianverbs.data.model.UkrainianVerbPair
import com.kreggscode.german_ukrainianverbs.data.remote.PollinationsAIService
import com.kreggscode.german_ukrainianverbs.data.repository.VerbRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class UkrainianVerbDetailViewModel @Inject constructor(
    private val repository: VerbRepository,
    private val aiService: PollinationsAIService
) : ViewModel() {
    
    private val _verbPair = MutableStateFlow<UkrainianVerbPair?>(null)
    val verbPair: StateFlow<UkrainianVerbPair?> = _verbPair
    
    private val _aiExplanation = MutableStateFlow("")
    val aiExplanation: StateFlow<String> = _aiExplanation
    
    private val _isLoadingAI = MutableStateFlow(false)
    val isLoadingAI: StateFlow<Boolean> = _isLoadingAI
    
    fun loadVerbPair(verbId: Int) {
        viewModelScope.launch {
            _verbPair.value = repository.getUkrainianVerbById(verbId)
        }
    }
    
    fun explainWithAI() {
        val currentVerbPair = _verbPair.value ?: return
        _isLoadingAI.value = true
        
        viewModelScope.launch {
            val result = aiService.explainUkrainianVerbPair(
                imperfective = currentVerbPair.imperfectiveCyrillic,
                perfective = currentVerbPair.perfectiveCyrillic,
                prefix = currentVerbPair.prefix
            )
            
            result.onSuccess { explanation ->
                _aiExplanation.value = explanation
            }.onFailure {
                _aiExplanation.value = "Unable to load AI explanation. Please check your internet connection."
            }
            
            _isLoadingAI.value = false
        }
    }
}
