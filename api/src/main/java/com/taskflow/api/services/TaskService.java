package com.taskflow.api.services;

import com.taskflow.api.dto.TaskRequestDTO;
import com.taskflow.api.dto.TaskResponseDTO;
import com.taskflow.api.model.Task;
import com.taskflow.api.repository.TaskRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Optional;

@Service
public class TaskService {

    private final TaskRepository taskRepository;

    public TaskService(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    @Transactional(readOnly = true)
    public List<TaskResponseDTO> getAllTasks(Boolean completed, String title) {
        List<Task> tasks;
        if (completed != null) {
            tasks = taskRepository.findByCompleted(completed);
        } else if (title != null && !title.isBlank()) {   // isBlank(), no blank()
            tasks = taskRepository.findByTitleContainingIgnoreCase(title);
        } else {
            tasks = taskRepository.findAll();
        }
        return tasks.stream()
                .map(TaskResponseDTO::fromEntity)
                .toList();
    }

    @Transactional(readOnly = true)
    public Optional<TaskResponseDTO> getTaskById(Long id) {
        return taskRepository.findById(id)
                .map(TaskResponseDTO::fromEntity);
    }

    @Transactional
    public TaskResponseDTO createTask(TaskRequestDTO requestDTO) {
        // validate(requestDTO);
        Task task = new Task(requestDTO.title(), requestDTO.description());
        Task savedTask = taskRepository.save(task);
        return TaskResponseDTO.fromEntity(savedTask);
    }

    @Transactional
    public Optional<TaskResponseDTO> updateTask(Long id, TaskRequestDTO requestDTO) {
        //validate(requestDTO);
        return taskRepository.findById(id).map(existingTask -> {
            existingTask.setTitle(requestDTO.title());
            existingTask.setDescription(requestDTO.description());
            Task updatedTask = taskRepository.save(existingTask);
            return TaskResponseDTO.fromEntity(updatedTask);
        });
    }

    @Transactional
    public Optional<TaskResponseDTO> markAsCompleted(Long id) {
        return taskRepository.findById(id).map(task -> {
            task.setCompleted(true);
            Task updated = taskRepository.save(task);
            return TaskResponseDTO.fromEntity(updated);
        });
    }

    @Transactional
    public boolean deleteTask(Long id) {
        if (taskRepository.existsById(id)) {
            taskRepository.deleteById(id);
            return true;
        }
        return false;
    }

    // El título es obligatorio y la BD admite máximo 100 caracteres
    /*private void validate(TaskRequestDTO dto) {
        if (dto.title() == null || dto.title().isBlank() || dto.title().length() > 100) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                    "El título es obligatorio y debe tener máximo 100 caracteres");
        }
    }*/
}
