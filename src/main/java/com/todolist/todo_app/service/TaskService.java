package com.todolist.todo_app.service;

import com.todolist.todo_app.dto.TaskDTO;
import com.todolist.todo_app.entity.StatutTask;

import java.util.List;

public interface TaskService {
    
    // Créer une nouvelle tâche
    TaskDTO creerTask(TaskDTO taskDTO);
    
    // Récupérer toutes les tâches
    List<TaskDTO> getAllTasks();
    
    // Récupérer une tâche par ID
    TaskDTO getTaskById(Long id);
    
    // Mettre à jour une tâche
    TaskDTO updateTask(Long id, TaskDTO taskDTO);
    
    // Supprimer une tâche
    void deleteTask(Long id);
    
    // Marquer une tâche comme terminée
    TaskDTO marquerCommeTerminee(Long id);
    
    // Récupérer les tâches par statut
    List<TaskDTO> getTasksByStatut(StatutTask statut);
}