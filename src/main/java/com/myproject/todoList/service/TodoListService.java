package com.myproject.todoList.service;

import com.myproject.todoList.model.TodoList;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class TodoListService {
    private final List<TodoList> todos = new ArrayList<>();
    private final AtomicLong counter = new AtomicLong();

    public List<TodoList> getAllTodos() {
        return todos;
    }

    public TodoList addTodo(String task) {
        TodoList todo = new TodoList(counter.incrementAndGet(), task, false);
        todos.add(todo);
        return todo;
    }

    public TodoList toggleTodoCompletion(Long id) {
        TodoList todo = todos.stream()
                .filter(t -> t.getId().equals(id))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Todo not found"));
        todo.setCompleted(!todo.isCompleted());
        return todo;
    }
}
