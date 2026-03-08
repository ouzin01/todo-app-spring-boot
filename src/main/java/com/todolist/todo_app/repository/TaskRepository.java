package com.todolist.todo_app.repository;

import com.todolist.todo_app.entity.Task;
import com.todolist.todo_app.entity.StatutTask;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TaskRepository extends JpaRepository<Task, Long> {
    
    // Méthode pour trouver les tâches par statut
    List<Task> findByStatut(StatutTask statut);
    
    // Méthode pour trouver les tâches par titre (recherche)
    List<Task> findByTitreContainingIgnoreCase(String titre);
}