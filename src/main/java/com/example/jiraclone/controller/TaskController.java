package com.example.jiraclone.controller;

import com.example.jiraclone.Task;
import com.example.jiraclone.User;
import com.example.jiraclone.repository.TaskRepository;
import com.example.jiraclone.repository.UserRepository;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/tasks")
public class TaskController {

    private final TaskRepository taskRepository;
    private final UserRepository userRepository;

    // Подключаем сразу два репозитория через конструктор (Dependency Injection)
    public TaskController(TaskRepository taskRepository, UserRepository userRepository) {
        this.taskRepository = taskRepository;
        this.userRepository = userRepository;
    }

    // 1. Получить все задачи
    @GetMapping
    public List<Task> getAllTasks() {
        return taskRepository.findAll();
    }

    // 2. Создать новую задачу и сразу привязать к пользователю (если передан userId)
    @PostMapping
    public Task createTask(@RequestBody Task task, @RequestParam(required = false) Long userId) {
        task.setCreatedAt(LocalDateTime.now());
        if (userId != null) {
            User user = userRepository.findById(userId)
                    .orElseThrow(() -> new RuntimeException("Пользователь с id " + userId + " не найден"));
            task.setAssignee(user); // Назначаем исполнителя
        }
        return taskRepository.save(task);
    }

    // 3. Получить задачу по ID
    @GetMapping("/{id}")
    public Task getTaskById(@PathVariable Long id) {
        return taskRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Задача с id " + id + " не найдена"));
    }

    // 4. Обновить статус задачи
    @PatchMapping("/{id}/status")
    public Task updateTaskStatus(@PathVariable Long id, @RequestParam com.example.jiraclone.TaskStatus newStatus) {
        Task task = taskRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Задача с id " + id + " не найдена"));
        
        task.setStatus(newStatus);
        return taskRepository.save(task);
    }

    // 5. Удалить задачу
    @DeleteMapping("/{id}")
    public String deleteTask(@PathVariable Long id) {
        if (!taskRepository.existsById(id)) {
            throw new RuntimeException("Задача с id " + id + " не найдена");
        }
        taskRepository.deleteById(id);
        return "Задача с id " + id + " успешно удалена";
    }
}
