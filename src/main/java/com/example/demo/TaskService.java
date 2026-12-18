package com.example.demo;
import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;
import java.util.List;
import java.util.Optional;
@Service
public class TaskService{

    @Autowired
    private TaskRepository taskRepository; 
    
    public List<Task> getTasks(){
        return taskRepository.findAll();
    }
    public Task addTask(Task task) {
        return taskRepository.save(task); 

    }

    public Optional<Task> editTask(String id, Task task) {
        Optional<Task> foundTask = taskRepository.findById(id);
        
        if (foundTask.isPresent()){
            Task actualTask = foundTask.get();
            actualTask.setTitle(task.getTitle());
            actualTask.setDone(task.isDone());
            Task updated = taskRepository.save(actualTask);
            return Optional.of(updated);

        }
        return foundTask;
        
    }
    
    public Optional<Task> deleteTask(String id) {
        Optional<Task> foundTask = taskRepository.findById(id);
        if (foundTask.isPresent()){
            taskRepository.deleteById(id);
        }
        return foundTask;
    }
    
}