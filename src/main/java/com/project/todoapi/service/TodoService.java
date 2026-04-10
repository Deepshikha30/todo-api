package com.project.todoapi.service;

import java.util.List;
import com.project.todoapi.model.Todo;

public interface TodoService {

    Todo createTodo(Todo todo);
    List<Todo> getAllTodos();
    Todo getTodoById(Long id);
    Todo updateTodo(Long id, Todo todo);
    void deleteTodo(Long id);
    Todo updateTodoStatus(Long id, boolean completed);
}
