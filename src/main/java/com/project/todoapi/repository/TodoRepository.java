package com.project.todoapi.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.project.todoapi.model.Todo;

public interface TodoRepository extends JpaRepository<Todo, Long> {

}
