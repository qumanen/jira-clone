package com.example.jiraclone.repository;

import com.example.jiraclone.Task;
import com.example.jiraclone.TaskStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface TaskRepository extends JpaRepository<Task, Long> {
    
    // Метод для поиска всех задач, которые закреплены за конкретным статусом (например, только TODO)
    List<Task> findByStatus(TaskStatus status);
}
