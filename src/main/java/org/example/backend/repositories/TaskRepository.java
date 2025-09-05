package org.example.backend.repositories;

import org.example.backend.entities.Task;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TaskRepository extends JpaRepository<Task, Long> {
    List<Task> findByUserId(Long userId);
    
    @Query("SELECT t FROM Task t WHERE t.user.id = :userId OR :isAdmin = true")
    List<Task> findByUserIdOrAllIfAdmin(@Param("userId") Long userId, @Param("isAdmin") boolean isAdmin);
    
    List<Task> findByUserIdAndStatus(Long userId, String status);
}
