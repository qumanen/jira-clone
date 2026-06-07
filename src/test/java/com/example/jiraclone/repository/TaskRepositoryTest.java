package com.example.jiraclone.repository;

import com.example.jiraclone.Task;
import com.example.jiraclone.TaskStatus;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest // Аннотация запускает только базу данных и JPA-компоненты для быстрого тестирования
public class TaskRepositoryTest {

    @Autowired
    private TaskRepository taskRepository;

    @Test
    public void shouldSaveAndFindTask() {
        // Given (Дано): создаем объект задачи
        Task task = new Task();
        task.setTitle("Написать Unit-тест");
        task.setDescription("Проверить работу репозитория");
        task.setStatus(TaskStatus.TODO);

        // When (Когда): сохраняем задачу в базу данных
        Task savedTask = taskRepository.save(task);

        // Then (Тогда): проверяем, что задача успешно сохранилась и получила ID
        assertThat(savedTask).isNotNull();
        assertThat(savedTask.getId()).isGreaterThan(0);
        
        // Дополнительно проверяем, что мы можем найти её по ID
        Optional<Task> foundTask = taskRepository.findById(savedTask.getId());
        assertThat(foundTask).isPresent();
        assertThat(foundTask.get().getTitle()).isEqualTo("Написать Unit-тест");
    }

    @Test
    public void shouldFindTasksByStatus() {
        // Given: создаем и сохраняем две задачи с разными статусами
        Task task1 = new Task();
        task1.setTitle("Задача 1");
        task1.setStatus(TaskStatus.TODO);
        taskRepository.save(task1);

        Task task2 = new Task();
        task2.setTitle("Задача 2");
        task2.setStatus(TaskStatus.DONE);
        taskRepository.save(task2);

        // When: ищем задачи только со статусом TODO
        List<Task> todoTasks = taskRepository.findByStatus(TaskStatus.TODO);

        // Then: проверяем, что нашлась только одна правильная задача
        assertThat(todoTasks).hasSize(1);
        assertThat(todoTasks.get(0).getTitle()).isEqualTo("Задача 1");
    }
}
