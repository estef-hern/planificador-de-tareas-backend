package com.planificador.backend.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.server.ResponseStatusException;

import java.util.LinkedHashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    // VALIDACIONES DE CAMPOS

    // Captura los errores producidos por @Valid cuando los datos recibidos
    // no cumplen las restricciones de la entidad Task.
    // Por ejemplo: nombre vacío, descripción menor a 15 caracteres,
    // asignadoA vacío o fecha de entrega inexistente.
    @ExceptionHandler(MethodArgumentNotValidException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public Map<String, String> handleValidationErrors(
            MethodArgumentNotValidException exception) {

        // Se utiliza LinkedHashMap para conservar el orden de los errores
        // al construir la respuesta JSON.
        Map<String, String> errors = new LinkedHashMap<>();

        // Recorre todos los campos que incumplieron alguna validación
        // y guarda el nombre del campo junto con su mensaje de error.
        exception.getBindingResult().getFieldErrors().forEach(error ->
                errors.put(
                        error.getField(),
                        error.getDefaultMessage()
                )
        );

        return errors;
    }

    // JSON INCORRECTO

    // Captura errores cuando el JSON recibido no puede convertirse
    // correctamente en una entidad Task.
    // Por ejemplo: una fecha con formato incorrecto o un estado
    // que no corresponde a los valores permitidos.
    @ExceptionHandler(HttpMessageNotReadableException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public Map<String, String> handleInvalidJson(
            HttpMessageNotReadableException exception) {

        return Map.of(
                "error",
                "El JSON enviado contiene datos inválidos o un formato incorrecto"
        );
    }

    // ERRORES CONTROLADOS DEL SERVICIO

    // Captura las excepciones que lanzamos intencionalmente desde TaskService.
    // Permite conservar el código HTTP definido en cada operación.
    // Por ejemplo: 404 cuando una tarea no existe o 400 cuando se intenta
    // restaurar una tarea que no está en la papelera.
    @ExceptionHandler(ResponseStatusException.class)
    public org.springframework.http.ResponseEntity<Map<String, String>>
    handleResponseStatusException(ResponseStatusException exception) {

        // Obtiene el estado HTTP definido por el servicio.
        HttpStatus status = HttpStatus.valueOf(
                exception.getStatusCode().value()
        );

        // Construye una respuesta JSON con el mensaje del error.
        Map<String, String> response = Map.of(
                "error",
                exception.getReason() != null
                        ? exception.getReason()
                        : "Ha ocurrido un error"
        );

        return org.springframework.http.ResponseEntity
                .status(status)
                .body(response);
    }
}
