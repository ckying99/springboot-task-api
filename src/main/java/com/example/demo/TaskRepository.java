package com.example.demo;

import org.springframework.data.jpa.repository.JpaRepository;

public interface TaskRepository extends JpaRepository<Task, String> {
    // JpaRepository automatically gives you save(), findById(), findAll(), deleteById()!
}