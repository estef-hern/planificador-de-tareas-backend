package com.planificador.backend.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import jakarta.validation.constraints.FutureOrPresent;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "tasks")
public class Task {

    // ATRIBUTOS

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "El título es obligatorio")
    @Size(min = 9, max = 100, message = "El título debe tener entre 9 y 100 caracteres")
    private String nombre;

    @NotBlank(message = "La descripción es obligatoria")
    @Size(min = 16, max = 1000, message = "La descripción debe tener entre 16 y 1000 caracteres")
    @Column(length = 1000)
    private String descripcion;

    @NotBlank(message = "El asignado es obligatorio")
    @Size(max = 500, message = "El asignado no puede superar los 500 caracteres")
    @Column(length = 500)
    private String asignadoA;

    @NotNull(message = "La fecha de entrega es obligatoria")
    @FutureOrPresent(
            groups = ValidacionCreacion.class,
            message = "La fecha de entrega no puede ser anterior a hoy"
    )
    private LocalDate fechaDeEntrega;

    @NotNull(message = "El estado es obligatorio")
    @Enumerated(EnumType.STRING)
    private Estado estado;

    @Enumerated(EnumType.STRING)
    private Estado estadoAnterior;

    @Size(max = 100, message = "La categoría no puede superar los 100 caracteres")
    private String categoria;

    @NotNull
    private Boolean eliminada = false;

    private LocalDateTime fechaEliminacion;

    // VALIDACIÓN DE CREACIÓN

    public interface ValidacionCreacion {}

    // ESTADOS

    public enum Estado {
        SIN_COMENZAR,
        EN_PROCESO,
        REVISION,
        COMPLETADA
    }

    // CONSTRUCTORES

    public Task() {
    }

    // GETTERS Y SETTERS

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getAsignadoA() {
        return asignadoA;
    }

    public void setAsignadoA(String asignadoA) {
        this.asignadoA = asignadoA;
    }

    public LocalDate getFechaDeEntrega() {
        return fechaDeEntrega;
    }

    public void setFechaDeEntrega(LocalDate fechaDeEntrega) {
        this.fechaDeEntrega = fechaDeEntrega;
    }

    public Estado getEstado() {
        return estado;
    }

    public void setEstado(Estado estado) {
        this.estado = estado;
    }

    public Estado getEstadoAnterior() {
        return estadoAnterior;
    }

    public void setEstadoAnterior(Estado estadoAnterior) {
        this.estadoAnterior = estado;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public Boolean getEliminada() {
        return eliminada;
    }

    public void setEliminada(Boolean eliminada) {
        this.eliminada = eliminada;
    }

    public LocalDateTime getFechaEliminacion() {
        return fechaEliminacion;
    }

    public void setFechaEliminacion(LocalDateTime fechaEliminacion) {
        this.fechaEliminacion = fechaEliminacion;
    }
}
