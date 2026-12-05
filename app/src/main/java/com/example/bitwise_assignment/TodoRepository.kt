package com.example.bitwise_assignment

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.withContext

class TodoRepository(private val todoDao: TodoDao) {
    val allTodos: Flow<List<TodoEntity>> = todoDao.getAllTodos()

    suspend fun insert(todo: TodoEntity) = withContext(Dispatchers.IO) {
        todoDao.insertTodo(todo)
    }

    suspend fun update(todo: TodoEntity) = withContext(Dispatchers.IO) {
        todoDao.updateTodo(todo)
    }

    suspend fun delete(todo: TodoEntity) = withContext(Dispatchers.IO) {
        todoDao.deleteTodo(todo)
    }

    suspend fun deleteCompleted() = withContext(Dispatchers.IO) {
        todoDao.deleteCompletedTodos()
    }
}
