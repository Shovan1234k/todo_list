package com.example.todo.controller;

import com.example.todo.model.Todo;
import com.example.todo.service.TodoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/todos")
public class TodoController {

    @Autowired
    private TodoService service;

    @GetMapping
    public List<Todo> getAllTodos() {
        return service.getAllTodos();
    }

    @GetMapping("/{id}")
    public Todo getTodo(@PathVariable int id) {
        return service.getTodoById(id);
    }

    @PostMapping
    public String addTodo(@RequestBody Todo todo) {
        service.addTodo(todo);
        return "Todo added successfully";
    }

    @PutMapping("/{id}")
    public String updateTodo(@PathVariable int id, @RequestBody Todo todo) {
        return service.updateTodo(id, todo);
    }

    @DeleteMapping("/{id}")
    public String deleteTodo(@PathVariable int id) {
        return service.deleteTodo(id);
    }
}
