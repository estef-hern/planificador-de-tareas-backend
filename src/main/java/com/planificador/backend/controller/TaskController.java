package com.planificador.backend.controller;

import com.planificador.backend.entity.Task;
import com.planificador.backend.service.TaskService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tasks")
public class TaskController {

    // DEPENDENCIAS

    private final TaskService taskService;

    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    // CONSULTAS

    @GetMapping
    public List<Task> getAllTasks() {
        return taskService.findAll();
    }

    @GetMapping("/trash")
    public List<Task> getTrash() {
        return taskService.findTrash();
    }

    @GetMapping("/{id}")
    public Task getTaskById(@PathVariable Long id) {
        return taskService.findById(id);
    }

    // CREACIÓN

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Task createTask(
            @Validated(Task.ValidacionCreacion.class) @RequestBody Task task) {
        return taskService.createTask(task);
    }

    // ACTUALIZACIÓN

    @PutMapping("/{id}")
    public Task updateTask(
            @PathVariable Long id,
            @Valid @RequestBody Task task) {
        return taskService.updateTask(id, task);
    }

    // PAPELERA

    @DeleteMapping("/{id}")
    public Task deleteTask(@PathVariable Long id) {
        return taskService.deleteTask(id);
    }

    @PatchMapping("/{id}/restore")
    public Task restoreTask(@PathVariable Long id) {
        return taskService.restoreTask(id);
    }

    // ELIMINACIÓN DEFINITIVA

    @DeleteMapping("/{id}/permanent")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deletePermanently(@PathVariable Long id) {
        taskService.deletePermanently(id);
    }
}