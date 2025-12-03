package org.example.todoservice.core.service;

import org.example.todoservice.api.dto.ToDoRequestDto;
import org.example.todoservice.api.dto.TodoResponseDto;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TotoService {


    public void createTodo(ToDoRequestDto todo) {

        // TODO repository.save(todo);

    }

    public List<TodoResponseDto> getAllTodos() {

        // TODO return repository.findAll();
        return null;

    }

    public TodoResponseDto getTodoById(Long id) {

        // TODO return repository.findById(id);
        return null;

    }

    public TodoResponseDto updateTodo(Long id, ToDoRequestDto todo) {

        // TODO find entity, check fields and update
        return null;
    }

    public void deleteTodo(Long id) {

        // TODO repository.deleteById(id);

    }
}
