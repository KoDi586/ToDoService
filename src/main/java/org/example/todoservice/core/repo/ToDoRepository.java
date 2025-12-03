package org.example.todoservice.core.repo;

import org.example.todoservice.core.model.ToDoModel;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ToDoRepository extends JpaRepository<ToDoModel, Long>{
}
