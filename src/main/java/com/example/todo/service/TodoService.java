package com.example.todo.service;

import com.example.todo.entity.Todo;
import com.example.todo.exception.TodoNotFoundException;
import com.example.todo.repository.TodoRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * Service class for managing Todo entities.
 * Provides business logic for CRUD operations on todos.
 */
@Service
@Transactional(readOnly = true)
public class TodoService {
    
    private final TodoRepository todoRepository;
    
    public TodoService(TodoRepository todoRepository) {
        this.todoRepository = todoRepository;
    }
    
    /**
     * Creates a new todo.
     *
     * @param todo the todo entity to create
     * @return the created todo
     * @throws IllegalArgumentException if todo is null
     */
    @Transactional
    public Todo createTodo(Todo todo) {
        if (todo == null) {
            throw new IllegalArgumentException("Todo cannot be null");
        }
        return todoRepository.save(todo);
    }
    
    /**
     * Retrieves all todos.
     *
     * @return a list of all todos
     */
    public List<Todo> getAllTodos() {
        return todoRepository.findAll();
    }
    
    /**
     * Retrieves a todo by its ID.
     *
     * @param id the todo ID
     * @return the todo with the given ID
     * @throws IllegalArgumentException if id is null
     * @throws TodoNotFoundException if todo is not found
     */
    public Todo getTodoById(Long id) {
        if (id == null) {
            throw new IllegalArgumentException("Todo ID cannot be null");
        }
        return todoRepository.findById(id)
                .orElseThrow(() -> new TodoNotFoundException(id));
    }
    
    /**
     * Updates an existing todo.
     * Only non-null fields from todoDetails will be updated.
     *
     * @param id the ID of the todo to update
     * @param todoDetails the todo details containing the fields to update
     * @return the updated todo
     * @throws IllegalArgumentException if id or todoDetails is null
     * @throws TodoNotFoundException if todo is not found
     */
    @Transactional
    public Todo updateTodo(Long id, Todo todoDetails) {
        if (id == null) {
            throw new IllegalArgumentException("Todo ID cannot be null");
        }
        if (todoDetails == null) {
            throw new IllegalArgumentException("Todo details cannot be null");
        }
        
        Todo todo = todoRepository.findById(id)
                .orElseThrow(() -> new TodoNotFoundException(id));
        
        // Only update non-null fields (partial update support)
        if (todoDetails.getTitle() != null) {
            todo.setTitle(todoDetails.getTitle());
        }
        if (todoDetails.getDescription() != null) {
            todo.setDescription(todoDetails.getDescription());
        }
        // Boolean is primitive, so we check if it's explicitly set via a separate method
        // For now, we'll update it directly since there's no way to distinguish null from false
        todo.setCompleted(todoDetails.isCompleted());
        
        return todoRepository.save(todo);
    }
    
    /**
     * Deletes a todo by its ID.
     *
     * @param id the ID of the todo to delete
     * @throws IllegalArgumentException if id is null
     * @throws TodoNotFoundException if todo is not found
     */
    @Transactional
    public void deleteTodo(Long id) {
        if (id == null) {
            throw new IllegalArgumentException("Todo ID cannot be null");
        }
        if (!todoRepository.existsById(id)) {
            throw new TodoNotFoundException(id);
        }
        todoRepository.deleteById(id);
    }
}

