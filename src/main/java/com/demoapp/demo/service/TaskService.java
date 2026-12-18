package com.demoapp.demo.service;

import com.demoapp.demo.model.Task;
import com.demoapp.demo.repository.TaskRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TaskService {

    private final TaskRepository taskRepository;

    // Constructor Injection: Spring hands us the working repository automatically
    public TaskService(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    // 1. READ all tasks
    public List<Task> getAllTasks() {
        return taskRepository.findAll();
    }

    // 2. CREATE a new task
    public Task createTask(Task task) {
        return taskRepository.save(task);
    }

    // 3. UPDATE an existing task
    public Task updateTask(Long id, Task updatedTask) {
        Task existingTask = taskRepository.findById(id).orElseThrow();
        existingTask.setTitle(updatedTask.getTitle());
        existingTask.setCompleted(updatedTask.isCompleted());
        return taskRepository.save(existingTask);
    }

    // 4. DELETE a task
    public void deleteTask(Long id) {
        taskRepository.deleteById(id);
    }
}