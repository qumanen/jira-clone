package com.example.jiraclone.repository;

import com.example.jiraclone.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    
    // Spring сам напишет SQL-запрос для поиска пользователя по его имени!
    Optional<User> findByUsername(String username);
}
