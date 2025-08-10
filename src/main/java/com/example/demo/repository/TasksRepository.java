package com.example.demo.repository;

import com.example.demo.model.Status;
import com.example.demo.model.Task;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TasksRepository extends JpaRepository<Task,Long> {
    List<Task> findByStatus(Status status);
}
