package org.example.backend.services;

import lombok.RequiredArgsConstructor;
import org.example.backend.dtos.CreateTaskDto;
import org.example.backend.dtos.TaskDto;
import org.example.backend.entities.Task;
import org.example.backend.entities.User;
import org.example.backend.mappers.TaskMapper;
import org.example.backend.repositories.TaskRepository;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class TaskService {
    
    private final TaskRepository taskRepository;
    private final UserService userService;
    private final TaskMapper taskMapper;
    
    public List<TaskDto> getAllTasks() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        User currentUser = userService.findByUsername(authentication.getName());
        
        List<Task> tasks;
        if (currentUser.getRole().name().equals("ADMIN")) {
            tasks = taskRepository.findByUserIdOrAllIfAdmin(currentUser.getId(), true);
        } else {
            tasks = taskRepository.findByUserId(currentUser.getId());
        }
        
        return tasks.stream()
                .map(taskMapper::taskToTaskDto)
                .collect(Collectors.toList());
    }
    
    public TaskDto getTaskById(Long id) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        User currentUser = userService.findByUsername(authentication.getName());
        
        Task task = taskRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Task not found"));
        
        // Check if user can access this task
        if (!currentUser.getRole().name().equals("ADMIN") && !task.getUser().getId().equals(currentUser.getId())) {
            throw new RuntimeException("Access denied");
        }
        
        return taskMapper.taskToTaskDto(task);
    }
    
    public TaskDto createTask(CreateTaskDto createTaskDto) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        User currentUser = userService.findByUsername(authentication.getName());
        
        Task task = taskMapper.createTaskDtoToTask(createTaskDto);
        task.setUser(currentUser);
        
        Task savedTask = taskRepository.save(task);
        return taskMapper.taskToTaskDto(savedTask);
    }
    
    public TaskDto updateTask(Long id, CreateTaskDto updateTaskDto) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        User currentUser = userService.findByUsername(authentication.getName());
        
        Task task = taskRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Task not found"));
        
        // Check if user can update this task
        if (!currentUser.getRole().name().equals("ADMIN") && !task.getUser().getId().equals(currentUser.getId())) {
            throw new RuntimeException("Access denied");
        }
        
        taskMapper.updateTaskFromDto(updateTaskDto, task);
        
        Task updatedTask = taskRepository.save(task);
        return taskMapper.taskToTaskDto(updatedTask);
    }
    
    public void deleteTask(Long id) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        User currentUser = userService.findByUsername(authentication.getName());
        
        Task task = taskRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Task not found"));
        
        // Check if user can delete this task
        if (!currentUser.getRole().name().equals("ADMIN") && !task.getUser().getId().equals(currentUser.getId())) {
            throw new RuntimeException("Access denied");
        }
        
        taskRepository.delete(task);
    }
}
