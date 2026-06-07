package com.example.jiraclone.controller;

import com.example.jiraclone.Task;
import com.example.jiraclone.repository.TaskRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import java.util.List;

@Controller // Важно: обычный Controller, а не RestController
public class TaskWebController {

    private final TaskRepository taskRepository;

    public TaskWebController(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    // Этот метод откроет страницу по адресу http://localhost:8080/tasks-ui
    @GetMapping("/tasks-ui")
    public String showTasksPage(Model model) {
        List<Task> tasks = taskRepository.findAll();
        
        // Передаем список задач внутрь HTML-шаблона под именем "tasksList"
        model.addAttribute("tasksList", tasks);
        
        // Возвращаем имя HTML-файла без расширения (из папки templates)
        return "tasks";
    }
    // Метод перехватит данные из формы, сохранит в базу и обновит страницу
    @org.springframework.web.bind.annotation.PostMapping("/tasks-ui/new")
    public String addNewTaskFromForm(@org.springframework.web.bind.annotation.ModelAttribute Task task) {
        task.setCreatedAt(java.time.LocalDateTime.now());
        taskRepository.save(task);
        
        // Перенаправляем пользователя обратно на страницу со списком
        return "redirect:/tasks-ui";
    }

}
