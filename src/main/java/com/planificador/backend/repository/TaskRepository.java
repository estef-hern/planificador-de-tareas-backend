package com.planificador.backend.repository;

import com.planificador.backend.entity.Task;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TaskRepository extends JpaRepository<Task, Long> {

    // CONSULTAS DE TAREAS

    List<Task> findByEliminadaFalse();

    List<Task> findByEliminadaTrue();
}
