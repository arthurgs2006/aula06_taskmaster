package com.taskmaster.repository;

import com.taskmaster.entity.Task;
import org.springframework.data.domain.*;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TaskRepository extends JpaRepository<Task, Long> {

    Page<Task> findByCategoria(
            String categoria,
            Pageable pageable
    );
}