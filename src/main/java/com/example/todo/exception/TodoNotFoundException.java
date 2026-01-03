package com.example.todo.exception;

/**
 * Exception thrown when a Todo entity is not found.
 */
public class TodoNotFoundException extends RuntimeException {
    
    public TodoNotFoundException(String message) {
        super(message);
    }
    
    public TodoNotFoundException(Long id) {
        super("Todo not found with id: " + id);
    }
}

