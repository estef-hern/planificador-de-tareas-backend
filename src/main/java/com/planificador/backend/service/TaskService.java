package com.planificador.backend.service;

import com.planificador.backend.entity.Task;
import com.planificador.backend.repository.TaskRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class TaskService {

    private final TaskRepository taskRepository;

    public TaskService(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    // CONSULTAS

    public List<Task> findAll() {
        return taskRepository.findByEliminadaFalse();
    }

    public List<Task> findTrash() {
        return taskRepository.findByEliminadaTrue();
    }

    public Task findById(Long id) {
        Task task = taskRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Tarea no encontrada"));

        if (Boolean.TRUE.equals(task.getEliminada())) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND, "Tarea no encontrada");
        }

        return task;
    }

    // CREAR Y ACTUALIZAR


    public Task createTask(Task task) {
        task.setEliminada(false);
        task.setFechaEliminacion(null);

        if (task.getEstado() == Task.Estado.COMPLETADA) {
            task.setEstadoAnterior(null);
        } else {
            task.setEstadoAnterior(task.getEstado());
        }

        System.out.println("DEBUG estadoAnterior antes de guardar: " + task.getEstadoAnterior());
        return taskRepository.save(task);
    }

    public Task updateTask(Long id, Task taskActualizada) {
        Task task = findById(id);

        Task.Estado estadoOriginal = task.getEstado();

        task.setNombre(taskActualizada.getNombre());
        task.setDescripcion(taskActualizada.getDescripcion());
        task.setAsignadoA(taskActualizada.getAsignadoA());
        task.setFechaDeEntrega(taskActualizada.getFechaDeEntrega());
        task.setEstado(taskActualizada.getEstado());
        task.setCategoria(taskActualizada.getCategoria());

        if (taskActualizada.getEstado() == Task.Estado.COMPLETADA) {
            if (estadoOriginal != Task.Estado.COMPLETADA) {
                task.setEstadoAnterior(estadoOriginal);
            } else if (task.getEstadoAnterior() == Task.Estado.COMPLETADA) {
                task.setEstadoAnterior(null);
            }
        } else {
            task.setEstadoAnterior(taskActualizada.getEstado());
        }

        return taskRepository.save(task);
    }

    // PAPELERA

    public Task deleteTask(Long id) {
        Task task = findById(id);

        task.setEliminada(true);
        task.setFechaEliminacion(LocalDateTime.now());

        return taskRepository.save(task);
    }

    public Task restoreTask(Long id) {
        Task task = taskRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Tarea no encontrada"));

        if (!Boolean.TRUE.equals(task.getEliminada())) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST, "La tarea no está en la papelera");
        }

        task.setEliminada(false);
        task.setFechaEliminacion(null);

        return taskRepository.save(task);
    }

    // ELIMINACIÓN DEFINITIVA

    public void deletePermanently(Long id) {
        Task task = taskRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Tarea no encontrada"));

        if (!Boolean.TRUE.equals(task.getEliminada())) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "La tarea debe estar en la papelera para eliminarla definitivamente");
        }

        taskRepository.delete(task);
    }
}

