package com.example.myapplication.presentation.budget

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.myapplication.domain.model.BudgetProject
import com.example.myapplication.domain.repository.BudgetProjectRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

data class BudgetState(
    val projects: List<BudgetProject> = emptyList(),
    val isLoading: Boolean = false
)

@HiltViewModel
class BudgetViewModel @Inject constructor(
    private val budgetProjectRepository: BudgetProjectRepository
) : ViewModel() {
    
    private val _state = MutableStateFlow(BudgetState())
    val state: StateFlow<BudgetState> = _state.asStateFlow()
    
    init {
        loadProjects()
    }
    
    private fun loadProjects() {
        viewModelScope.launch {
            budgetProjectRepository.observeProjects().collect { projects ->
                _state.value = _state.value.copy(projects = projects)
            }
        }
    }
    
    fun createProject(name: String, area: Double, budget: Double) {
        viewModelScope.launch {
            val project = BudgetProject(
                name = name,
                houseArea = area,
                totalBudget = budget
            )
            budgetProjectRepository.createProject(project)
        }
    }
}
