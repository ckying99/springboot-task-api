package com.example.demo;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
 
import org.springframework.beans.factory.annotation.Autowired;
import java.util.Optional;
@RestController
public class TaskController {

    @Autowired
    private TaskService taskService;

    @GetMapping("/tasks")
    public List<Task> getTasks(){
        return taskService.getTasks();
    }
    
    @PostMapping("/tasks")
    public Task addTask(@RequestBody Task task) {
        return taskService.addTask(task); 
    
    }

    @PutMapping("/tasks/{id}")
    public ResponseEntity<Task> editTask(@PathVariable("id") String id,@RequestBody Task task) {
        Optional<Task> foundTask = taskService.editTask(id,task);
        
        if (foundTask.isPresent()){
            return ResponseEntity.ok(foundTask.get());
        }
        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("/tasks/{id}")
    public ResponseEntity<String> deleteTask(@PathVariable("id") String id){
        Optional<Task> deletedTask = taskService.deleteTask(id);
        if (deletedTask.isPresent()){
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
    
}