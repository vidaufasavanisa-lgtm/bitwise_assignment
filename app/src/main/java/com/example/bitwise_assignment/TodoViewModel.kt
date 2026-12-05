package com.example.bitwise_assignment

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

enum class TodoFilter {
    ALL, ACTIVE, COMPLETED
}

class TodoViewModel(application: Application) : AndroidViewModel(application) {

    private val repository: TodoRepository
    val allTodos: StateFlow<List<TodoEntity>>

    private val _filterState = MutableStateFlow(TodoFilter.ALL)
    val filterState: StateFlow<TodoFilter> = _filterState.asStateFlow()

    val filteredTodos: StateFlow<List<TodoEntity>>

    init {
        val database = TodoDatabase.getDatabase(application)
        repository = TodoRepository(database.todoDao())

        allTodos = repository.allTodos.stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

        filteredTodos = combine(allTodos, _filterState) { todos, filter ->
            when (filter) {
                TodoFilter.ALL -> todos
                TodoFilter.ACTIVE -> todos.filter { !it.isCompleted }
                TodoFilter.COMPLETED -> todos.filter { it.isCompleted }
            }
        }.stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )
    }

    fun setFilter(filter: TodoFilter) {
        _filterState.value = filter
    }

    fun validateTitle(title: String): String? {
        val trimmed = title.trim()
        val wordCount = trimmed.split(Regex("\\s+")).count { it.isNotBlank() }
        return when {
            trimmed.length < 6 -> "Judul minimal harus 6 karakter"
            wordCount < 2 -> "Judul task minimal harus 2 kata"
            trimmed.length > 32 -> "Judul maksimal 32 karakter"
            else -> null
        }
    }

    fun addTodo(
        title: String,
        detail: String,
        date: String = "Today",
        time: String = "10.00",
        onSuccess: () -> Unit,
        onError: (String) -> Unit
    ) {
        val error = validateTitle(title)
        if (error != null) {
            onError(error)
            return
        }
        viewModelScope.launch {
            repository.insert(
                TodoEntity(
                    title = title.trim(),
                    detail = detail.trim(),
                    isCompleted = false,
                    date = date.ifBlank { "Today" },
                    time = time.ifBlank { "10.00" }
                )
            )
            onSuccess()
        }
    }

    fun updateTodo(
        todo: TodoEntity,
        newTitle: String,
        newDetail: String,
        newDate: String = todo.date,
        newTime: String = todo.time,
        onSuccess: () -> Unit,
        onError: (String) -> Unit
    ) {
        val error = validateTitle(newTitle)
        if (error != null) {
            onError(error)
            return
        }
        viewModelScope.launch {
            repository.update(
                todo.copy(
                    title = newTitle.trim(),
                    detail = newDetail.trim(),
                    date = newDate,
                    time = newTime
                )
            )
            onSuccess()
        }
    }

    fun toggleTodoCompleted(todo: TodoEntity) {
        viewModelScope.launch {
            repository.update(todo.copy(isCompleted = !todo.isCompleted))
        }
    }

    fun deleteTodo(todo: TodoEntity) {
        viewModelScope.launch {
            repository.delete(todo)
        }
    }

    fun deleteCompletedTodos() {
        viewModelScope.launch {
            repository.deleteCompleted()
        }
    }

    class Factory(private val application: Application) : ViewModelProvider.Factory {
        @Suppress("UNCHECKED_CAST")
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            if (modelClass.isAssignableFrom(TodoViewModel::class.java)) {
                return TodoViewModel(application) as T
            }
            throw IllegalArgumentException("Unknown ViewModel class")
        }
    }
}
