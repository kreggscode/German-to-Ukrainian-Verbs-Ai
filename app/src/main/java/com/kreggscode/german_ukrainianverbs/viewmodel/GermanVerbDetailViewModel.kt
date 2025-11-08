package com.kreggscode.german_ukrainianverbs.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.kreggscode.german_ukrainianverbs.data.model.GermanVerb
import com.kreggscode.german_ukrainianverbs.data.remote.PollinationsAIService
import com.kreggscode.german_ukrainianverbs.data.repository.VerbRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class GermanVerbDetailViewModel @Inject constructor(
    private val repository: VerbRepository,
    private val aiService: PollinationsAIService
) : ViewModel() {
    
    private val _verb = MutableStateFlow<GermanVerb?>(null)
    val verb: StateFlow<GermanVerb?> = _verb
    
    private val _aiExplanation = MutableStateFlow("")
    val aiExplanation: StateFlow<String> = _aiExplanation
    
    private val _isLoadingAI = MutableStateFlow(false)
    val isLoadingAI: StateFlow<Boolean> = _isLoadingAI
    
    fun loadVerb(verbId: Int) {
        viewModelScope.launch {
            _verb.value = repository.getGermanVerbById(verbId)
        }
    }
    
    fun explainWithAI() {
        val currentVerb = _verb.value ?: return
        _isLoadingAI.value = true
        
        viewModelScope.launch {
            val result = aiService.explainGermanVerb(
                infinitive = currentVerb.infinitive,
                type = currentVerb.type.name,
                prefix = currentVerb.prefix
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
