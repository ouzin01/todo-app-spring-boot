package com.todolist.todo_app.controller;

import com.todolist.todo_app.dto.TaskDTO;
import com.todolist.todo_app.entity.StatutTask;
import com.todolist.todo_app.service.TaskService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/")
public class TaskController {
    
    private final TaskService taskService;
    
    // Injection de dépendance
    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }
    
    // Afficher la page d'accueil avec les tâches en cours uniquement
    @GetMapping
    public String home(Model model) {
        List<TaskDTO> tasksEnCours = taskService.getTasksByStatut(StatutTask.EN_COURS);
        model.addAttribute("tasks", tasksEnCours);
        model.addAttribute("newTask", new TaskDTO());
        return "index";
    }
    
    // Afficher l'historique des tâches terminées
    @GetMapping("/historique")
    public String historique(Model model) {
        List<TaskDTO> tasksTerminees = taskService.getTasksByStatut(StatutTask.TERMINE);
        model.addAttribute("tasks", tasksTerminees);
        return "historique";
    }
    
    // Ajouter une nouvelle tâche
    @PostMapping("/add")
    public String ajouterTask(@ModelAttribute TaskDTO taskDTO) {
        taskService.creerTask(taskDTO);
        return "redirect:/";
    }
    
    // Afficher le formulaire de modification
    @GetMapping("/edit/{id}")
    public String afficherFormulaireModification(@PathVariable Long id, Model model) {
        TaskDTO task = taskService.getTaskById(id);
        model.addAttribute("task", task);
        model.addAttribute("statuts", StatutTask.values());
        return "edit";
    }
    
    // Mettre à jour une tâche
    @PostMapping("/update/{id}")
    public String mettreAJourTask(@PathVariable Long id, @ModelAttribute TaskDTO taskDTO) {
        taskService.updateTask(id, taskDTO);
        // Rediriger vers l'historique si la tâche est terminée, sinon vers l'accueil
        if (taskDTO.getStatut() == StatutTask.TERMINE) {
            return "redirect:/historique";
        }
        return "redirect:/";
    }
    
    // Supprimer une tâche
    @GetMapping("/delete/{id}")
    public String supprimerTask(@PathVariable Long id) {
        taskService.deleteTask(id);
        return "redirect:/";
    }
    
    // Supprimer une tâche depuis l'historique
    @GetMapping("/delete/historique/{id}")
    public String supprimerTaskHistorique(@PathVariable Long id) {
        taskService.deleteTask(id);
        return "redirect:/historique";
    }
    
    // Marquer une tâche comme terminée
    @GetMapping("/complete/{id}")
    public String marquerCommeTerminee(@PathVariable Long id) {
        taskService.marquerCommeTerminee(id);
        return "redirect:/";
    }
}