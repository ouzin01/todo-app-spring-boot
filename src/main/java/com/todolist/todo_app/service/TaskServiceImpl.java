package com.todolist.todo_app.service;

import com.todolist.todo_app.dto.TaskDTO;
import com.todolist.todo_app.entity.StatutTask;
import com.todolist.todo_app.entity.Task;
import com.todolist.todo_app.repository.TaskRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class TaskServiceImpl implements TaskService {
    
    private final TaskRepository taskRepository;
    
    // Injection de dépendance par constructeur (principe SOLID)
    public TaskServiceImpl(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }
    
    @Override
    public TaskDTO creerTask(TaskDTO taskDTO) {
        Task task = convertirDTOversEntity(taskDTO);
        Task savedTask = taskRepository.save(task);
        return convertirEntityVersDTO(savedTask);
    }
    
    @Override
    public List<TaskDTO> getAllTasks() {
        return taskRepository.findAll()
                .stream()
                .map(this::convertirEntityVersDTO)
                .collect(Collectors.toList());
    }
    
    @Override
    public TaskDTO getTaskById(Long id) {
        Task task = taskRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Tâche non trouvée avec l'id : " + id));
        return convertirEntityVersDTO(task);
    }
    
    @Override
    public TaskDTO updateTask(Long id, TaskDTO taskDTO) {
        Task task = taskRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Tâche non trouvée avec l'id : " + id));
        
        task.setTitre(taskDTO.getTitre());
        task.setDescription(taskDTO.getDescription());
        task.setStatut(taskDTO.getStatut());
        
        Task updatedTask = taskRepository.save(task);
        return convertirEntityVersDTO(updatedTask);
    }
    
    @Override
    public void deleteTask(Long id) {
        if (!taskRepository.existsById(id)) {
            throw new RuntimeException("Tâche non trouvée avec l'id : " + id);
        }
        taskRepository.deleteById(id);
    }
    
    @Override
    public TaskDTO marquerCommeTerminee(Long id) {
        Task task = taskRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Tâche non trouvée avec l'id : " + id));
        
        task.setStatut(StatutTask.TERMINE);
        Task updatedTask = taskRepository.save(task);
        return convertirEntityVersDTO(updatedTask);
    }
    
    @Override
    public List<TaskDTO> getTasksByStatut(StatutTask statut) {
        return taskRepository.findByStatut(statut)
                .stream()
                .map(this::convertirEntityVersDTO)
                .collect(Collectors.toList());
    }
    
    // Méthodes de conversion (respecte le principe de Single Responsibility)
    private TaskDTO convertirEntityVersDTO(Task task) {
        return new TaskDTO(
                task.getId(),
                task.getTitre(),
                task.getDescription(),
                task.getStatut()
        );
    }
    
    private Task convertirDTOversEntity(TaskDTO taskDTO) {
        Task task = new Task();
        task.setTitre(taskDTO.getTitre());
        task.setDescription(taskDTO.getDescription());
        if (taskDTO.getStatut() != null) {
            task.setStatut(taskDTO.getStatut());
        }
        return task;
    }
}