package org.example.todoservice;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@OpenAPIDefinition
public class ToDoServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(ToDoServiceApplication.class, args);
    }

}
