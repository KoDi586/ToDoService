package org.example.todoservice.api.controller;

import lombok.RequiredArgsConstructor;
import org.example.todoservice.api.dto.ToDoRequestDto;
import org.example.todoservice.api.dto.TodoResponseDto;
import org.example.todoservice.core.model.ToDoModel;
import org.example.todoservice.core.service.ToDoService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class ToDoController {

    private final ToDoService todoService;

    @PostMapping
    public ResponseEntity<ToDoModel> createTodo(@RequestBody ToDoRequestDto todo) {

        return ResponseEntity.ok(
                todoService.createTodo(todo)
        );

    }

    @GetMapping("/all")
    public ResponseEntity<List<TodoResponseDto>> getAllTodos() {
        return ResponseEntity.ok(
                todoService.getAllTodos()
        );
    }

    @GetMapping("byId/{id}")
    public ResponseEntity<TodoResponseDto> getTodoById(@PathVariable Long id) {
        return ResponseEntity.ok(
                todoService.getTodoById(id)
        );
    }

    @PutMapping("/{id}")
    public ResponseEntity<TodoResponseDto> updateTodo(@PathVariable Long id, @RequestBody ToDoRequestDto todo) {
        return ResponseEntity.ok(
                todoService.updateTodo(id, todo)
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTodo(@PathVariable Long id) {
        todoService.deleteTodo(id);
        return ResponseEntity.noContent().build();
    }

}
