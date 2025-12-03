package org.example.todoservice.api.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class TodoResponseDto {

    private Long id;
    private String title;
    private boolean completed;
    private LocalDateTime createdAt;

}
