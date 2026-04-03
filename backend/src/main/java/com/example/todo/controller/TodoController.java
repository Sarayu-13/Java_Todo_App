package com.example.todo.controller;

import com.example.todo.model.Todo;
import com.example.todo.service.TodoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/todos")
public class TodoController {

    // legacy: field injection with @Autowired, should use constructor injection
    @Autowired
    private TodoService todoService;

    @GetMapping
    public List getAll() {  // legacy: raw List return type, should be List<Todo>
        return todoService.findAll();
    }

    @PostMapping
    public ResponseEntity create(@RequestBody Todo todo) {  // legacy: raw ResponseEntity
        Todo saved = todoService.create(todo);
        return new ResponseEntity(saved, HttpStatus.CREATED);  // legacy: new ResponseEntity() instead of ResponseEntity.status().body()
    }

    @PutMapping("/{id}")
    public ResponseEntity update(@PathVariable Long id, @RequestBody Todo todo) {  // legacy: raw ResponseEntity
        Optional result = todoService.update(id, todo);  // legacy: raw Optional
        // legacy: verbose if-else instead of Optional.map().orElse()
        if (result.isPresent()) {
            return new ResponseEntity(result.get(), HttpStatus.OK);
        } else {
            return new ResponseEntity(HttpStatus.NOT_FOUND);
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity delete(@PathVariable Long id) {  // legacy: raw ResponseEntity
        boolean deleted = todoService.delete(id);
        // legacy: verbose if-else
        if (deleted == true) {
            return new ResponseEntity(HttpStatus.NO_CONTENT);
        } else {
            return new ResponseEntity(HttpStatus.NOT_FOUND);
        }
    }
}
