package com.todolist.todo_app.controller;

import com.todolist.todo_app.dto.TaskDTO;
import com.todolist.todo_app.entity.StatutTask;
import com.todolist.todo_app.service.TaskService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tasks")
public class TaskRestController {
    
    private final TaskService taskService;
    
    public TaskRestController(TaskService taskService) {
        this.taskService = taskService;
    }
    
    // GET /api/tasks - Récupérer toutes les tâches
    @GetMapping
    public ResponseEntity<List<TaskDTO>> getAllTasks() {
        List<TaskDTO> tasks = taskService.getAllTasks();
        return ResponseEntity.ok(tasks);
    }
    
    // GET /api/tasks/{id} - Récupérer une tâche par ID
    @GetMapping("/{id}")
    public ResponseEntity<TaskDTO> getTaskById(@PathVariable Long id) {
        try {
            TaskDTO task = taskService.getTaskById(id);
            return ResponseEntity.ok(task);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
    
    // POST /api/tasks - Créer une nouvelle tâche
    @PostMapping
    public ResponseEntity<TaskDTO> createTask(@RequestBody TaskDTO taskDTO) {
        TaskDTO createdTask = taskService.creerTask(taskDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdTask);
    }
    
    // PUT /api/tasks/{id} - Mettre à jour une tâche
    @PutMapping("/{id}")
    public ResponseEntity<TaskDTO> updateTask(@PathVariable Long id, @RequestBody TaskDTO taskDTO) {
        try {
            TaskDTO updatedTask = taskService.updateTask(id, taskDTO);
            return ResponseEntity.ok(updatedTask);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
    
    // DELETE /api/tasks/{id} - Supprimer une tâche
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTask(@PathVariable Long id) {
        try {
            taskService.deleteTask(id);
            return ResponseEntity.noContent().build();
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
    
    // PATCH /api/tasks/{id}/complete - Marquer comme terminée
    @PatchMapping("/{id}/complete")
    public ResponseEntity<TaskDTO> markAsCompleted(@PathVariable Long id) {
        try {
            TaskDTO task = taskService.marquerCommeTerminee(id);
            return ResponseEntity.ok(task);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
    
    // GET /api/tasks/statut/{statut} - Filtrer par statut
    @GetMapping("/statut/{statut}")
    public ResponseEntity<List<TaskDTO>> getTasksByStatut(@PathVariable StatutTask statut) {
        List<TaskDTO> tasks = taskService.getTasksByStatut(statut);
        return ResponseEntity.ok(tasks);
    }
}