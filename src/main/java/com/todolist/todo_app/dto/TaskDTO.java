package com.todolist.todo_app.dto;

import com.todolist.todo_app.entity.StatutTask;

public class TaskDTO {
    
    private Long id;
    private String titre;
    private String description;
    private StatutTask statut;
    
    // Constructeur par défaut
    public TaskDTO() {
    }
    
    // Constructeur avec paramètres
    public TaskDTO(Long id, String titre, String description, StatutTask statut) {
        this.id = id;
        this.titre = titre;
        this.description = description;
        this.statut = statut;
    }
    
    // Getters et Setters
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public String getTitre() {
        return titre;
    }
    
    public void setTitre(String titre) {
        this.titre = titre;
    }
    
    public String getDescription() {
        return description;
    }
    
    public void setDescription(String description) {
        this.description = description;
    }
    
    public StatutTask getStatut() {
        return statut;
    }
    
    public void setStatut(StatutTask statut) {
        this.statut = statut;
    }
}