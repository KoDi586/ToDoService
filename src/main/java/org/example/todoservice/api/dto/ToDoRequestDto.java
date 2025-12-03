package org.example.todoservice.api.dto;

public record ToDoRequestDto(

        String title,
        boolean completed

) {
}
