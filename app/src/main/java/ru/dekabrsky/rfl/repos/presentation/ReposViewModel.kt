package ru.dekabrsky.rfl.repos.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import ru.dekabrsky.rfl.repos.domain.MockReposRepository
import ru.dekabrsky.rfl.repos.domain.Repo
import ru.dekabrsky.rfl.repos.domain.ReposRepository

class ReposViewModel(
    private val repository: ReposRepository = MockReposRepository()
) : ViewModel() {

    private val _repos: MutableStateFlow<List<Repo>> = MutableStateFlow(emptyList())
    val repos: StateFlow<List<Repo>> = _repos.asStateFlow()

    private val _selected: MutableStateFlow<Repo?> = MutableStateFlow(null)
    val selected: StateFlow<Repo?> = _selected.asStateFlow()

    init {
        // In real app this would be a suspend call
        viewModelScope.launch {
            _repos.value = repository.getRepos()
        }
    }

    fun select(id: Long) {
        _selected.value = repository.getRepoById(id)
    }
}

