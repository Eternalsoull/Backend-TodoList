package com.myproject.todoList.controller;

import com.myproject.todoList.model.TodoList;
import com.myproject.todoList.service.TodoListService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/todos")
public class TodoListController {

    @Autowired
    private TodoListService todoService;

    @GetMapping
    public List<TodoList> getAllTodos() {
        return todoService.getAllTodos();
    }

    @PostMapping
    public TodoList addTodo(@RequestParam String task) {
        return todoService.addTodo(task);
    }

    @PutMapping("/{id}/toggle")
    public TodoList toggleTodoCompletion(@PathVariable Long id) {
        return todoService.toggleTodoCompletion(id);
    }

    @GetMapping("/test")
    public String testServer() {
        return "Hola Mundo";
    }
}