package com.todolist.todo_app.entity;

public enum StatutTask {
    EN_COURS("En cours"),
    TERMINE("Terminé");
    
    private String libelle;
    
    StatutTask(String libelle) {
        this.libelle = libelle;
    }
    
    public String getLibelle() {
        return libelle;
    }
}