package org.example.todoservice.core.service;

import lombok.RequiredArgsConstructor;
import org.example.todoservice.api.dto.ToDoRequestDto;
import org.example.todoservice.api.dto.TodoResponseDto;
import org.example.todoservice.core.mapper.ToDoMapper;
import org.example.todoservice.core.model.ToDoModel;
import org.example.todoservice.core.repo.ToDoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ToDoService {

    private final ToDoMapper todoMapper;
    private final ToDoRepository todoRepository;

    public ToDoModel createTodo(ToDoRequestDto todo) {

        return todoRepository.save(todoMapper.toModel(todo));

    }

    public List<TodoResponseDto> getAllTodos() {

        return todoRepository.findAll().stream()
                .map(todoMapper::toDto)
                .toList();
    }

    public TodoResponseDto getTodoById(Long id) {

        return todoRepository.findById(id)
                .map(todoMapper::toDto)
                .orElseThrow(() -> new RuntimeException("Todo not found"));

    }

    public TodoResponseDto updateTodo(Long id, ToDoRequestDto todo) {

        return todoRepository.findById(id).map(todoModel -> {

                    if (todoModel.getTitle() != null) todoModel.setTitle(todo.title());
                    todoModel.setCompleted(todo.completed());
                    return todoRepository.save(todoModel);

                }).map(todoMapper::toDto)
                .orElseThrow(() -> new RuntimeException("Todo not found"));
    }


    public void deleteTodo(Long id) {

        todoRepository.deleteById(id);

    }
}
