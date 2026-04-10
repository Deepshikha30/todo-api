package com.project.todoapi.serviceimpl;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.project.todoapi.model.Todo;
import com.project.todoapi.repository.TodoRepository;
import com.project.todoapi.service.TodoService;

@Service
public class TodoServiceImpl implements TodoService {

    @Autowired
    private TodoRepository todoRepository;

    @Override
    public Todo createTodo(Todo todo) {
        todo.setCreatedAt(LocalDateTime.now());
        return todoRepository.save(todo);
    }

    @Override
    public List<Todo> getAllTodos() {
        return todoRepository.findAll();
    }

    @Override
    public Todo getTodoById(Long id) {
        return todoRepository.findById(id).orElse(null);
    }

    @Override
    public Todo updateTodo(Long id, Todo todo) {
        Todo existing = todoRepository.findById(id).orElse(null);
        existing.setTitle(todo.getTitle());
        existing.setDescription(todo.getDescription());
        existing.setCompleted(todo.isCompleted());
        return todoRepository.save(existing);
    }

    @Override
    public void deleteTodo(Long id) {
        todoRepository.deleteById(id);
    }
    
    @Override
    public Todo updateTodoStatus(Long id, boolean completed) {
        Todo existing = todoRepository.findById(id).orElse(null);
        existing.setCompleted(completed);
        return todoRepository.save(existing);
    }
}
