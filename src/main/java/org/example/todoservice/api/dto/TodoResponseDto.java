package org.example.todoservice.api.dto;

import java.time.LocalDateTime;

public class TodoResponseDto {

    private Long id;
    private String title;
    private boolean completed;
    private LocalDateTime createdAt;

}
