package com.example.todo.service;

import com.example.todo.model.Todo;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class TodoService {

    private List<Todo> todoList = new ArrayList<>();

    public List<Todo> getAllTodos() {
        return todoList;
    }

    public Todo getTodoById(int id) {
        return todoList.stream()
                .filter(todo -> todo.getId() == id)
                .findFirst()
                .orElse(null);
    }

    public void addTodo(Todo todo) {
        todoList.add(todo);
    }

    public String updateTodo(int id, Todo updatedTodo) {
        for (Todo todo : todoList) {
            if (todo.getId() == id) {
                todo.setTitle(updatedTodo.getTitle());
                todo.setDescription(updatedTodo.getDescription());
                todo.setStatus(updatedTodo.getStatus());
                return "Updated successfully";
            }
        }
        return "Todo not found";
    }

    public String deleteTodo(int id) {
        boolean removed = todoList.removeIf(todo -> todo.getId() == id);
        return removed ? "Deleted successfully" : "Todo not found";
    }
}
